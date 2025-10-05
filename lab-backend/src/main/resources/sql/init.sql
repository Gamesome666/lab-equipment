-- 高校实验室设备管理系统数据库初始化脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS lab_equipment DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE lab_equipment;

-- 1. 用户表
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码（加密）',
  `real_name` VARCHAR(50) DEFAULT NULL COMMENT '真实姓名',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
  `role_id` BIGINT NOT NULL COMMENT '角色ID',
  `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  `student_number` VARCHAR(50) DEFAULT NULL COMMENT '学号/工号',
  `department` VARCHAR(100) DEFAULT NULL COMMENT '院系/部门',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 2. 角色表
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` VARCHAR(50) NOT NULL COMMENT '角色名称',
  `role_code` VARCHAR(50) NOT NULL COMMENT '角色编码',
  `description` VARCHAR(255) DEFAULT NULL COMMENT '角色描述',
  `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- 3. 设备分类表
DROP TABLE IF EXISTS `equipment_category`;
CREATE TABLE `equipment_category` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `category_name` VARCHAR(50) NOT NULL COMMENT '分类名称',
  `parent_id` BIGINT DEFAULT 0 COMMENT '父分类ID，0表示顶级分类',
  `level` INT DEFAULT 1 COMMENT '分类层级',
  `sort_order` INT DEFAULT 0 COMMENT '排序',
  `description` VARCHAR(255) DEFAULT NULL COMMENT '分类描述',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备分类表';

-- 4. 实验室表
DROP TABLE IF EXISTS `laboratory`;
CREATE TABLE `laboratory` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '实验室ID',
  `lab_name` VARCHAR(100) NOT NULL COMMENT '实验室名称',
  `lab_code` VARCHAR(50) NOT NULL COMMENT '实验室编号',
  `building` VARCHAR(100) DEFAULT NULL COMMENT '所在楼栋',
  `room_number` VARCHAR(50) DEFAULT NULL COMMENT '房间号',
  `manager_id` BIGINT DEFAULT NULL COMMENT '负责人ID',
  `description` TEXT DEFAULT NULL COMMENT '实验室描述',
  `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_lab_code` (`lab_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验室表';

-- 5. 设备表
DROP TABLE IF EXISTS `equipment`;
CREATE TABLE `equipment` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '设备ID',
  `equipment_code` VARCHAR(50) NOT NULL COMMENT '设备编号',
  `equipment_name` VARCHAR(100) NOT NULL COMMENT '设备名称',
  `category_id` BIGINT NOT NULL COMMENT '分类ID',
  `laboratory_id` BIGINT DEFAULT NULL COMMENT '所属实验室ID',
  `model` VARCHAR(100) DEFAULT NULL COMMENT '型号',
  `specification` VARCHAR(255) DEFAULT NULL COMMENT '规格',
  `brand` VARCHAR(100) DEFAULT NULL COMMENT '品牌',
  `price` DECIMAL(10, 2) DEFAULT 0.00 COMMENT '价格',
  `purchase_date` DATE DEFAULT NULL COMMENT '购买日期',
  `warranty_period` INT DEFAULT NULL COMMENT '保修期（月）',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-在库，2-借出，3-维修，4-报废',
  `position` VARCHAR(100) DEFAULT NULL COMMENT '存放位置',
  `image_url` VARCHAR(255) DEFAULT NULL COMMENT '设备图片URL',
  `qr_code` VARCHAR(255) DEFAULT NULL COMMENT '二维码',
  `description` TEXT DEFAULT NULL COMMENT '设备描述',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_equipment_code` (`equipment_code`),
  KEY `idx_category_id` (`category_id`),
  KEY `idx_laboratory_id` (`laboratory_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备表';

