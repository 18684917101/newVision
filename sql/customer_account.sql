-- 就诊人表
CREATE TABLE `customer_account` (
  `id`                INT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '就诊人ID (Patient ID)',
  `account_name`      VARCHAR(64)  NOT NULL COMMENT '姓名',
  `gender`            ENUM('M','F','U') DEFAULT 'U' COMMENT '性别 M-男/F-女/U-未知',
  `birthday`          DATE DEFAULT NULL COMMENT '生日',
  `card_no`           VARCHAR(50)  DEFAULT NULL COMMENT '就诊卡号',
  `id_type`           VARCHAR(20)  DEFAULT 'ID_CARD' COMMENT '证件类型 ID_CARD-身份证 PASSPORT-护照 OTHER-其他',
  `id_no`             VARCHAR(64)  DEFAULT NULL COMMENT '证件号(明文,谨慎索引)',
  
  -- 联系方式
  `phone_num`         VARCHAR(16)  DEFAULT NULL COMMENT '手机号(存E.164如+86...)',
  `avatar`            VARCHAR(512) DEFAULT NULL COMMENT '头像URL',

  -- 微信/聊天账号绑定（至少其一）
  `wechat_openid`     VARCHAR(64)  DEFAULT NULL COMMENT '微信OpenID',
  
  -- 偏好与管理
  `enabled`           TINYINT UNSIGNED NOT NULL DEFAULT 1 COMMENT '是否启用 1-启用 0-禁用(软删除)',
  `remark`            VARCHAR(255) DEFAULT NULL COMMENT '备注',
  
  -- 审计字段
  `create_by`         VARCHAR(64)  DEFAULT NULL COMMENT '创建者',
  `create_time`       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by`         VARCHAR(64)  DEFAULT NULL COMMENT '更新者', 
  `update_time`       TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

  PRIMARY KEY (`id`) USING BTREE,

  -- 唯一性策略：同一证件类型+证件号不可重复；如无证件号则不受限
  UNIQUE KEY `uk_id_type_no` (`id_type`, `id_no`),
  
  -- 手机/微信快速定位
  KEY `idx_phone` (`phone_num`),
  KEY `idx_wechat_openid` (`wechat_openid`),
  KEY `idx_card_no` (`card_no`),
  KEY `idx_enabled` (`enabled`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='就诊人表 Patient Account';