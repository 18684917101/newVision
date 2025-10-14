-- 为 appointment_record 表添加 phone_num 字段
-- 执行时间：2025-10-11
-- 描述：添加预约手机号字段，用于企微机器人推送通知

-- 检查字段是否已存在，如果不存在则添加
SET @dbname = DATABASE();
SET @tablename = "appointment_record";
SET @columnname = "phone_num";
SET @preparedStatement = (SELECT IF(
  (
    SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
    WHERE
      (table_name = @tablename)
      AND (table_schema = @dbname)
      AND (column_name = @columnname)
  ) > 0,
  "SELECT 1",
  CONCAT("ALTER TABLE ", @tablename, " ADD COLUMN ", @columnname, " varchar(20) DEFAULT NULL COMMENT '预约手机号' AFTER appointment_end_time")
));
PREPARE alterIfNotExists FROM @preparedStatement;
EXECUTE alterIfNotExists;
DEALLOCATE PREPARE alterIfNotExists;

-- 显示表结构确认
DESCRIBE appointment_record;