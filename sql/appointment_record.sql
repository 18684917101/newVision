-- 预约记录表
CREATE TABLE `appointment_record` (
  `id`                bigint unsigned NOT NULL AUTO_INCREMENT COMMENT '主键 Primary Key',
  `appointment_no`    varchar(32)     NOT NULL COMMENT '预约单号 Business no.',
  `schedule_id`       bigint unsigned NOT NULL COMMENT '排班/号源ID FK to schedule',
  `doctor_id`         int unsigned    NOT NULL COMMENT '医生ID',
  `department_id`     int unsigned    DEFAULT NULL COMMENT '科室ID',
  `customer_account_id` int unsigned  NOT NULL COMMENT '就诊人ID (patient id)',
  `customer_account_name` varchar(32) NOT NULL COMMENT '就诊人姓名',
  `doctor_name`       varchar(64)     DEFAULT NULL COMMENT '医生姓名',
  `department_name`   varchar(64)     DEFAULT NULL COMMENT '科室名称',
  `appointment_start_time` timestamp NULL DEFAULT NULL COMMENT '预约开始时间',
  `appointment_end_time` timestamp NULL DEFAULT NULL COMMENT '预约结束时间',
  `phone_num`         varchar(20)     DEFAULT NULL COMMENT '预约手机号',
  `room_no`           varchar(32)     DEFAULT NULL COMMENT '诊室号',
  `status`            enum('BOOKED','CANCELLED','VISITED','NO_SHOW')
                      NOT NULL DEFAULT 'BOOKED' COMMENT '预约状态 BOOKED-已预约 CANCELLED-已取消 VISITED-已就诊 NO_SHOW-爽约',
  `payment_status`    enum('UNPAID','PAID','REFUNDED')
                      NOT NULL DEFAULT 'UNPAID' COMMENT '支付状态 UNPAID-未支付 PAID-已支付 REFUNDED-已退款',
  `appointment_fee`   decimal(10,2)   DEFAULT NULL COMMENT '挂号费',
  `cancel_time`       timestamp NULL  DEFAULT NULL COMMENT '取消时间',
  `cancel_reason`     varchar(255)    DEFAULT NULL COMMENT '取消原因',
  `visit_time`        timestamp NULL  DEFAULT NULL COMMENT '实际就诊时间',
  `remark`            varchar(255)    DEFAULT NULL COMMENT '备注',

  -- 审计字段
  `create_by`         varchar(64)     DEFAULT NULL COMMENT '创建者',
  `create_time`       timestamp       NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by`         varchar(64)     DEFAULT NULL COMMENT '更新者',
  `update_time`       timestamp       NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `uk_appointment_no` (`appointment_no`),
  -- 一个就诊人同一号源仅能预约一次 (防重复)
  UNIQUE KEY `uk_patient_schedule` (`schedule_id`, `customer_account_id`),
  KEY `idx_schedule` (`schedule_id`),
  KEY `idx_doctor` (`doctor_id`),
  KEY `idx_customer` (`customer_account_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='预约记录表 Appointment Record';