-- 6. 借用记录表
DROP TABLE IF EXISTS `borrow_record`;
CREATE TABLE `borrow_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '借用记录ID',
  `record_code` VARCHAR(50) NOT NULL COMMENT '借用单号',
  `equipment_id` BIGINT NOT NULL COMMENT '设备ID',
  `user_id` BIGINT NOT NULL COMMENT '借用人ID',
  `borrow_reason` VARCHAR(500) DEFAULT NULL COMMENT '借用原因',
  `borrow_date` DATETIME DEFAULT NULL COMMENT '借用时间',
  `expected_return_date` DATETIME DEFAULT NULL COMMENT '预计归还时间',
  `actual_return_date` DATETIME DEFAULT NULL COMMENT '实际归还时间',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-待审批，2-已批准，3-已拒绝，4-已借出，5-已归还，6-已逾期',
  `approver_id` BIGINT DEFAULT NULL COMMENT '审批人ID',
  `approval_time` DATETIME DEFAULT NULL COMMENT '审批时间',
  `approval_comment` VARCHAR(500) DEFAULT NULL COMMENT '审批意见',
  `return_condition` TINYINT DEFAULT NULL COMMENT '归还状态：1-完好，2-轻微损坏，3-严重损坏',
  `damage_description` TEXT DEFAULT NULL COMMENT '损坏描述',
  `compensation_amount` DECIMAL(10, 2) DEFAULT 0.00 COMMENT '赔偿金额',
  `remark` TEXT DEFAULT NULL COMMENT '备注',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_record_code` (`record_code`),
  KEY `idx_equipment_id` (`equipment_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='借用记录表';

-- 7. 缺失物品表
DROP TABLE IF EXISTS `missing_item`;
CREATE TABLE `missing_item` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '缺失物品ID',
  `item_name` VARCHAR(100) NOT NULL COMMENT '物品名称',
  `specification` VARCHAR(255) DEFAULT NULL COMMENT '规格',
  `quantity` INT DEFAULT 1 COMMENT '数量',
  `usage_purpose` VARCHAR(500) DEFAULT NULL COMMENT '用途说明',
  `missing_reason` TEXT DEFAULT NULL COMMENT '缺失原因',
  `user_id` BIGINT NOT NULL COMMENT '登记人ID',
  `laboratory_id` BIGINT DEFAULT NULL COMMENT '实验室ID',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-待处理，2-已采购，3-已驳回',
  `handler_id` BIGINT DEFAULT NULL COMMENT '处理人ID',
  `handle_time` DATETIME DEFAULT NULL COMMENT '处理时间',
  `handle_comment` TEXT DEFAULT NULL COMMENT '处理意见',
  `attachment_url` VARCHAR(255) DEFAULT NULL COMMENT '附件URL',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_laboratory_id` (`laboratory_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='缺失物品表';

-- 8. 维修记录表
DROP TABLE IF EXISTS `repair_record`;
CREATE TABLE `repair_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '维修记录ID',
  `repair_code` VARCHAR(50) NOT NULL COMMENT '维修单号',
  `equipment_id` BIGINT NOT NULL COMMENT '设备ID',
  `reporter_id` BIGINT NOT NULL COMMENT '报修人ID',
  `fault_description` TEXT DEFAULT NULL COMMENT '故障描述',
  `image_url` VARCHAR(255) DEFAULT NULL COMMENT '故障图片URL',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-待处理，2-维修中，3-已完成，4-已取消',
  `repair_person` VARCHAR(50) DEFAULT NULL COMMENT '维修人员',
  `repair_start_time` DATETIME DEFAULT NULL COMMENT '维修开始时间',
  `repair_end_time` DATETIME DEFAULT NULL COMMENT '维修完成时间',
  `repair_result` TEXT DEFAULT NULL COMMENT '维修结果',
  `repair_cost` DECIMAL(10, 2) DEFAULT 0.00 COMMENT '维修费用',
  `remark` TEXT DEFAULT NULL COMMENT '备注',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_repair_code` (`repair_code`),
  KEY `idx_equipment_id` (`equipment_id`),
  KEY `idx_reporter_id` (`reporter_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='维修记录表';

-- 9. 盘点记录表
DROP TABLE IF EXISTS `inventory_record`;
CREATE TABLE `inventory_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '盘点记录ID',
  `inventory_code` VARCHAR(50) NOT NULL COMMENT '盘点单号',
  `inventory_name` VARCHAR(100) NOT NULL COMMENT '盘点任务名称',
  `laboratory_id` BIGINT DEFAULT NULL COMMENT '盘点实验室ID',
  `start_time` DATETIME DEFAULT NULL COMMENT '开始时间',
  `end_time` DATETIME DEFAULT NULL COMMENT '结束时间',
  `operator_id` BIGINT DEFAULT NULL COMMENT '盘点人ID',
  `total_count` INT DEFAULT 0 COMMENT '应盘数量',
  `actual_count` INT DEFAULT 0 COMMENT '实盘数量',
  `missing_count` INT DEFAULT 0 COMMENT '缺失数量',
  `surplus_count` INT DEFAULT 0 COMMENT '盈余数量',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-进行中，2-已完成',
  `result_description` TEXT DEFAULT NULL COMMENT '盘点结果描述',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_inventory_code` (`inventory_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='盘点记录表';

-- 10. 系统日志表
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `user_id` BIGINT DEFAULT NULL COMMENT '操作用户ID',
  `username` VARCHAR(50) DEFAULT NULL COMMENT '操作用户名',
  `operation` VARCHAR(100) DEFAULT NULL COMMENT '操作内容',
  `method` VARCHAR(200) DEFAULT NULL COMMENT '请求方法',
  `params` TEXT DEFAULT NULL COMMENT '请求参数',
  `ip` VARCHAR(50) DEFAULT NULL COMMENT 'IP地址',
  `execution_time` BIGINT DEFAULT NULL COMMENT '执行时长（毫秒）',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-成功，0-失败',
  `error_msg` TEXT DEFAULT NULL COMMENT '错误信息',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志表';

-- 初始化角色数据
INSERT INTO `sys_role` (`id`, `role_name`, `role_code`, `description`, `status`) VALUES
(1, '管理员', 'ADMIN', '系统管理员，拥有所有权限', 1),
(2, '借用人', 'USER', '普通用户，可以借用设备和登记缺失物品', 1);

-- 初始化用户数据（密码统一为：123456，实际应用中需要加密）
INSERT INTO `sys_user` (`id`, `username`, `password`, `real_name`, `email`, `phone`, `role_id`, `status`, `student_number`, `department`) VALUES
(1, 'admin', '123456', '系统管理员', 'admin@lab.com', '13800138000', 1, 1, 'A001', '信息管理部'),
(2, 'user01', '123456', '张三', 'zhangsan@lab.com', '13800138001', 2, 1, 'S2021001', '计算机学院'),
(3, 'user02', '123456', '李四', 'lisi@lab.com', '13800138002', 2, 1, 'S2021002', '电子工程学院');

-- 初始化设备分类数据
INSERT INTO `equipment_category` (`id`, `category_name`, `parent_id`, `level`, `sort_order`, `description`) VALUES
(1, '电子设备', 0, 1, 1, '各类电子设备'),
(2, '机械设备', 0, 1, 2, '各类机械设备'),
(3, '化学仪器', 0, 1, 3, '化学实验仪器'),
(4, '生物仪器', 0, 1, 4, '生物实验仪器'),
(5, '计算机', 1, 2, 1, '计算机及配件'),
(6, '示波器', 1, 2, 2, '示波器类设备'),
(7, '显微镜', 4, 2, 1, '各类显微镜');

-- 初始化实验室数据
INSERT INTO `laboratory` (`id`, `lab_name`, `lab_code`, `building`, `room_number`, `manager_id`, `description`, `status`) VALUES
(1, '计算机实验室', 'LAB001', '教学楼A座', '301', 1, '用于计算机相关实验', 1),
(2, '电子工程实验室', 'LAB002', '教学楼A座', '302', 1, '用于电子工程实验', 1),
(3, '生物实验室', 'LAB003', '教学楼B座', '201', 1, '用于生物实验', 1);

-- 初始化设备数据
INSERT INTO `equipment` (`id`, `equipment_code`, `equipment_name`, `category_id`, `laboratory_id`, `model`, `specification`, `brand`, `price`, `purchase_date`, `status`, `position`, `description`) VALUES
(1, 'EQ001', '台式计算机', 5, 1, 'OptiPlex 7090', 'i7/16GB/512GB SSD', 'Dell', 5999.00, '2024-01-15', 1, 'A301-01', '高性能台式机'),
(2, 'EQ002', '笔记本电脑', 5, 1, 'ThinkPad X1', 'i7/16GB/1TB SSD', 'Lenovo', 8999.00, '2024-02-20', 1, 'A301-02', '便携式笔记本'),
(3, 'EQ003', '数字示波器', 6, 2, 'TBS2104', '4通道 100MHz', 'Tektronix', 12000.00, '2024-03-10', 1, 'A302-01', '数字存储示波器'),
(4, 'EQ004', '光学显微镜', 7, 3, 'CX23', '40-1000倍', 'Olympus', 3500.00, '2024-01-25', 1, 'B201-01', '生物光学显微镜'),
(5, 'EQ005', '台式计算机', 5, 1, 'OptiPlex 7090', 'i7/16GB/512GB SSD', 'Dell', 5999.00, '2024-04-15', 2, 'A301-03', '高性能台式机');

-- 初始化借用记录数据
INSERT INTO `borrow_record` (`id`, `record_code`, `equipment_id`, `user_id`, `borrow_reason`, `borrow_date`, `expected_return_date`, `status`, `approver_id`, `approval_time`, `approval_comment`) VALUES
(1, 'BR20250401001', 5, 2, '课程设计需要', '2024-04-01 10:00:00', '2024-04-15 17:00:00', 4, 1, '2024-04-01 10:30:00', '同意借用'),
(2, 'BR20250402001', 3, 3, '电路实验使用', '2024-04-02 14:00:00', '2024-04-05 17:00:00', 2, 1, '2024-04-02 14:30:00', '同意借用');

-- 初始化缺失物品数据
INSERT INTO `missing_item` (`id`, `item_name`, `specification`, `quantity`, `usage_purpose`, `missing_reason`, `user_id`, `laboratory_id`, `status`) VALUES
(1, '示波器探头', '100MHz带宽', 2, '电路测试', '原有探头损坏', 2, 2, 1),
(2, '移液枪头', '1000μL', 50, '生物实验', '消耗品补充', 3, 3, 1);

COMMIT;

