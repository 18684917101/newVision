-- 医生排班号源表
CREATE TABLE `doctor_schedule_slot` (
  `id`             bigint unsigned NOT NULL AUTO_INCREMENT COMMENT 'schedule_id / 号源ID',
  `doctor_id`      int unsigned    NOT NULL COMMENT '医生ID',
  `doctor_name`    varchar(64)     NOT NULL COMMENT '医生姓名',
  `department_id`  int unsigned    NOT NULL COMMENT '科室ID',
  `department_name` varchar(64)    NOT NULL COMMENT '科室名称',
  `start_time`     datetime        NOT NULL COMMENT '开始时间 slot start',
  `end_time`       datetime        NOT NULL COMMENT '结束时间 slot end',
  `capacity`       smallint unsigned NOT NULL DEFAULT 1 COMMENT '可预约人数上限',
  `booked_count`   smallint unsigned NOT NULL DEFAULT 0 COMMENT '已预约人数',
  `slot_fee`       decimal(10,2)   DEFAULT NULL COMMENT '挂号费',
  `slot_type`      enum('NORMAL','EXPERT','SPECIAL') 
                   NOT NULL DEFAULT 'NORMAL' COMMENT '号源类型 NORMAL-普通号 EXPERT-专家号 SPECIAL-特需号',
  `location`       varchar(64)     DEFAULT NULL COMMENT '地点/院区',
  `room_no`        varchar(32)     DEFAULT NULL COMMENT '诊室号',
  `status`         enum('OPEN','FULL','CLOSED','CANCELLED')
                   NOT NULL DEFAULT 'OPEN' COMMENT '号源状态 OPEN-开放 FULL-已满 CLOSED-关闭 CANCELLED-已取消',
  `remark`         varchar(255)    DEFAULT NULL COMMENT '备注',
  
  -- 审计字段
  `create_by`      varchar(64)     DEFAULT NULL COMMENT '创建者',
  `create_time`    timestamp       NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by`      varchar(64)     DEFAULT NULL COMMENT '更新者',
  `update_time`    timestamp       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  
  PRIMARY KEY (`id`) USING BTREE,
  -- 同一医生同一时间段不应重复创建号源
  UNIQUE KEY `uk_doctor_time` (`doctor_id`, `start_time`, `end_time`),
  KEY `idx_doctor` (`doctor_id`),
  KEY `idx_dept_date` (`department_id`, `start_time`),
  KEY `idx_status` (`status`),
  KEY `idx_slot_type` (`slot_type`),
  KEY `idx_time_range` (`start_time`, `end_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='医生排班号源表 Doctor Schedule Slot';