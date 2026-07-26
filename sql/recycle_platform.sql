/*
 Navicat Premium Data Transfer

 Source Server         : 本地
 Source Server Type    : MySQL
 Source Server Version : 80028
 Source Host           : localhost:3306
 Source Schema         : recycle_platform

 Target Server Type    : MySQL
 Target Server Version : 80028
 File Encoding         : 65001

 Date: 29/05/2026 14:33:58
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作 sub主子表操作）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `form_col_num` int NULL DEFAULT 1 COMMENT '表单布局（单列 双列 三列）',
  `gen_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (2, 't_review_log', '审核记录', '', NULL, 'TReviewLog', 'crud', 'com.recycle.business', 'business', 'TReviewLog', '审核记录', 'recycle', 1, '0', '/', '{\"parentMenuId\":\"2\",\"treeName\":\"\",\"treeParentCode\":\"\",\"parentMenuName\":\"审核管理\",\"treeCode\":\"\"}', 'admin', '2026-05-05 11:54:22', '', '2026-05-05 11:54:55', '');

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (7, 2, 'id', '', 'int', 'Long', 'id', '1', '1', NULL, '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2026-05-05 11:54:22', NULL, '2026-05-05 11:54:55');
INSERT INTO `gen_table_column` VALUES (8, 2, 'review_type', '审核类型', 'varchar(32)', 'String', 'reviewType', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'select', '', 2, 'admin', '2026-05-05 11:54:22', NULL, '2026-05-05 11:54:55');
INSERT INTO `gen_table_column` VALUES (9, 2, 'parent_id', '父id', 'int', 'Long', 'parentId', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2026-05-05 11:54:22', NULL, '2026-05-05 11:54:55');
INSERT INTO `gen_table_column` VALUES (10, 2, 'reviewer_id', '审核人Id', 'int', 'Long', 'reviewerId', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2026-05-05 11:54:22', NULL, '2026-05-05 11:54:55');
INSERT INTO `gen_table_column` VALUES (11, 2, 'reviewer', '审核人', 'varchar(64)', 'String', 'reviewer', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2026-05-05 11:54:22', NULL, '2026-05-05 11:54:55');
INSERT INTO `gen_table_column` VALUES (12, 2, 'review_comments', '审核意见', 'varchar(100)', 'String', 'reviewComments', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2026-05-05 11:54:22', NULL, '2026-05-05 11:54:55');
INSERT INTO `gen_table_column` VALUES (13, 2, 'opert_time', '操作时间', 'datetime', 'Date', 'opertTime', '0', '0', NULL, '1', '1', '1', '1', 'EQ', 'datetime', '', 7, 'admin', '2026-05-05 11:54:22', NULL, '2026-05-05 11:54:55');

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_blob_triggers`;
CREATE TABLE `qrtz_blob_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `blob_data` blob NULL COMMENT '存放持久化Trigger对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = 'Blob类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_blob_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_calendars`;
CREATE TABLE `qrtz_calendars`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '日历名称',
  `calendar` blob NOT NULL COMMENT '存放持久化calendar对象',
  PRIMARY KEY (`sched_name`, `calendar_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '日历信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_calendars
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_cron_triggers`;
CREATE TABLE `qrtz_cron_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `cron_expression` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'cron表达式',
  `time_zone_id` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '时区',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = 'Cron类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_fired_triggers`;
CREATE TABLE `qrtz_fired_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `entry_id` varchar(95) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度器实例id',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度器实例名',
  `fired_time` bigint NOT NULL COMMENT '触发的时间',
  `sched_time` bigint NOT NULL COMMENT '定时器制定的时间',
  `priority` int NOT NULL COMMENT '优先级',
  `state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '状态',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '任务组名',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否并发',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '是否接受恢复执行',
  PRIMARY KEY (`sched_name`, `entry_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '已触发的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_fired_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_job_details`;
CREATE TABLE `qrtz_job_details`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '任务组名',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `job_class_name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '执行任务类名称',
  `is_durable` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '是否持久化',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '是否并发',
  `is_update_data` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '是否更新数据',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '是否接受恢复执行',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '任务详细信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_job_details
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_locks`;
CREATE TABLE `qrtz_locks`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `lock_name` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '悲观锁名称',
  PRIMARY KEY (`sched_name`, `lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '存储的悲观锁信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
CREATE TABLE `qrtz_paused_trigger_grps`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  PRIMARY KEY (`sched_name`, `trigger_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '暂停的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_paused_trigger_grps
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_scheduler_state`;
CREATE TABLE `qrtz_scheduler_state`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '实例名称',
  `last_checkin_time` bigint NOT NULL COMMENT '上次检查时间',
  `checkin_interval` bigint NOT NULL COMMENT '检查间隔时间',
  PRIMARY KEY (`sched_name`, `instance_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '调度器状态表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simple_triggers`;
CREATE TABLE `qrtz_simple_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `repeat_count` bigint NOT NULL COMMENT '重复的次数统计',
  `repeat_interval` bigint NOT NULL COMMENT '重复的间隔时间',
  `times_triggered` bigint NOT NULL COMMENT '已经触发的次数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '简单触发器的信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simple_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
CREATE TABLE `qrtz_simprop_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `str_prop_1` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第一个参数',
  `str_prop_2` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第二个参数',
  `str_prop_3` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第三个参数',
  `int_prop_1` int NULL DEFAULT NULL COMMENT 'int类型的trigger的第一个参数',
  `int_prop_2` int NULL DEFAULT NULL COMMENT 'int类型的trigger的第二个参数',
  `long_prop_1` bigint NULL DEFAULT NULL COMMENT 'long类型的trigger的第一个参数',
  `long_prop_2` bigint NULL DEFAULT NULL COMMENT 'long类型的trigger的第二个参数',
  `dec_prop_1` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第一个参数',
  `dec_prop_2` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第二个参数',
  `bool_prop_1` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第一个参数',
  `bool_prop_2` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第二个参数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '同步机制的行锁表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simprop_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_triggers`;
CREATE TABLE `qrtz_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '触发器的名字',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '触发器所属组的名字',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `next_fire_time` bigint NULL DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
  `prev_fire_time` bigint NULL DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
  `priority` int NULL DEFAULT NULL COMMENT '优先级',
  `trigger_state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '触发器状态',
  `trigger_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '触发器的类型',
  `start_time` bigint NOT NULL COMMENT '开始时间',
  `end_time` bigint NULL DEFAULT NULL COMMENT '结束时间',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '日程表名称',
  `misfire_instr` smallint NULL DEFAULT NULL COMMENT '补偿执行的策略',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  INDEX `sched_name`(`sched_name`, `job_name`, `job_group`) USING BTREE,
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '触发器详细信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` int NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 111 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-green', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-light', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '深黑主题theme-dark，浅色主题theme-light，深蓝主题theme-blue');
INSERT INTO `sys_config` VALUES (5, '用户管理-密码字符范围', 'sys.account.chrtype', '0', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '默认任意字符范围，0任意（密码可以输入任意字符），1数字（密码只能为0-9数字），2英文字母（密码只能为a-z和A-Z字母），3字母和数字（密码必须包含字母，数字）,4字母数字和特殊字符（目前支持的特殊字符包括：~!@#$%^&*()-=_+）');
INSERT INTO `sys_config` VALUES (6, '用户管理-初始密码修改策略', 'sys.account.initPasswordModify', '1', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '0：初始密码修改策略关闭，没有任何提示，1：提醒用户，如果未修改初始密码，则在登录时就会提醒修改密码对话框');
INSERT INTO `sys_config` VALUES (7, '用户管理-账号密码更新周期', 'sys.account.passwordValidateDays', '0', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '密码更新周期（填写数字，数据初始化值为0不限制，若修改必须为大于0小于365的正整数），如果超过这个周期登录系统时，则在登录时就会提醒修改密码对话框');
INSERT INTO `sys_config` VALUES (8, '主框架页-菜单导航显示风格', 'sys.index.menuStyle', 'default', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '菜单导航显示风格（default为左侧导航菜单，topnav为顶部导航菜单）');
INSERT INTO `sys_config` VALUES (9, '主框架页-是否开启页脚', 'sys.index.footer', 'true', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '是否开启底部页脚显示（true显示，false隐藏）');
INSERT INTO `sys_config` VALUES (10, '主框架页-是否开启页签', 'sys.index.tagsView', 'true', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '是否开启菜单多页签显示（true显示，false隐藏）');
INSERT INTO `sys_config` VALUES (11, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');
INSERT INTO `sys_config` VALUES (12, '小程序ID', 'wechat.appid', 'wx0c447b65984c18aa', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '小程序ID');
INSERT INTO `sys_config` VALUES (13, '小程序秘钥', 'wechat.secret', 'a341fd89c98488745cfddd7f6caa01aa', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '小程序秘钥');
INSERT INTO `sys_config` VALUES (14, '商户ID', 'wechat.mchid', '1516465721', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '商户ID');
INSERT INTO `sys_config` VALUES (15, '商户key', 'wechat.mchV3Key', 'kPV1eEiSttOVDrcnWhdIwuzfyqg8EVU2', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '商户key');
INSERT INTO `sys_config` VALUES (16, '商户证书序列号', 'wechat.mch.serial.no', '51C8F819A49E1E17A2C525EB6E9F1B09B489066C', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '商户证书序列号');
INSERT INTO `sys_config` VALUES (17, '商户证书私钥', 'wechat.mch.private.key', 'MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCdzq2oONy8MOyB\nUyDajgDIY4IrlVw9u0Akce963xGCmN1TYPn3tcAfwrEX5NjqoC5pHfRmhzQmaJTc\nsLjVXEhRGQTrhfv/O2PWSiwzCMPobmarxv7vAOTMDafs9nwirGoY51JKR7swk5BA\nfiHDdujvpPwE+U1yBRCNgmeGxPL8lQTcaLF7cHtDuUn/G86VXjhTkcCrV3EjFyNt\nIY9jfc4F69Oou39pkPZKZ7lZoLtx+e3KapCheyHx3yy3mMv1xCBiFguoISPpQnHU\nCMCORbAIugOEHgg86uqiRlXdPQfDd8/g0oiUhNtaLWbhOWWgzRa91zGsif6sJQc9\nxYl1AQUlAgMBAAECggEAR4lipaipP9J51CJn+Ut4RV7+ql06BG33JM5VfoDSwj4j\nzuFeT5Gft4Ydm7RNNQdKIrLGkRfnZyXvnZ+rGmWMDt9loJMLamd02bakFLp7fMlX\nV7WM6bGhBnOGVWBjY6B/NCzg2/VqgRnTwbir+5zS+Zfz+xk8p1xuZYfhAHIVqLP6\nscN7LEdXAlwvzPDh6jl4NnKf10FY/RZqsshaMqMU2Swubyb8X4vexDK9wxffS2ju\ncnXsU54/DQTacZYPzCnTeJ6ROHa28OrxRee0EpsCwr6eu0rh/z7QqpSqNLEENP8n\nf2uCsl86U8k3Sd04OlM9ISfV8xLkpNDvQrA5g9+GXQKBgQDRFOIJzUn6WSxKqkWV\nEt/IqAouZdebnItrLKKCx2alegjw2k8IwBmUtrkIf01iC73kEd+8ut+pTIfBsa1D\nzaLLzpX0StYFoyeBI6JMPg4UM0/Jo9locG+/wwl4WPuv0PTlUs21VxkdD2D/npza\nmk58Fnw2KR3v/GuzcIJdTAG1uwKBgQDBOD4MpZJ4mEiLD+4YQZIa2IdNQEI2YD+r\nLajFxSgCRsl1+MfkopaC6kctF81EQna4bOz3t3fD/58qyfEjXxD4UdJmxODBk4MS\n8U/Ijuv7xsnr5Mlh79IatAnNpCUA3VhaXx3s2+mYk2iVl7mbbWKYYB6g8RUUpKnX\nkzBVi94SnwKBgGrA1ODYVqtimIDPC5Qf/O8BDaG/EiU7+tuQALHxifF3q9T+Qlhf\nbTBHU5aJGUO0ZxJqJejBKa3Ri4dUZvk1p6eUJXCEPV7HfUYsoZN4I8wgnt5/sGPo\n9MXemZk/JdMRR9lHPA0ZGZOC5K3fmIrtOqGVAXrN56E/KuaFzapBQqY9AoGADapH\noSdYm5TRlJw0z5xbk/B6aTlBNY1LE3UwOYR/FuIgv2ov4PiqwmmFTSggyVIWCWcS\nv1ZHbyI2BJWxqzm+/oDy63fDGY2wOHe+l8Wb5PujLj7JC1clueO/yb5xK4V8CTAu\n8qB+/d53CBVp+BcdYP9zSxih0ArxRCDRy0sQEqsCgYEAw/T8N4ArExQAFnrewoOH\nDHaG7Oqi820pq1WPpJB02XFsEtI6zQZS+b8JrNUSBi1fii8M9zlPGv5yeweVsaad\nbzBmlEYbOQZJGY43JNQWokNvfCgGsbWyJmjqjrGveUonyZfyc/RM2S9i3FVGAbwb\nvomlBV2Fd7SoFilfuvrtttM=', 'Y', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '商户证书私钥');
INSERT INTO `sys_config` VALUES (18, '支付成功回调地址', 'wechat.notifyUrl', 'https://yk.shjmh.vip/webApi/payNotify', 'N', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 10:40:55', '支付成功回调地址');
INSERT INTO `sys_config` VALUES (100, '公众号id', 'wx.appId', 'wx21f003b9e880cbc8', 'N', 'admin', '2024-06-19 18:01:13', 'admin', '2025-12-07 22:00:30', '');
INSERT INTO `sys_config` VALUES (101, '公众号Secret', 'wx.appSecret', '68593ad2020600102f0a9ecedd56f596', 'N', 'admin', '2024-06-19 18:01:13', 'admin', '2025-12-07 22:00:40', '');
INSERT INTO `sys_config` VALUES (102, 'wx.accessToken', 'wx.accessToken', '99_KKKH8olhb4BvwzkGVb0K11bn1wowXaDE82bHcgq9rPOpTSRzMQ56L2kaLFZnKtIY12IukgymZ-QHgQLg3hRKW2pK1Ks2tUGXQAHzg4YVwjDfMfGu7hfg8jsMpZIALKfAAASDC', 'N', 'admin', '2024-06-19 18:01:13', 'admin', '2026-04-16 15:03:50', NULL);
INSERT INTO `sys_config` VALUES (103, '回调地址', 'wx.redirect.uri', 'https://test.cnmien.cn/h5', 'N', 'admin', NULL, 'admin', '2025-12-07 21:49:51', '');
INSERT INTO `sys_config` VALUES (104, '域名', 'wx.domain', 'https://test.cnmien.cn', 'N', 'admin', NULL, 'admin', '2025-12-07 21:49:38', '');
INSERT INTO `sys_config` VALUES (105, '公众号二维码', 'wx.gzh.qrcode', '/profile/avatar/qrcode.jpg', 'N', 'admin', NULL, 'admin', '2024-08-11 10:09:13', '');
INSERT INTO `sys_config` VALUES (106, '核销回调地址', 'wx.writeOffNotify', 'https://test.cnmien.cn/wxApi/writeOffNotify', 'N', 'admin', NULL, 'admin', '2025-12-07 21:49:25', '');
INSERT INTO `sys_config` VALUES (108, 'wx.ticket', 'wx.ticket', 'O3SMpm8bG7kJnF36aXbe85Zzvf7gm3XARb_RDCHa39HYdEjLx6H2BBuSVyQOuSLc7iM-jxZWlBm75o59_-dxYQ', 'N', 'admin', '2023-04-22 12:55:52', 'sysAdmin', '2026-04-16 15:03:50', NULL);
INSERT INTO `sys_config` VALUES (110, '微信授权地址', 'wx.auth.url', 'https://open.weixin.qq.com/connect/oauth2/authorize', 'N', 'admin', '2025-02-16 16:59:13', '', NULL, NULL);
INSERT INTO `sys_config` VALUES (111, '腾讯地图key', 'wx.map.key', '3GPBZ-NW2WB-7HSUK-JUPPU-7YWY3-3EBOQ', 'N', '', NULL, '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '部门名称',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 107 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '部门表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '收立宝再生资源平台', 0, '收立宝', '15888888888', 'slb@qq.com', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '收立宝', '15888888888', 'slb@qq.com', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '收立宝', '15888888888', 'slb@qq.com', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '收立宝', '15888888888', 'slb@qq.com', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '收立宝', '15888888888', 'slb@qq.com', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '收立宝', '15888888888', 'slb@qq.com', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '收立宝', '15888888888', 'slb@qq.com', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 65 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (30, 1, '待接单', '1', 'electric_car_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 10:58:55', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (31, 2, '待上门', '2', 'electric_car_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 10:59:07', '', NULL, '待上门');
INSERT INTO `sys_dict_data` VALUES (32, 3, '待确认价格', '3', 'electric_car_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 10:59:21', '', NULL, '待确认价格');
INSERT INTO `sys_dict_data` VALUES (33, 4, '已成交', '4', 'electric_car_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 10:59:34', '', NULL, '已成交');
INSERT INTO `sys_dict_data` VALUES (100, 5, '待打款', '5', 'electric_car_status', NULL, NULL, 'Y', '0', 'admin', '2026-07-01 16:00:00', '', NULL, '待打款');
INSERT INTO `sys_dict_data` VALUES (101, 6, '已完成', '6', 'electric_car_status', NULL, NULL, 'Y', '0', 'admin', '2026-07-01 16:00:00', '', NULL, '已完成');
INSERT INTO `sys_dict_data` VALUES (102, 7, '已取消', '7', 'electric_car_status', NULL, NULL, 'Y', '0', 'admin', '2026-07-01 16:00:00', '', NULL, '已取消');
INSERT INTO `sys_dict_data` VALUES (34, 1, '待接单', '1', 'recycle_order_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 10:59:55', '', NULL, '待接单');
INSERT INTO `sys_dict_data` VALUES (35, 2, '待上门', '2', 'recycle_order_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:00:07', '', NULL, '待上门');
INSERT INTO `sys_dict_data` VALUES (36, 3, '已完成', '3', 'recycle_order_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:00:18', '', NULL, '已完成');
INSERT INTO `sys_dict_data` VALUES (37, 4, '已取消', '4', 'recycle_order_status', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:00:27', '', NULL, '已取消');
INSERT INTO `sys_dict_data` VALUES (38, 1, '废品', '1', 'order_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:01:08', '', NULL, '废品');
INSERT INTO `sys_dict_data` VALUES (39, 2, '旧设备', '2', 'order_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:01:17', '', NULL, '旧设备');
INSERT INTO `sys_dict_data` VALUES (40, 3, '报废机动车', '3', 'order_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:01:31', '', NULL, '报废机动车');
INSERT INTO `sys_dict_data` VALUES (41, 4, '清旧货物', '4', 'order_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:01:41', '', NULL, '清旧货物');
INSERT INTO `sys_dict_data` VALUES (42, 1, '是', '1', 'yes_no', '', 'info', 'Y', '0', 'admin', '2026-01-12 11:02:18', 'admin', '2026-01-12 11:02:55', '是');
INSERT INTO `sys_dict_data` VALUES (43, 2, '否', '0', 'yes_no', NULL, 'danger', 'Y', '0', 'admin', '2026-01-12 11:02:43', '', NULL, '否');
INSERT INTO `sys_dict_data` VALUES (44, 4, '4电瓶', '4', 'car_type', '', '', 'Y', '0', 'admin', '2026-01-12 11:03:45', 'admin', '2026-01-12 11:04:10', '6电瓶');
INSERT INTO `sys_dict_data` VALUES (45, 5, '5电瓶', '5', 'car_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:04:05', '', NULL, '5电瓶');
INSERT INTO `sys_dict_data` VALUES (46, 6, '6电瓶', '6', 'car_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:04:21', '', NULL, '6电瓶');
INSERT INTO `sys_dict_data` VALUES (47, 1, '铅酸', '1', 'battery_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:05:14', '', NULL, '铅酸');
INSERT INTO `sys_dict_data` VALUES (48, 2, '锂电', '2', 'battery_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:05:27', '', NULL, '锂电');
INSERT INTO `sys_dict_data` VALUES (49, 1, '雅迪', '雅迪', 'brand_type', NULL, NULL, 'N', '0', '', NULL, '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (50, 2, '爱玛', '爱玛', 'brand_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:14:00', '', NULL, '艾玛');
INSERT INTO `sys_dict_data` VALUES (51, 3, '九号', '九号', 'brand_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:14:14', '', NULL, '九号');
INSERT INTO `sys_dict_data` VALUES (52, 3, '台铃', '台铃', 'brand_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:16:49', '', NULL, '台铃');
INSERT INTO `sys_dict_data` VALUES (53, 5, '绿源', '绿源', 'brand_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:17:06', '', NULL, '绿源');
INSERT INTO `sys_dict_data` VALUES (54, 6, '新日', '新日', 'brand_type', NULL, NULL, 'Y', '0', 'admin', '2026-01-12 11:17:39', '', NULL, '新日');
INSERT INTO `sys_dict_data` VALUES (55, 0, '其他', '0', 'img_type', NULL, 'default', 'Y', '0', 'admin', '2023-05-18 11:56:33', '', NULL, '其他');
INSERT INTO `sys_dict_data` VALUES (56, 1, '门店', '1', 'img_type', '', 'primary', 'N', '0', 'admin', '2023-05-18 11:56:51', 'admin', '2026-02-02 11:20:46', '门店');
INSERT INTO `sys_dict_data` VALUES (58, 3, '资讯', '3', 'img_type', '', 'warning', 'N', '0', 'admin', '2023-05-18 11:57:13', 'admin', '2026-02-02 11:21:40', '资讯');
INSERT INTO `sys_dict_data` VALUES (59, 0, '内嵌', '0', 'open_page', NULL, 'info', 'Y', '0', 'admin', '2023-05-18 11:57:13', '', NULL, '内嵌');
INSERT INTO `sys_dict_data` VALUES (60, 0, '外链', '1', 'open_page', NULL, 'warning', 'N', '0', 'admin', '2023-05-18 11:57:13', '', NULL, '外链');
INSERT INTO `sys_dict_data` VALUES (61, 0, '默认页面', '../default/default', 'page_url', NULL, 'default', 'Y', '0', 'admin', '2023-05-18 11:57:13', '', NULL, '默认页面');
INSERT INTO `sys_dict_data` VALUES (62, 1, '充值', '../chongzhi/chongzhi?inx=0', 'page_url', NULL, 'default', 'N', '0', 'admin', '2023-05-18 11:57:13', '', NULL, '充值');
INSERT INTO `sys_dict_data` VALUES (63, 2, '积分商城', '../points/points', 'page_url', NULL, 'default', 'N', '0', 'admin', '2023-05-18 11:57:13', '', NULL, '积分商城');
INSERT INTO `sys_dict_data` VALUES (64, 3, '团购兑换', '../chongzhi/chongzhi?inx=2', 'page_url', NULL, 'default', 'N', '0', 'admin', '2023-05-18 11:57:13', '', NULL, '卡卷兑换');
INSERT INTO `sys_dict_data` VALUES (65, 99, '其他', '其他', 'brand_type', NULL, NULL, 'Y', '0', 'admin', '2026-04-19 06:22:09', '', NULL, '其他');

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '字典类型',
  `dict_module` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT 'business' COMMENT '模块',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', 'system', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (11, '电动车订单状态', 'electric_car_status', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '电动车订单状态');
INSERT INTO `sys_dict_type` VALUES (12, '回收订单状态', 'recycle_order_status', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '回收订单状态');
INSERT INTO `sys_dict_type` VALUES (13, '电池类型', 'battery_type', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '电池类型');
INSERT INTO `sys_dict_type` VALUES (14, '是或否', 'yes_no', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '是或否');
INSERT INTO `sys_dict_type` VALUES (15, '车辆类型', 'car_type', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '车辆类型');
INSERT INTO `sys_dict_type` VALUES (16, '订单类型', 'order_type', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '订单类型');
INSERT INTO `sys_dict_type` VALUES (17, '回收类型', 'recycle_type', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '回收类型');
INSERT INTO `sys_dict_type` VALUES (18, '电动车品牌', 'brand_type', 'business', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '电动车品牌');
INSERT INTO `sys_dict_type` VALUES (19, '图片类型', 'img_type', 'business', '0', 'admin', '2026-01-07 08:33:53', 'admin', '2026-01-07 08:33:53', '图片类型');
INSERT INTO `sys_dict_type` VALUES (20, '打开页面方式', 'open_page', 'business', '0', 'admin', '2026-01-07 08:33:53', NULL, '2026-01-07 08:33:53', '打开页面方式');
INSERT INTO `sys_dict_type` VALUES (21, '页面路径', 'page_url', 'business', '0', 'admin', '2026-01-07 08:33:53', NULL, '2026-01-07 08:33:53', '小程序页面路径');

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`  (
  `job_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '定时任务调度表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2026-01-07 08:33:53', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`  (
  `job_log_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '日志信息',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '异常信息',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `login_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '登录账号',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '提示消息',
  `login_time` datetime NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status`) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 161 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (150, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-03-18 15:48:44');
INSERT INTO `sys_logininfor` VALUES (151, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-03-18 17:49:20');
INSERT INTO `sys_logininfor` VALUES (152, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-04-19 05:50:49');
INSERT INTO `sys_logininfor` VALUES (153, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '1', '密码输入错误1次', '2026-04-19 06:19:32');
INSERT INTO `sys_logininfor` VALUES (154, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '1', '密码输入错误2次', '2026-04-19 06:19:38');
INSERT INTO `sys_logininfor` VALUES (155, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-04-19 06:19:52');
INSERT INTO `sys_logininfor` VALUES (156, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-05-05 11:02:18');
INSERT INTO `sys_logininfor` VALUES (157, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '1', '密码输入错误1次', '2026-05-05 11:53:46');
INSERT INTO `sys_logininfor` VALUES (158, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-05-05 11:53:53');
INSERT INTO `sys_logininfor` VALUES (159, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-05-05 13:38:40');
INSERT INTO `sys_logininfor` VALUES (160, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-05-06 08:47:31');
INSERT INTO `sys_logininfor` VALUES (161, 'admin', '127.0.0.1', '内网IP', 'Chrome 101.0.4951.64', 'Windows >=10', '0', '登录成功', '2026-05-06 09:38:45');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '#' COMMENT '请求地址',
  `target` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '打开方式（menuItem页签 menuBlank新窗口）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `is_refresh` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '1' COMMENT '是否刷新（0刷新 1不刷新）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1313 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '回收业务', 0, 1, '#', 'menuItem', 'M', '0', '1', NULL, 'fa fa-handshake-o', 'admin', '2026-01-09 16:06:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2, '审核管理', 0, 2, '#', 'menuItem', 'M', '0', '1', '', 'fa fa-balance-scale', '', NULL, 'admin', '2026-01-11 09:32:17', '');
INSERT INTO `sys_menu` VALUES (3, '人员管理', 0, 3, '#', '', 'M', '0', '1', NULL, 'fa fa-users', '', NULL, '', NULL, '');
INSERT INTO `sys_menu` VALUES (4, '财务管理', 0, 4, '#', '', 'M', '0', '1', NULL, 'fa fa-money', '', NULL, '', NULL, '');
INSERT INTO `sys_menu` VALUES (6, '营销管理', 0, 6, '#', '', 'M', '0', '1', NULL, 'fa fa-share-alt', '', NULL, '', NULL, '');
INSERT INTO `sys_menu` VALUES (7, '内容管理', 0, 7, '#', '', 'M', '0', '1', NULL, 'fa fa-list-ul', '', NULL, '', NULL, '');
INSERT INTO `sys_menu` VALUES (8, '平台设置', 0, 8, '#', 'menuItem', 'M', '0', '1', '', 'fa fa-cogs', '', NULL, 'admin', '2026-01-12 06:48:57', '');
INSERT INTO `sys_menu` VALUES (18, '系统管理', 0, 18, '#', '', 'M', '0', '1', '', 'fa fa-gear', 'admin', '2026-01-07 08:33:53', '', NULL, '系统管理目录');
INSERT INTO `sys_menu` VALUES (19, '系统监控', 0, 19, '#', '', 'M', '0', '1', '', 'fa fa-video-camera', 'admin', '2026-01-07 08:33:53', '', NULL, '系统监控目录');
INSERT INTO `sys_menu` VALUES (20, '系统工具', 0, 20, '#', '', 'M', '0', '1', '', 'fa fa-bars', 'admin', '2026-01-07 08:33:53', '', NULL, '系统工具目录');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 18, 1, '/system/user', '', 'C', '0', '1', 'system:user:view', 'fa fa-user-o', 'admin', '2026-01-07 08:33:53', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 18, 2, '/system/role', '', 'C', '0', '1', 'system:role:view', 'fa fa-user-secret', 'admin', '2026-01-07 08:33:53', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 18, 3, '/system/menu', '', 'C', '0', '1', 'system:menu:view', 'fa fa-th-list', 'admin', '2026-01-07 08:33:53', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 18, 4, '/system/dept', '', 'C', '0', '1', 'system:dept:view', 'fa fa-outdent', 'admin', '2026-01-07 08:33:53', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 18, 5, '/system/post', '', 'C', '0', '1', 'system:post:view', 'fa fa-address-card-o', 'admin', '2026-01-07 08:33:53', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 18, 6, '/system/dict/system', '', 'C', '0', '1', 'system:dict:view', 'fa fa-bookmark-o', 'admin', '2026-01-07 08:33:53', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 18, 7, '/system/config', '', 'C', '0', '1', 'system:config:view', 'fa fa-sun-o', 'admin', '2026-01-07 08:33:53', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 18, 8, '/system/notice', '', 'C', '0', '1', 'system:notice:view', 'fa fa-bullhorn', 'admin', '2026-01-07 08:33:53', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 18, 9, '#', '', 'M', '0', '1', '', 'fa fa-pencil-square-o', 'admin', '2026-01-07 08:33:53', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 19, 1, '/monitor/online', '', 'C', '0', '1', 'monitor:online:view', 'fa fa-user-circle', 'admin', '2026-01-07 08:33:53', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 19, 2, '/monitor/job', '', 'C', '0', '1', 'monitor:job:view', 'fa fa-tasks', 'admin', '2026-01-07 08:33:53', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 19, 3, '/monitor/data', '', 'C', '0', '1', 'monitor:data:view', 'fa fa-bug', 'admin', '2026-01-07 08:33:53', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 19, 4, '/monitor/server', '', 'C', '0', '1', 'monitor:server:view', 'fa fa-server', 'admin', '2026-01-07 08:33:53', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 19, 5, '/monitor/cache', '', 'C', '0', '1', 'monitor:cache:view', 'fa fa-cube', 'admin', '2026-01-07 08:33:53', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '表单构建', 20, 1, '/tool/build', '', 'C', '0', '1', 'tool:build:view', 'fa fa-wpforms', 'admin', '2026-01-07 08:33:53', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (115, '代码生成', 20, 2, '/tool/gen', '', 'C', '0', '1', 'tool:gen:view', 'fa fa-code', 'admin', '2026-01-07 08:33:53', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (116, '系统接口', 20, 3, '/tool/swagger', '', 'C', '0', '1', 'tool:swagger:view', 'fa fa-gg', 'admin', '2026-01-07 08:33:53', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, '/monitor/operlog', '', 'C', '0', '1', 'monitor:operlog:view', 'fa fa-address-book', 'admin', '2026-01-07 08:33:53', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, '/monitor/logininfor', '', 'C', '0', '1', 'monitor:logininfor:view', 'fa fa-file-image-o', 'admin', '2026-01-07 08:33:53', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '#', '', 'F', '0', '1', 'system:user:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '#', '', 'F', '0', '1', 'system:user:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '#', '', 'F', '0', '1', 'system:user:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '#', '', 'F', '0', '1', 'system:user:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '#', '', 'F', '0', '1', 'system:user:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '#', '', 'F', '0', '1', 'system:user:import', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '#', '', 'F', '0', '1', 'system:user:resetPwd', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '#', '', 'F', '0', '1', 'system:role:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '#', '', 'F', '0', '1', 'system:role:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '#', '', 'F', '0', '1', 'system:role:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '#', '', 'F', '0', '1', 'system:role:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '#', '', 'F', '0', '1', 'system:role:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '#', '', 'F', '0', '1', 'system:menu:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '#', '', 'F', '0', '1', 'system:menu:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '#', '', 'F', '0', '1', 'system:menu:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '#', '', 'F', '0', '1', 'system:menu:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '#', '', 'F', '0', '1', 'system:dept:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '#', '', 'F', '0', '1', 'system:dept:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '#', '', 'F', '0', '1', 'system:dept:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '#', '', 'F', '0', '1', 'system:dept:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '#', '', 'F', '0', '1', 'system:post:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '#', '', 'F', '0', '1', 'system:post:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '#', '', 'F', '0', '1', 'system:post:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '#', '', 'F', '0', '1', 'system:post:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '#', '', 'F', '0', '1', 'system:post:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', 'F', '0', '1', 'system:dict:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', 'F', '0', '1', 'system:dict:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', 'F', '0', '1', 'system:dict:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', 'F', '0', '1', 'system:dict:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', 'F', '0', '1', 'system:dict:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', 'F', '0', '1', 'system:config:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', 'F', '0', '1', 'system:config:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', 'F', '0', '1', 'system:config:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', 'F', '0', '1', 'system:config:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', 'F', '0', '1', 'system:config:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', 'F', '0', '1', 'system:notice:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', 'F', '0', '1', 'system:notice:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', 'F', '0', '1', 'system:notice:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', 'F', '0', '1', 'system:notice:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', 'F', '0', '1', 'monitor:operlog:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', 'F', '0', '1', 'monitor:operlog:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '详细信息', 500, 3, '#', '', 'F', '0', '1', 'monitor:operlog:detail', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '日志导出', 500, 4, '#', '', 'F', '0', '1', 'monitor:operlog:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录查询', 501, 1, '#', '', 'F', '0', '1', 'monitor:logininfor:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '登录删除', 501, 2, '#', '', 'F', '0', '1', 'monitor:logininfor:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '日志导出', 501, 3, '#', '', 'F', '0', '1', 'monitor:logininfor:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '账户解锁', 501, 4, '#', '', 'F', '0', '1', 'monitor:logininfor:unlock', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '在线查询', 109, 1, '#', '', 'F', '0', '1', 'monitor:online:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '批量强退', 109, 2, '#', '', 'F', '0', '1', 'monitor:online:batchForceLogout', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '单条强退', 109, 3, '#', '', 'F', '0', '1', 'monitor:online:forceLogout', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务查询', 110, 1, '#', '', 'F', '0', '1', 'monitor:job:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务新增', 110, 2, '#', '', 'F', '0', '1', 'monitor:job:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务修改', 110, 3, '#', '', 'F', '0', '1', 'monitor:job:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '任务删除', 110, 4, '#', '', 'F', '0', '1', 'monitor:job:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '状态修改', 110, 5, '#', '', 'F', '0', '1', 'monitor:job:changeStatus', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '任务详细', 110, 6, '#', '', 'F', '0', '1', 'monitor:job:detail', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '任务导出', 110, 7, '#', '', 'F', '0', '1', 'monitor:job:export', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成查询', 115, 1, '#', '', 'F', '0', '1', 'tool:gen:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '生成修改', 115, 2, '#', '', 'F', '0', '1', 'tool:gen:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '生成删除', 115, 3, '#', '', 'F', '0', '1', 'tool:gen:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '预览代码', 115, 4, '#', '', 'F', '0', '1', 'tool:gen:preview', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1061, '生成代码', 115, 5, '#', '', 'F', '0', '1', 'tool:gen:code', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1180, '电动车订单', 1, 1, '/business/orderVehicle', '', 'C', '0', '1', 'business:orderVehicle:view', '#', 'admin', '2026-01-12 05:37:54', '', NULL, '电动车订单菜单');
INSERT INTO `sys_menu` VALUES (1181, '电动车订单查询', 1180, 1, '#', '', 'F', '0', '1', 'business:orderVehicle:list', '#', 'admin', '2026-01-12 05:37:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1182, '电动车订单新增', 1180, 2, '#', '', 'F', '0', '1', 'business:orderVehicle:add', '#', 'admin', '2026-01-12 05:37:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1183, '电动车订单修改', 1180, 3, '#', '', 'F', '0', '1', 'business:orderVehicle:edit', '#', 'admin', '2026-01-12 05:37:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1184, '电动车订单删除', 1180, 4, '#', '', 'F', '0', '1', 'business:orderVehicle:remove', '#', 'admin', '2026-01-12 05:37:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1185, '电动车订单导出', 1180, 5, '#', '', 'F', '0', '1', 'business:orderVehicle:export', '#', 'admin', '2026-01-12 05:37:54', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1186, '废品回收', 1, 2, '/business/recycleOrder/1', '', 'C', '0', '1', 'business:recycleOrder:view', '#', 'admin', '2026-01-12 05:38:04', '', NULL, '回收订单菜单');
INSERT INTO `sys_menu` VALUES (1187, '回收订单查询', 1186, 1, '#', '', 'F', '0', '1', 'business:recycleOrder:list', '#', 'admin', '2026-01-12 05:38:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1188, '回收订单新增', 1186, 2, '#', '', 'F', '0', '1', 'business:recycleOrder:add', '#', 'admin', '2026-01-12 05:38:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1189, '回收订单修改', 1186, 3, '#', '', 'F', '0', '1', 'business:recycleOrder:edit', '#', 'admin', '2026-01-12 05:38:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1190, '回收订单删除', 1186, 4, '#', '', 'F', '0', '1', 'business:recycleOrder:remove', '#', 'admin', '2026-01-12 05:38:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1191, '回收订单导出', 1186, 5, '#', '', 'F', '0', '1', 'business:recycleOrder:export', '#', 'admin', '2026-01-12 05:38:04', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1193, '旧设备回收', 1, 3, '/business/recycleOrder/2', '', 'C', '0', '1', 'business:order:view', '#', 'admin', '2026-01-09 21:56:38', '', NULL, '订单主菜单');
INSERT INTO `sys_menu` VALUES (1194, '报废机动车', 1, 4, '/business/recycleOrder/3', '', 'C', '0', '1', 'business:order:view', '#', 'admin', '2026-01-09 21:56:38', '', NULL, '订单主菜单');
INSERT INTO `sys_menu` VALUES (1195, '清旧货物', 1, 5, '/business/recycleOrder/4', '', 'C', '0', '1', 'business:order:view', '#', 'admin', '2026-01-09 21:56:38', '', NULL, '订单主菜单');
INSERT INTO `sys_menu` VALUES (1200, '微信用户', 3, 1, '/business/wxUser', '', 'C', '0', '1', 'business:wxUser:view', '#', 'admin', '2026-01-09 21:30:06', '', NULL, '微信用户菜单');
INSERT INTO `sys_menu` VALUES (1201, '微信用户查询', 1200, 1, '#', '', 'F', '0', '1', 'business:wxUser:list', '#', 'admin', '2026-01-09 21:30:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1202, '微信用户新增', 1200, 2, '#', '', 'F', '0', '1', 'business:wxUser:add', '#', 'admin', '2026-01-09 21:30:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1203, '微信用户修改', 1200, 3, '#', '', 'F', '0', '1', 'business:wxUser:edit', '#', 'admin', '2026-01-09 21:30:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1204, '微信用户删除', 1200, 4, '#', '', 'F', '0', '1', 'business:wxUser:remove', '#', 'admin', '2026-01-09 21:30:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1205, '微信用户导出', 1200, 5, '#', '', 'F', '0', '1', 'business:wxUser:export', '#', 'admin', '2026-01-09 21:30:06', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1206, '回收员', 3, 2, '/business/recycler', 'menuItem', 'C', '0', '1', 'business:recycler:view', '#', 'admin', '2026-01-09 21:31:02', 'admin', '2026-01-10 15:30:06', '回收员菜单');
INSERT INTO `sys_menu` VALUES (1207, '回收员查询', 1206, 1, '#', '', 'F', '0', '1', 'business:recycler:list', '#', 'admin', '2026-01-09 21:31:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1208, '回收员新增', 1206, 2, '#', '', 'F', '0', '1', 'business:recycler:add', '#', 'admin', '2026-01-09 21:31:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1209, '回收员修改', 1206, 3, '#', '', 'F', '0', '1', 'business:recycler:edit', '#', 'admin', '2026-01-09 21:31:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1210, '回收员删除', 1206, 4, '#', '', 'F', '0', '1', 'business:recycler:remove', '#', 'admin', '2026-01-09 21:31:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1211, '回收员导出', 1206, 5, '#', '', 'F', '0', '1', 'business:recycler:export', '#', 'admin', '2026-01-09 21:31:02', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1212, '业务员', 3, 3, '/business/salesman', '', 'C', '0', '1', 'business:salesman:view', '#', 'admin', '2026-01-09 21:31:19', '', NULL, '业务员菜单');
INSERT INTO `sys_menu` VALUES (1213, '业务员查询', 1212, 1, '#', '', 'F', '0', '1', 'business:salesman:list', '#', 'admin', '2026-01-09 21:31:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1214, '业务员新增', 1212, 2, '#', '', 'F', '0', '1', 'business:salesman:add', '#', 'admin', '2026-01-09 21:31:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1215, '业务员修改', 1212, 3, '#', '', 'F', '0', '1', 'business:salesman:edit', '#', 'admin', '2026-01-09 21:31:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1216, '业务员删除', 1212, 4, '#', '', 'F', '0', '1', 'business:salesman:remove', '#', 'admin', '2026-01-09 21:31:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1217, '业务员导出', 1212, 5, '#', '', 'F', '0', '1', 'business:salesman:export', '#', 'admin', '2026-01-09 21:31:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1218, '清运人员', 3, 4, '/business/transportStaff', '', 'C', '0', '1', 'business:transportStaff:view', '#', 'admin', '2026-01-09 21:33:36', '', NULL, '清运人员菜单');
INSERT INTO `sys_menu` VALUES (1219, '清运人员查询', 1218, 1, '#', '', 'F', '0', '1', 'business:transportStaff:list', '#', 'admin', '2026-01-09 21:33:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1220, '清运人员新增', 1218, 2, '#', '', 'F', '0', '1', 'business:transportStaff:add', '#', 'admin', '2026-01-09 21:33:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1221, '清运人员修改', 1218, 3, '#', '', 'F', '0', '1', 'business:transportStaff:edit', '#', 'admin', '2026-01-09 21:33:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1222, '清运人员删除', 1218, 4, '#', '', 'F', '0', '1', 'business:transportStaff:remove', '#', 'admin', '2026-01-09 21:33:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1223, '清运人员导出', 1218, 5, '#', '', 'F', '0', '1', 'business:transportStaff:export', '#', 'admin', '2026-01-09 21:33:36', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1224, '清运任务', 1, 6, '/business/transportTask', '', 'C', '0', '1', 'business:transportTask:view', '#', 'admin', '2026-01-09 21:34:39', '', NULL, '清运任务菜单');
INSERT INTO `sys_menu` VALUES (1225, '清运任务查询', 1224, 1, '#', '', 'F', '0', '1', 'business:transportTask:list', '#', 'admin', '2026-01-09 21:34:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1226, '清运任务新增', 1224, 2, '#', '', 'F', '0', '1', 'business:transportTask:add', '#', 'admin', '2026-01-09 21:34:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1227, '清运任务修改', 1224, 3, '#', '', 'F', '0', '1', 'business:transportTask:edit', '#', 'admin', '2026-01-09 21:34:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1228, '清运任务删除', 1224, 4, '#', '', 'F', '0', '1', 'business:transportTask:remove', '#', 'admin', '2026-01-09 21:34:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1229, '清运任务导出', 1224, 5, '#', '', 'F', '0', '1', 'business:transportTask:export', '#', 'admin', '2026-01-09 21:34:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1230, '门店信息', 3, 5, '/business/store', '', 'C', '0', '1', 'business:store:view', '#', 'admin', '2026-01-09 21:55:53', '', NULL, '门店信息菜单');
INSERT INTO `sys_menu` VALUES (1231, '门店信息查询', 1230, 1, '#', '', 'F', '0', '1', 'business:store:list', '#', 'admin', '2026-01-09 21:55:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1232, '门店信息新增', 1230, 2, '#', '', 'F', '0', '1', 'business:store:add', '#', 'admin', '2026-01-09 21:55:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1233, '门店信息修改', 1230, 3, '#', '', 'F', '0', '1', 'business:store:edit', '#', 'admin', '2026-01-09 21:55:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1234, '门店信息删除', 1230, 4, '#', '', 'F', '0', '1', 'business:store:remove', '#', 'admin', '2026-01-09 21:55:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1235, '门店信息导出', 1230, 5, '#', '', 'F', '0', '1', 'business:store:export', '#', 'admin', '2026-01-09 21:55:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1242, '财务流水', 4, 1, '/business/financeFlow', '', 'C', '0', '1', 'business:financeFlow:view', '#', 'admin', '2026-01-09 21:57:41', '', NULL, '财务流水菜单');
INSERT INTO `sys_menu` VALUES (1243, '财务流水查询', 1242, 1, '#', '', 'F', '0', '1', 'business:financeFlow:list', '#', 'admin', '2026-01-09 21:57:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1244, '财务流水新增', 1242, 2, '#', '', 'F', '0', '1', 'business:financeFlow:add', '#', 'admin', '2026-01-09 21:57:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1245, '财务流水修改', 1242, 3, '#', '', 'F', '0', '1', 'business:financeFlow:edit', '#', 'admin', '2026-01-09 21:57:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1246, '财务流水删除', 1242, 4, '#', '', 'F', '0', '1', 'business:financeFlow:remove', '#', 'admin', '2026-01-09 21:57:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1247, '财务流水导出', 1242, 5, '#', '', 'F', '0', '1', 'business:financeFlow:export', '#', 'admin', '2026-01-09 21:57:41', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1248, '发票信息', 4, 2, '/business/invoice', 'menuItem', 'C', '0', '1', 'business:invoice:view', '#', 'admin', '2026-01-09 21:57:52', 'admin', '2026-01-10 15:30:19', '发票信息菜单');
INSERT INTO `sys_menu` VALUES (1249, '发票信息查询', 1248, 1, '#', '', 'F', '0', '1', 'business:invoice:list', '#', 'admin', '2026-01-09 21:57:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1250, '发票信息新增', 1248, 2, '#', '', 'F', '0', '1', 'business:invoice:add', '#', 'admin', '2026-01-09 21:57:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1251, '发票信息修改', 1248, 3, '#', '', 'F', '0', '1', 'business:invoice:edit', '#', 'admin', '2026-01-09 21:57:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1252, '发票信息删除', 1248, 4, '#', '', 'F', '0', '1', 'business:invoice:remove', '#', 'admin', '2026-01-09 21:57:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1253, '发票信息导出', 1248, 5, '#', '', 'F', '0', '1', 'business:invoice:export', '#', 'admin', '2026-01-09 21:57:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1254, '基础配置', 8, 1, '/business/appleConfig', '', 'C', '0', '1', 'business:appleConfig:view', '#', 'admin', '2026-01-09 21:58:52', '', NULL, '小程序配置菜单');
INSERT INTO `sys_menu` VALUES (1255, '基础配置查询', 1254, 1, '#', '', 'F', '0', '1', 'business:appleConfig:list', '#', 'admin', '2026-01-09 21:58:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1256, '基础配置新增', 1254, 2, '#', '', 'F', '0', '1', 'business:appleConfig:add', '#', 'admin', '2026-01-09 21:58:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1257, '基础配置修改', 1254, 3, '#', '', 'F', '0', '1', 'business:appleConfig:edit', '#', 'admin', '2026-01-09 21:58:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1258, '基础配置删除', 1254, 4, '#', '', 'F', '0', '1', 'business:appleConfig:remove', '#', 'admin', '2026-01-09 21:58:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1259, '基础配置导出', 1254, 5, '#', '', 'F', '0', '1', 'business:appleConfig:export', '#', 'admin', '2026-01-09 21:58:52', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1260, '首页配置', 8, 1, '/business/homeConfig', '', 'C', '0', '1', 'business:homeConfig:view', '#', 'admin', '2023-05-18 10:04:19', '', NULL, '首页图片菜单');
INSERT INTO `sys_menu` VALUES (1261, '首页配置查询', 1260, 1, '#', '', 'F', '0', '1', 'business:homeConfig:list', '#', 'admin', '2023-05-18 10:04:19', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1266, '电动车品牌', 8, 2, '/business/brand', 'menuItem', 'C', '0', '1', 'business:brand:view', '#', 'admin', '2026-01-09 21:59:50', 'admin', '2026-01-11 09:35:39', '品牌菜单');
INSERT INTO `sys_menu` VALUES (1267, '品牌查询', 1266, 1, '#', '', 'F', '0', '1', 'business:brand:list', '#', 'admin', '2026-01-09 21:59:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1268, '品牌新增', 1266, 2, '#', '', 'F', '0', '1', 'business:brand:add', '#', 'admin', '2026-01-09 21:59:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1269, '品牌修改', 1266, 3, '#', '', 'F', '0', '1', 'business:brand:edit', '#', 'admin', '2026-01-09 21:59:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1270, '品牌删除', 1266, 4, '#', '', 'F', '0', '1', 'business:brand:remove', '#', 'admin', '2026-01-09 21:59:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1271, '品牌导出', 1266, 5, '#', '', 'F', '0', '1', 'business:brand:export', '#', 'admin', '2026-01-09 21:59:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1272, '消息通知', 7, 2, '/business/notification', '', 'C', '0', '1', 'business:notification:view', '#', 'admin', '2026-01-09 22:00:11', '', NULL, '消息通知菜单');
INSERT INTO `sys_menu` VALUES (1273, '消息通知查询', 1272, 1, '#', '', 'F', '0', '1', 'business:notification:list', '#', 'admin', '2026-01-09 22:00:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1274, '消息通知新增', 1272, 2, '#', '', 'F', '0', '1', 'business:notification:add', '#', 'admin', '2026-01-09 22:00:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1275, '消息通知修改', 1272, 3, '#', '', 'F', '0', '1', 'business:notification:edit', '#', 'admin', '2026-01-09 22:00:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1276, '消息通知删除', 1272, 4, '#', '', 'F', '0', '1', 'business:notification:remove', '#', 'admin', '2026-01-09 22:00:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1277, '消息通知导出', 1272, 5, '#', '', 'F', '0', '1', 'business:notification:export', '#', 'admin', '2026-01-09 22:00:11', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1278, '商家活动', 6, 1, '/business/storeActivity', '', 'C', '0', '1', 'business:storeActivity:view', '#', 'admin', '2026-01-09 22:00:51', '', NULL, '商家活动菜单');
INSERT INTO `sys_menu` VALUES (1279, '商家活动查询', 1278, 1, '#', '', 'F', '0', '1', 'business:storeActivity:list', '#', 'admin', '2026-01-09 22:00:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1280, '商家活动新增', 1278, 2, '#', '', 'F', '0', '1', 'business:storeActivity:add', '#', 'admin', '2026-01-09 22:00:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1281, '商家活动修改', 1278, 3, '#', '', 'F', '0', '1', 'business:storeActivity:edit', '#', 'admin', '2026-01-09 22:00:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1282, '商家活动删除', 1278, 4, '#', '', 'F', '0', '1', 'business:storeActivity:remove', '#', 'admin', '2026-01-09 22:00:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1283, '商家活动导出', 1278, 5, '#', '', 'F', '0', '1', 'business:storeActivity:export', '#', 'admin', '2026-01-09 22:00:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1284, '商家报名', 6, 2, '/business/storeActivityApply', '', 'C', '0', '1', 'business:storeActivityApply:view', '#', 'admin', '2026-01-09 22:01:05', '', NULL, '商家报名菜单');
INSERT INTO `sys_menu` VALUES (1285, '商家报名查询', 1284, 1, '#', '', 'F', '0', '1', 'business:storeActivityApply:list', '#', 'admin', '2026-01-09 22:01:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1286, '商家报名新增', 1284, 2, '#', '', 'F', '0', '1', 'business:storeActivityApply:add', '#', 'admin', '2026-01-09 22:01:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1287, '商家报名修改', 1284, 3, '#', '', 'F', '0', '1', 'business:storeActivityApply:edit', '#', 'admin', '2026-01-09 22:01:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1288, '商家报名删除', 1284, 4, '#', '', 'F', '0', '1', 'business:storeActivityApply:remove', '#', 'admin', '2026-01-09 22:01:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1289, '商家报名导出', 1284, 5, '#', '', 'F', '0', '1', 'business:storeActivityApply:export', '#', 'admin', '2026-01-09 22:01:05', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1290, '商家审核', 2, 1, '#', 'menuItem', 'C', '0', '1', NULL, 'fa fa-anchor', 'admin', '2026-01-11 09:33:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1291, '回收员审核', 2, 2, '#', 'menuItem', 'C', '0', '1', NULL, 'fa fa-tree', 'admin', '2026-01-11 09:34:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1292, '字典管理', 8, 3, '/system/dict/business', 'menuItem', 'C', '0', '1', NULL, 'fa fa-reorder', 'admin', '2026-01-12 06:50:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1309, '字典查询', 1292, 1, '#', '', 'F', '0', '1', 'system:dict:list', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1310, '字典新增', 1292, 2, '#', '', 'F', '0', '1', 'system:dict:add', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1311, '字典修改', 1292, 3, '#', '', 'F', '0', '1', 'system:dict:edit', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1312, '字典删除', 1292, 4, '#', '', 'F', '0', '1', 'system:dict:remove', '#', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1313, '业务员', 2, 3, '#', 'menuItem', 'C', '0', '1', NULL, 'fa fa-address-book-o', 'admin', '2026-01-15 11:05:39', '', NULL, '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` int NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob NULL COMMENT '公告内容',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '请求方式',
  `operator_type` int NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '返回参数',
  `status` int NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint NULL DEFAULT 0 COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type`) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status`) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (1, '字典数据', 1, 'com.recycle.web.controller.system.SysDictDataController.addSave()', 'POST', 1, 'admin', '研发部门', '/system/dict/data/add', '127.0.0.1', '内网IP', '{\"dictLabel\":[\"其他\"],\"dictValue\":[\"其他\"],\"dictType\":[\"brand_type\"],\"cssClass\":[\"\"],\"dictSort\":[\"99\"],\"listClass\":[\"\"],\"isDefault\":[\"Y\"],\"status\":[\"0\"],\"remark\":[\"其他\"]}', '{\"msg\":\"操作成功\",\"code\":0}', 0, NULL, '2026-04-19 06:22:09', 130);
INSERT INTO `sys_oper_log` VALUES (2, '代码生成', 6, 'com.recycle.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":[\"t_store_review_log\"]}', '{\"msg\":\"操作成功\",\"code\":0}', 0, NULL, '2026-05-05 11:02:39', 251);
INSERT INTO `sys_oper_log` VALUES (3, '代码生成', 2, 'com.recycle.generator.controller.GenController.editSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/edit', '127.0.0.1', '内网IP', '{\"tableId\":[\"1\"],\"tableName\":[\"t_store_review_log\"],\"tableComment\":[\"门店审核记录\"],\"className\":[\"TStoreReviewLog\"],\"functionAuthor\":[\"recycle\"],\"remark\":[\"\"],\"columns[0].columnId\":[\"1\"],\"columns[0].sort\":[\"1\"],\"columns[0].columnComment\":[\"\"],\"columns[0].javaType\":[\"Long\"],\"columns[0].javaField\":[\"id\"],\"columns[0].isInsert\":[\"1\"],\"columns[0].queryType\":[\"EQ\"],\"columns[0].htmlType\":[\"input\"],\"columns[0].dictType\":[\"\"],\"columns[1].columnId\":[\"2\"],\"columns[1].sort\":[\"2\"],\"columns[1].columnComment\":[\"门店id\"],\"columns[1].javaType\":[\"Long\"],\"columns[1].javaField\":[\"storeId\"],\"columns[1].isInsert\":[\"1\"],\"columns[1].isEdit\":[\"1\"],\"columns[1].isList\":[\"1\"],\"columns[1].isQuery\":[\"1\"],\"columns[1].queryType\":[\"EQ\"],\"columns[1].htmlType\":[\"input\"],\"columns[1].dictType\":[\"\"],\"columns[2].columnId\":[\"3\"],\"columns[2].sort\":[\"3\"],\"columns[2].columnComment\":[\"审核人Id\"],\"columns[2].javaType\":[\"Long\"],\"columns[2].javaField\":[\"reviewerId\"],\"columns[2].isInsert\":[\"1\"],\"columns[2].isEdit\":[\"1\"],\"columns[2].isQuery\":[\"1\"],\"columns[2].queryType\":[\"EQ\"],\"columns[2].htmlType\":[\"input\"],\"columns[2].dictType\":[\"\"],\"columns[3].columnId\":[\"4\"],\"columns[3].sort\":[\"4\"],\"columns[3].columnComment\":[\"审核人\"],\"columns[3].javaType\":[\"String\"],\"columns[3].javaField\":[\"reviewer\"],\"columns[3].isInsert\":[\"1\"],\"columns[3].isEdit\":[\"1\"],\"columns[3].isList\":[\"1\"],\"columns[3].isQuery\":[\"1\"],\"columns[3].queryType\":[\"EQ\"],\"columns[3].htmlType\":[\"input\"],\"columns[3].dictType\":[\"\"],\"columns[4].columnId\":[\"5\"],\"columns[4].sort\":[\"5\"],\"columns[4].columnComment\":[\"审核意见\"],\"columns[4].javaType\":[\"String\"],\"columns[4].javaField\":[\"reviewComments\"],\"columns[4].isInsert\":[\"1\"],\"columns[4].isEdit\":[\"1\"],\"columns[4].isList\":[\"1\"],\"columns[4].isQuery\":[\"1\"],\"columns[4].queryType\":[\"EQ\"],\"columns[4].htmlType\":[\"input\"],\"columns[4].dictType\":[\"\"],\"columns[5].columnId\":[\"6\"],\"columns[5].sort\":[\"6\"],\"columns[5].columnComment\":[\"操作时间\"],\"columns[5].javaType\":[\"Date\"],\"columns[5].javaField\":[\"opertTime\"],\"columns[5].isInsert\":[\"1\"],\"columns[5].', '{\"msg\":\"操作成功\",\"code\":0}', 0, NULL, '2026-05-05 11:03:44', 41);
INSERT INTO `sys_oper_log` VALUES (4, '代码生成', 2, 'com.recycle.generator.controller.GenController.editSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/edit', '127.0.0.1', '内网IP', '{\"tableId\":[\"1\"],\"tableName\":[\"t_store_review_log\"],\"tableComment\":[\"门店审核记录\"],\"className\":[\"TStoreReviewLog\"],\"functionAuthor\":[\"recycle\"],\"remark\":[\"\"],\"columns[0].columnId\":[\"1\"],\"columns[0].sort\":[\"1\"],\"columns[0].columnComment\":[\"\"],\"columns[0].javaType\":[\"Long\"],\"columns[0].javaField\":[\"id\"],\"columns[0].isInsert\":[\"1\"],\"columns[0].queryType\":[\"EQ\"],\"columns[0].htmlType\":[\"input\"],\"columns[0].dictType\":[\"\"],\"columns[1].columnId\":[\"2\"],\"columns[1].sort\":[\"2\"],\"columns[1].columnComment\":[\"门店id\"],\"columns[1].javaType\":[\"Long\"],\"columns[1].javaField\":[\"storeId\"],\"columns[1].isInsert\":[\"1\"],\"columns[1].isEdit\":[\"1\"],\"columns[1].isList\":[\"1\"],\"columns[1].isQuery\":[\"1\"],\"columns[1].queryType\":[\"EQ\"],\"columns[1].htmlType\":[\"input\"],\"columns[1].dictType\":[\"\"],\"columns[2].columnId\":[\"3\"],\"columns[2].sort\":[\"3\"],\"columns[2].columnComment\":[\"审核人Id\"],\"columns[2].javaType\":[\"Long\"],\"columns[2].javaField\":[\"reviewerId\"],\"columns[2].isInsert\":[\"1\"],\"columns[2].isEdit\":[\"1\"],\"columns[2].isQuery\":[\"1\"],\"columns[2].queryType\":[\"EQ\"],\"columns[2].htmlType\":[\"input\"],\"columns[2].dictType\":[\"\"],\"columns[3].columnId\":[\"4\"],\"columns[3].sort\":[\"4\"],\"columns[3].columnComment\":[\"审核人\"],\"columns[3].javaType\":[\"String\"],\"columns[3].javaField\":[\"reviewer\"],\"columns[3].isInsert\":[\"1\"],\"columns[3].isEdit\":[\"1\"],\"columns[3].isList\":[\"1\"],\"columns[3].isQuery\":[\"1\"],\"columns[3].queryType\":[\"EQ\"],\"columns[3].htmlType\":[\"input\"],\"columns[3].dictType\":[\"\"],\"columns[4].columnId\":[\"5\"],\"columns[4].sort\":[\"5\"],\"columns[4].columnComment\":[\"审核意见\"],\"columns[4].javaType\":[\"String\"],\"columns[4].javaField\":[\"reviewComments\"],\"columns[4].isInsert\":[\"1\"],\"columns[4].isEdit\":[\"1\"],\"columns[4].isList\":[\"1\"],\"columns[4].isQuery\":[\"1\"],\"columns[4].queryType\":[\"EQ\"],\"columns[4].htmlType\":[\"input\"],\"columns[4].dictType\":[\"\"],\"columns[5].columnId\":[\"6\"],\"columns[5].sort\":[\"6\"],\"columns[5].columnComment\":[\"操作时间\"],\"columns[5].javaType\":[\"Date\"],\"columns[5].javaField\":[\"opertTime\"],\"columns[5].isInsert\":[\"1\"],\"columns[5].', '{\"msg\":\"操作成功\",\"code\":0}', 0, NULL, '2026-05-05 11:04:00', 38);
INSERT INTO `sys_oper_log` VALUES (5, '代码生成', 8, 'com.recycle.generator.controller.GenController.download()', 'GET', 1, 'admin', '研发部门', '/tool/gen/download/t_store_review_log', '127.0.0.1', '内网IP', '\"t_store_review_log\" ', NULL, 0, NULL, '2026-05-05 11:04:04', 406);
INSERT INTO `sys_oper_log` VALUES (6, '代码生成', 3, 'com.recycle.generator.controller.GenController.remove()', 'POST', 1, 'admin', '研发部门', '/tool/gen/remove', '127.0.0.1', '内网IP', '{\"ids\":[\"1\"]}', '{\"msg\":\"操作成功\",\"code\":0}', 0, NULL, '2026-05-05 11:54:03', 104);
INSERT INTO `sys_oper_log` VALUES (7, '代码生成', 6, 'com.recycle.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":[\"t_review_log\"]}', '{\"msg\":\"操作成功\",\"code\":0}', 0, NULL, '2026-05-05 11:54:22', 91);
INSERT INTO `sys_oper_log` VALUES (8, '代码生成', 2, 'com.recycle.generator.controller.GenController.editSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/edit', '127.0.0.1', '内网IP', '{\"tableId\":[\"2\"],\"tableName\":[\"t_review_log\"],\"tableComment\":[\"审核记录\"],\"className\":[\"TReviewLog\"],\"functionAuthor\":[\"recycle\"],\"remark\":[\"\"],\"columns[0].columnId\":[\"7\"],\"columns[0].sort\":[\"1\"],\"columns[0].columnComment\":[\"\"],\"columns[0].javaType\":[\"Long\"],\"columns[0].javaField\":[\"id\"],\"columns[0].isInsert\":[\"1\"],\"columns[0].queryType\":[\"EQ\"],\"columns[0].htmlType\":[\"input\"],\"columns[0].dictType\":[\"\"],\"columns[1].columnId\":[\"8\"],\"columns[1].sort\":[\"2\"],\"columns[1].columnComment\":[\"审核类型\"],\"columns[1].javaType\":[\"String\"],\"columns[1].javaField\":[\"reviewType\"],\"columns[1].isInsert\":[\"1\"],\"columns[1].isEdit\":[\"1\"],\"columns[1].isList\":[\"1\"],\"columns[1].isQuery\":[\"1\"],\"columns[1].queryType\":[\"EQ\"],\"columns[1].htmlType\":[\"select\"],\"columns[1].dictType\":[\"\"],\"columns[2].columnId\":[\"9\"],\"columns[2].sort\":[\"3\"],\"columns[2].columnComment\":[\"父id\"],\"columns[2].javaType\":[\"Long\"],\"columns[2].javaField\":[\"parentId\"],\"columns[2].isInsert\":[\"1\"],\"columns[2].isEdit\":[\"1\"],\"columns[2].isList\":[\"1\"],\"columns[2].isQuery\":[\"1\"],\"columns[2].queryType\":[\"EQ\"],\"columns[2].htmlType\":[\"input\"],\"columns[2].dictType\":[\"\"],\"columns[3].columnId\":[\"10\"],\"columns[3].sort\":[\"4\"],\"columns[3].columnComment\":[\"审核人Id\"],\"columns[3].javaType\":[\"Long\"],\"columns[3].javaField\":[\"reviewerId\"],\"columns[3].isInsert\":[\"1\"],\"columns[3].isEdit\":[\"1\"],\"columns[3].isList\":[\"1\"],\"columns[3].isQuery\":[\"1\"],\"columns[3].queryType\":[\"EQ\"],\"columns[3].htmlType\":[\"input\"],\"columns[3].dictType\":[\"\"],\"columns[4].columnId\":[\"11\"],\"columns[4].sort\":[\"5\"],\"columns[4].columnComment\":[\"审核人\"],\"columns[4].javaType\":[\"String\"],\"columns[4].javaField\":[\"reviewer\"],\"columns[4].isInsert\":[\"1\"],\"columns[4].isEdit\":[\"1\"],\"columns[4].isList\":[\"1\"],\"columns[4].isQuery\":[\"1\"],\"columns[4].queryType\":[\"EQ\"],\"columns[4].htmlType\":[\"input\"],\"columns[4].dictType\":[\"\"],\"columns[5].columnId\":[\"12\"],\"columns[5].sort\":[\"6\"],\"columns[5].columnComment\":[\"审核意见\"],\"columns[5].javaType\":[\"String\"],\"columns[5].javaField\":[\"reviewComments\"],\"columns[5].isInsert', '{\"msg\":\"操作成功\",\"code\":0}', 0, NULL, '2026-05-05 11:54:56', 43);
INSERT INTO `sys_oper_log` VALUES (9, '代码生成', 8, 'com.recycle.generator.controller.GenController.download()', 'GET', 1, 'admin', '研发部门', '/tool/gen/download/t_review_log', '127.0.0.1', '内网IP', '\"t_review_log\" ', NULL, 0, NULL, '2026-05-05 11:54:59', 320);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int NOT NULL COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '岗位信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2026-01-07 08:33:53', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2026-01-07 08:33:53', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', '0', '0', 'admin', '2026-01-07 08:33:53', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', '0', '2', 'admin', '2026-01-07 08:33:53', '', NULL, '普通角色');
INSERT INTO `sys_role` VALUES (3, '系统管理员', 'sys-admin', 2, '1', '0', '0', 'admin', '2026-01-13 10:13:13', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `dept_id` bigint NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '角色和部门关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (3, 1);
INSERT INTO `sys_role_menu` VALUES (3, 2);
INSERT INTO `sys_role_menu` VALUES (3, 3);
INSERT INTO `sys_role_menu` VALUES (3, 4);
INSERT INTO `sys_role_menu` VALUES (3, 6);
INSERT INTO `sys_role_menu` VALUES (3, 7);
INSERT INTO `sys_role_menu` VALUES (3, 8);
INSERT INTO `sys_role_menu` VALUES (3, 18);
INSERT INTO `sys_role_menu` VALUES (3, 100);
INSERT INTO `sys_role_menu` VALUES (3, 101);
INSERT INTO `sys_role_menu` VALUES (3, 103);
INSERT INTO `sys_role_menu` VALUES (3, 104);
INSERT INTO `sys_role_menu` VALUES (3, 105);
INSERT INTO `sys_role_menu` VALUES (3, 107);
INSERT INTO `sys_role_menu` VALUES (3, 108);
INSERT INTO `sys_role_menu` VALUES (3, 500);
INSERT INTO `sys_role_menu` VALUES (3, 501);
INSERT INTO `sys_role_menu` VALUES (3, 1000);
INSERT INTO `sys_role_menu` VALUES (3, 1001);
INSERT INTO `sys_role_menu` VALUES (3, 1002);
INSERT INTO `sys_role_menu` VALUES (3, 1003);
INSERT INTO `sys_role_menu` VALUES (3, 1004);
INSERT INTO `sys_role_menu` VALUES (3, 1005);
INSERT INTO `sys_role_menu` VALUES (3, 1006);
INSERT INTO `sys_role_menu` VALUES (3, 1007);
INSERT INTO `sys_role_menu` VALUES (3, 1008);
INSERT INTO `sys_role_menu` VALUES (3, 1009);
INSERT INTO `sys_role_menu` VALUES (3, 1010);
INSERT INTO `sys_role_menu` VALUES (3, 1011);
INSERT INTO `sys_role_menu` VALUES (3, 1016);
INSERT INTO `sys_role_menu` VALUES (3, 1017);
INSERT INTO `sys_role_menu` VALUES (3, 1018);
INSERT INTO `sys_role_menu` VALUES (3, 1019);
INSERT INTO `sys_role_menu` VALUES (3, 1020);
INSERT INTO `sys_role_menu` VALUES (3, 1021);
INSERT INTO `sys_role_menu` VALUES (3, 1022);
INSERT INTO `sys_role_menu` VALUES (3, 1023);
INSERT INTO `sys_role_menu` VALUES (3, 1024);
INSERT INTO `sys_role_menu` VALUES (3, 1025);
INSERT INTO `sys_role_menu` VALUES (3, 1026);
INSERT INTO `sys_role_menu` VALUES (3, 1027);
INSERT INTO `sys_role_menu` VALUES (3, 1028);
INSERT INTO `sys_role_menu` VALUES (3, 1029);
INSERT INTO `sys_role_menu` VALUES (3, 1035);
INSERT INTO `sys_role_menu` VALUES (3, 1036);
INSERT INTO `sys_role_menu` VALUES (3, 1037);
INSERT INTO `sys_role_menu` VALUES (3, 1038);
INSERT INTO `sys_role_menu` VALUES (3, 1039);
INSERT INTO `sys_role_menu` VALUES (3, 1040);
INSERT INTO `sys_role_menu` VALUES (3, 1041);
INSERT INTO `sys_role_menu` VALUES (3, 1042);
INSERT INTO `sys_role_menu` VALUES (3, 1043);
INSERT INTO `sys_role_menu` VALUES (3, 1044);
INSERT INTO `sys_role_menu` VALUES (3, 1045);
INSERT INTO `sys_role_menu` VALUES (3, 1046);
INSERT INTO `sys_role_menu` VALUES (3, 1180);
INSERT INTO `sys_role_menu` VALUES (3, 1181);
INSERT INTO `sys_role_menu` VALUES (3, 1182);
INSERT INTO `sys_role_menu` VALUES (3, 1183);
INSERT INTO `sys_role_menu` VALUES (3, 1184);
INSERT INTO `sys_role_menu` VALUES (3, 1185);
INSERT INTO `sys_role_menu` VALUES (3, 1186);
INSERT INTO `sys_role_menu` VALUES (3, 1187);
INSERT INTO `sys_role_menu` VALUES (3, 1188);
INSERT INTO `sys_role_menu` VALUES (3, 1189);
INSERT INTO `sys_role_menu` VALUES (3, 1190);
INSERT INTO `sys_role_menu` VALUES (3, 1191);
INSERT INTO `sys_role_menu` VALUES (3, 1192);
INSERT INTO `sys_role_menu` VALUES (3, 1193);
INSERT INTO `sys_role_menu` VALUES (3, 1194);
INSERT INTO `sys_role_menu` VALUES (3, 1195);
INSERT INTO `sys_role_menu` VALUES (3, 1200);
INSERT INTO `sys_role_menu` VALUES (3, 1201);
INSERT INTO `sys_role_menu` VALUES (3, 1202);
INSERT INTO `sys_role_menu` VALUES (3, 1203);
INSERT INTO `sys_role_menu` VALUES (3, 1204);
INSERT INTO `sys_role_menu` VALUES (3, 1205);
INSERT INTO `sys_role_menu` VALUES (3, 1206);
INSERT INTO `sys_role_menu` VALUES (3, 1207);
INSERT INTO `sys_role_menu` VALUES (3, 1208);
INSERT INTO `sys_role_menu` VALUES (3, 1209);
INSERT INTO `sys_role_menu` VALUES (3, 1210);
INSERT INTO `sys_role_menu` VALUES (3, 1211);
INSERT INTO `sys_role_menu` VALUES (3, 1212);
INSERT INTO `sys_role_menu` VALUES (3, 1213);
INSERT INTO `sys_role_menu` VALUES (3, 1214);
INSERT INTO `sys_role_menu` VALUES (3, 1215);
INSERT INTO `sys_role_menu` VALUES (3, 1216);
INSERT INTO `sys_role_menu` VALUES (3, 1217);
INSERT INTO `sys_role_menu` VALUES (3, 1218);
INSERT INTO `sys_role_menu` VALUES (3, 1219);
INSERT INTO `sys_role_menu` VALUES (3, 1220);
INSERT INTO `sys_role_menu` VALUES (3, 1221);
INSERT INTO `sys_role_menu` VALUES (3, 1222);
INSERT INTO `sys_role_menu` VALUES (3, 1223);
INSERT INTO `sys_role_menu` VALUES (3, 1224);
INSERT INTO `sys_role_menu` VALUES (3, 1225);
INSERT INTO `sys_role_menu` VALUES (3, 1226);
INSERT INTO `sys_role_menu` VALUES (3, 1227);
INSERT INTO `sys_role_menu` VALUES (3, 1228);
INSERT INTO `sys_role_menu` VALUES (3, 1229);
INSERT INTO `sys_role_menu` VALUES (3, 1230);
INSERT INTO `sys_role_menu` VALUES (3, 1231);
INSERT INTO `sys_role_menu` VALUES (3, 1232);
INSERT INTO `sys_role_menu` VALUES (3, 1233);
INSERT INTO `sys_role_menu` VALUES (3, 1234);
INSERT INTO `sys_role_menu` VALUES (3, 1235);
INSERT INTO `sys_role_menu` VALUES (3, 1242);
INSERT INTO `sys_role_menu` VALUES (3, 1243);
INSERT INTO `sys_role_menu` VALUES (3, 1244);
INSERT INTO `sys_role_menu` VALUES (3, 1245);
INSERT INTO `sys_role_menu` VALUES (3, 1246);
INSERT INTO `sys_role_menu` VALUES (3, 1247);
INSERT INTO `sys_role_menu` VALUES (3, 1248);
INSERT INTO `sys_role_menu` VALUES (3, 1249);
INSERT INTO `sys_role_menu` VALUES (3, 1250);
INSERT INTO `sys_role_menu` VALUES (3, 1251);
INSERT INTO `sys_role_menu` VALUES (3, 1252);
INSERT INTO `sys_role_menu` VALUES (3, 1253);
INSERT INTO `sys_role_menu` VALUES (3, 1254);
INSERT INTO `sys_role_menu` VALUES (3, 1255);
INSERT INTO `sys_role_menu` VALUES (3, 1256);
INSERT INTO `sys_role_menu` VALUES (3, 1257);
INSERT INTO `sys_role_menu` VALUES (3, 1258);
INSERT INTO `sys_role_menu` VALUES (3, 1259);
INSERT INTO `sys_role_menu` VALUES (3, 1260);
INSERT INTO `sys_role_menu` VALUES (3, 1261);
INSERT INTO `sys_role_menu` VALUES (3, 1266);
INSERT INTO `sys_role_menu` VALUES (3, 1267);
INSERT INTO `sys_role_menu` VALUES (3, 1268);
INSERT INTO `sys_role_menu` VALUES (3, 1269);
INSERT INTO `sys_role_menu` VALUES (3, 1270);
INSERT INTO `sys_role_menu` VALUES (3, 1271);
INSERT INTO `sys_role_menu` VALUES (3, 1272);
INSERT INTO `sys_role_menu` VALUES (3, 1273);
INSERT INTO `sys_role_menu` VALUES (3, 1274);
INSERT INTO `sys_role_menu` VALUES (3, 1275);
INSERT INTO `sys_role_menu` VALUES (3, 1276);
INSERT INTO `sys_role_menu` VALUES (3, 1277);
INSERT INTO `sys_role_menu` VALUES (3, 1278);
INSERT INTO `sys_role_menu` VALUES (3, 1279);
INSERT INTO `sys_role_menu` VALUES (3, 1280);
INSERT INTO `sys_role_menu` VALUES (3, 1281);
INSERT INTO `sys_role_menu` VALUES (3, 1282);
INSERT INTO `sys_role_menu` VALUES (3, 1283);
INSERT INTO `sys_role_menu` VALUES (3, 1284);
INSERT INTO `sys_role_menu` VALUES (3, 1285);
INSERT INTO `sys_role_menu` VALUES (3, 1286);
INSERT INTO `sys_role_menu` VALUES (3, 1287);
INSERT INTO `sys_role_menu` VALUES (3, 1288);
INSERT INTO `sys_role_menu` VALUES (3, 1289);
INSERT INTO `sys_role_menu` VALUES (3, 1290);
INSERT INTO `sys_role_menu` VALUES (3, 1291);
INSERT INTO `sys_role_menu` VALUES (3, 1292);
INSERT INTO `sys_role_menu` VALUES (3, 1309);
INSERT INTO `sys_role_menu` VALUES (3, 1310);
INSERT INTO `sys_role_menu` VALUES (3, 1311);
INSERT INTO `sys_role_menu` VALUES (3, 1312);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint NULL DEFAULT NULL COMMENT '部门ID',
  `login_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL COMMENT '登录账号',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户 01注册用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '头像路径',
  `password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '盐加密',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '账号状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `pwd_update_date` datetime NULL DEFAULT NULL COMMENT '密码最后更新时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '开发人员', '00', 'slb@163.com', '15888888888', '1', '', 'c5be2b6062dfd5209e67a7d6c9d0b6c2', '0059fc', '0', '0', '127.0.0.1', '2026-05-06 09:38:45', '2026-01-07 10:41:55', 'admin', '2026-01-07 08:33:53', '', '2026-01-07 10:41:55', '管理员');
INSERT INTO `sys_user` VALUES (2, 100, 'sysAdmin', '系统管理员', '00', '', '', '0', '', '2ef887c0936c666784e313005812b23e', 'e3dc89', '0', '0', '127.0.0.1', '2026-01-15 10:56:36', '2026-01-13 10:14:04', 'admin', '2026-01-13 10:14:04', 'sysAdmin', '2026-01-13 10:19:45', '');

-- ----------------------------
-- Table structure for sys_user_online
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_online`;
CREATE TABLE `sys_user_online`  (
  `sessionId` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NOT NULL DEFAULT '' COMMENT '用户会话id',
  `login_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '登录账号',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '部门名称',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT '' COMMENT '在线状态on_line在线off_line离线',
  `start_timestamp` datetime NULL DEFAULT NULL COMMENT 'session创建时间',
  `last_access_time` datetime NULL DEFAULT NULL COMMENT 'session最后访问时间',
  `expire_time` int NULL DEFAULT 0 COMMENT '超时时间，单位为分钟',
  PRIMARY KEY (`sessionId`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '在线用户记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_online
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `post_id` bigint NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 1);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '用户和角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 3);

-- ----------------------------
-- Table structure for t_apple_config
-- ----------------------------
DROP TABLE IF EXISTS `t_apple_config`;
CREATE TABLE `t_apple_config`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '参数ID',
  `config_key` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '参数键',
  `config_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '参数值',
  `config_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '参数描述',
  `config_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '参数类型',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `config_key`(`config_key`) USING BTREE,
  INDEX `idx_config_key`(`config_key`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统参数表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_apple_config
-- ----------------------------
INSERT INTO `t_apple_config` VALUES (1, 'app_name', '再生资源回收平台', '小程序名称', 'basic', '2026-01-07 15:41:01', '2026-01-07 15:41:01');
INSERT INTO `t_apple_config` VALUES (2, 'customer_service_phone', '400-123-4567', '客服电话', 'basic', '2026-01-07 15:41:01', '2026-01-07 15:41:01');
INSERT INTO `t_apple_config` VALUES (3, 'shop_commission_rate', '0.05', '商家佣金比例', 'commission', '2026-01-07 15:41:01', '2026-01-07 15:41:01');
INSERT INTO `t_apple_config` VALUES (4, 'recycler_commission_rate', '0.03', '回收员佣金比例', 'commission', '2026-01-07 15:41:01', '2026-01-07 15:41:01');
INSERT INTO `t_apple_config` VALUES (5, 'real_name_required', '1', '是否必须实名认证', 'security', '2026-01-07 15:41:01', '2026-01-07 15:41:01');
INSERT INTO `t_apple_config` VALUES (6, 'auto_assign_recycler', '1', '是否自动分配回收员', 'order', '2026-01-07 15:41:01', '2026-01-07 15:41:01');
INSERT INTO `t_apple_config` VALUES (7, 'order_cancel_timeout', '30', '订单自动取消时间(分钟)', 'order', '2026-01-07 15:41:01', '2026-01-07 15:41:01');

-- ----------------------------
-- Table structure for t_banner
-- ----------------------------
DROP TABLE IF EXISTS `t_banner`;
CREATE TABLE `t_banner`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT 'Banner ID',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片地址',
  `jump_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '跳转地址',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '标题',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1启用 0停用',
  `start_time` datetime NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_sort`(`sort`) USING BTREE,
  INDEX `idx_time_range`(`start_time`, `end_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = 'Banner表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_banner
-- ----------------------------

-- ----------------------------
-- Table structure for t_brand
-- ----------------------------
DROP TABLE IF EXISTS `t_brand`;
CREATE TABLE `t_brand`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '品牌ID',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '品牌名称',
  `logo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '品牌logo',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1启用 0停用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_sort`(`sort`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '品牌表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_brand
-- ----------------------------
INSERT INTO `t_brand` VALUES (1, '雅迪', 'http://localhost:88/profile/upload/2026/01/10/报废车_20260110180739A001.png', 1, 1, '2026-01-07 15:41:01');
INSERT INTO `t_brand` VALUES (2, '艾玛', 'http://localhost:88/profile/upload/2026/01/10/废品回收_20260110180901A002.png', 2, 1, '2026-01-07 15:41:01');
INSERT INTO `t_brand` VALUES (3, '九号', NULL, 3, 1, '2026-01-07 15:41:01');
INSERT INTO `t_brand` VALUES (4, '极核', NULL, 4, 1, '2026-01-07 15:41:01');
INSERT INTO `t_brand` VALUES (5, '小牛', NULL, 5, 1, '2026-01-07 15:41:01');
INSERT INTO `t_brand` VALUES (6, '其他', NULL, 99, 1, '2026-01-07 15:41:01');

-- ----------------------------
-- Table structure for t_finance_flow
-- ----------------------------
DROP TABLE IF EXISTS `t_finance_flow`;
CREATE TABLE `t_finance_flow`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '流水ID',
  `order_id` bigint NULL DEFAULT NULL COMMENT '订单ID',
  `flow_type` tinyint NOT NULL COMMENT '流水类型：1支出（打款） 2收入（报名费） 3佣金支出',
  `amount` decimal(12, 2) NOT NULL COMMENT '金额',
  `target_type` tinyint NOT NULL COMMENT '对象类型：1用户 2商家 3回收员',
  `target_id` bigint NOT NULL COMMENT '对象ID',
  `voucher` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '凭证',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_flow_order_id`(`order_id`) USING BTREE,
  INDEX `idx_target_type_target_id`(`target_type`, `target_id`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  INDEX `idx_flow_type`(`flow_type`) USING BTREE,
  CONSTRAINT `fk_finance_flow_order` FOREIGN KEY (`order_id`) REFERENCES `t_order_vehicle` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '财务流水表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_finance_flow
-- ----------------------------

-- ----------------------------
-- Table structure for t_home_config
-- ----------------------------
DROP TABLE IF EXISTS `t_home_config`;
CREATE TABLE `t_home_config`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '名称',
  `config_type` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '店铺' COMMENT '类别',
  `img_path` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '照片路径',
  `target` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '0' COMMENT '打开方式：0内嵌，1外链',
  `page_url` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '页面路径',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '页面内容',
  `sort` int NULL DEFAULT NULL COMMENT '序号',
  `status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '0' COMMENT '状态(0正常,1停用)',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '首页配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_home_config
-- ----------------------------
INSERT INTO `t_home_config` VALUES (4, '电动车回收', '菜单', 'http://localhost:8092/profile/upload/2026/02/03/electric_20260203205610A005.png', '0', '/pages/orderForm/electricForm/electricForm', '', 2, '0', 'admin', '2023-06-01 15:34:56', 'admin', '2026-02-03 21:02:34', '');
INSERT INTO `t_home_config` VALUES (5, '废品回收', '菜单', 'http://localhost:8092/profile/upload/2026/02/03/waste_20260203205642A006.png', '0', '/pages/orderForm/wasteForm/wasteForm', '', 1, '0', 'admin', '2023-06-01 15:55:48', 'admin', '2026-02-03 21:02:29', '');
INSERT INTO `t_home_config` VALUES (6, '旧设备回收', '菜单', 'http://localhost:8092/profile/upload/2026/02/03/device_20260203205654A007.png', '0', '/pages/orderForm/deviceForm/deviceForm', '', 3, '0', 'admin', '2023-06-01 15:57:00', 'admin', '2026-02-03 20:57:03', '旧设备回收');
INSERT INTO `t_home_config` VALUES (7, '报废机动车', '菜单', 'http://localhost:8092/profile/upload/2026/02/03/car_20260203205716A008.png', '0', '/pages/orderForm/carForm/carForm', '', 4, '0', 'admin', '2023-06-01 15:34:56', 'admin', '2026-02-03 20:57:17', '报废机动车');
INSERT INTO `t_home_config` VALUES (8, '清旧货物', '菜单', 'http://localhost:8092/profile/upload/2026/02/03/goods_20260203205736A009.png', '0', '../default/default', '<img src=\"http://app.gzyys.cn:443/profile/upload/2023/07/11/品牌故事(1)_20230711100136A003.jpg\" />', 5, '0', 'admin', '2023-06-01 15:55:48', 'admin', '2026-02-03 20:57:37', '清旧货物');
INSERT INTO `t_home_config` VALUES (11, '服务流程', '内容', 'http://localhost:8092/profile/upload/2026/02/03/fwlc_20260203205412A002.png', '0', '/pages/common/serviceFlow/serviceFlow', '', 8, '0', '', NULL, 'admin', '2026-02-03 21:04:24', '');
INSERT INTO `t_home_config` VALUES (12, '政府补贴', '内容', 'http://localhost:8092/profile/upload/2026/02/03/zfbt_20260203205420A003.png', '0', '/pages/common/governmentSubsidy/governmentSubsidy', '', 9, '0', '', NULL, 'admin', '2026-02-03 20:54:22', '');
INSERT INTO `t_home_config` VALUES (13, '新手指引', '内容', 'http://localhost:8092/profile/upload/2026/02/03/xszy_20260203205428A004.png', '0', '/pages/common/newUserGuide/newUserGuide', '', 10, '0', '', NULL, 'admin', '2026-02-03 20:54:30', '');

-- ----------------------------
-- Table structure for t_home_img
-- ----------------------------
DROP TABLE IF EXISTS `t_home_img`;
CREATE TABLE `t_home_img`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `img_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL,
  `img_path` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '照片路径',
  `img_type` varchar(5) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '店铺',
  `shop_id` int NULL DEFAULT NULL COMMENT '店铺id',
  `room_id` int NULL DEFAULT NULL COMMENT '包间id',
  `sort` int NULL DEFAULT NULL COMMENT '序号',
  `status` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '0' COMMENT '状态(0正常,1停用)',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '首页图片' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_home_img
-- ----------------------------
INSERT INTO `t_home_img` VALUES (1, '轮播图1', 'http://app.gzyys.cn:443/profile/upload/2023/07/01/轮播图1_20230701180900A001.jpg', '1', 1, 3, 1, '0', '', '2023-05-18 10:48:18', 'sysAdmin', '2023-07-01 18:09:01', '');
INSERT INTO `t_home_img` VALUES (2, '轮播图2', 'http://app.gzyys.cn:443/profile/upload/2023/07/01/轮播图2_20230701180906A002.jpg', '0', NULL, NULL, 2, '0', '', '2023-05-18 19:58:13', 'sysAdmin', '2023-07-01 18:09:08', '');
INSERT INTO `t_home_img` VALUES (3, '轮播图3', 'http://app.gzyys.cn:443/profile/upload/2023/07/01/轮播图3_20230701180914A003.jpg', '0', NULL, NULL, 3, '0', '', '2023-05-18 19:58:28', 'sysAdmin', '2023-07-01 18:09:17', '');

-- ----------------------------
-- Table structure for t_invoice
-- ----------------------------
DROP TABLE IF EXISTS `t_invoice`;
CREATE TABLE `t_invoice`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '发票ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `invoice_type` tinyint NULL DEFAULT NULL COMMENT '发票类型：1普通发票 2增值税发票',
  `invoice_title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发票抬头',
  `tax_number` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '税号',
  `invoice_amount` decimal(12, 2) NULL DEFAULT NULL COMMENT '发票金额',
  `invoice_file` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发票文件',
  `status` tinyint NULL DEFAULT 0 COMMENT '状态：0待开票 1已开票',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '申请时间',
  `issue_time` datetime NULL DEFAULT NULL COMMENT '开票时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_order_id`(`order_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  CONSTRAINT `fk_invoice_order` FOREIGN KEY (`order_id`) REFERENCES `t_order_vehicle` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_invoice_user` FOREIGN KEY (`user_id`) REFERENCES `t_wx_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '发票信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_invoice
-- ----------------------------

-- ----------------------------
-- Table structure for t_notification
-- ----------------------------
DROP TABLE IF EXISTS `t_notification`;
CREATE TABLE `t_notification`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '通知ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `user_type` tinyint NULL DEFAULT NULL COMMENT '用户类型：1普通用户 2商家 3回收员 4清运人员 5业务员',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '通知标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '通知内容',
  `notification_type` tinyint NULL DEFAULT NULL COMMENT '通知类型：1订单通知 2系统通知 3活动通知',
  `related_id` bigint NULL DEFAULT NULL COMMENT '关联ID（如订单ID）',
  `is_read` tinyint NULL DEFAULT 0 COMMENT '是否已读 0否 1是',
  `read_time` datetime NULL DEFAULT NULL COMMENT '阅读时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id_type`(`user_id`, `user_type`) USING BTREE,
  INDEX `idx_is_read`(`is_read`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  CONSTRAINT `fk_notification_user` FOREIGN KEY (`user_id`) REFERENCES `t_wx_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '消息通知表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_notification
-- ----------------------------

-- ----------------------------
-- Table structure for t_operate_log
-- ----------------------------
DROP TABLE IF EXISTS `t_operate_log`;
CREATE TABLE `t_operate_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `user_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `user_type` tinyint NULL DEFAULT NULL COMMENT '用户类型：1管理员 2商家 3回收员 4业务员',
  `module` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作模块',
  `action` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作动作',
  `request_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请求地址',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请求方法',
  `request_params` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '请求参数',
  `ip` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'IP地址',
  `user_agent` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户代理',
  `execute_time` int NULL DEFAULT NULL COMMENT '执行时间(毫秒)',
  `status` tinyint NULL DEFAULT 1 COMMENT '操作状态：1成功 0失败',
  `error_msg` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '错误信息',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_module`(`module`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  INDEX `idx_ip`(`ip`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '操作日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_operate_log
-- ----------------------------

-- ----------------------------
-- Table structure for t_order_vehicle
-- ----------------------------
DROP TABLE IF EXISTS `t_order_vehicle`;
CREATE TABLE `t_order_vehicle`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单号',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `store_id` bigint NULL DEFAULT NULL COMMENT '门店ID',
  `status` tinyint NOT NULL COMMENT '状态：1待接单 2待上门 3待确认价格 4已成交 5待打款 6已完成 7已取消',
  `total_amount` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '成交金额',
  `shop_commission` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '商家佣金',
  `recycler_commission` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '回收员佣金',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
  `cancel_time` datetime NULL DEFAULT NULL COMMENT '取消时间',
  `complete_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `cancel_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '取消原因',
  `frame_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '车架号',
  `vehicle_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '车辆类型（6电瓶/5电瓶等）',
  `battery_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电池类型（铅酸/锂电）',
  `battery_count` int NULL DEFAULT NULL COMMENT '电池数量',
  `vehicle_photos` json NULL COMMENT '车辆照片JSON数组',
  `offer_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '门店报价',
  `pay_amount` decimal(12, 2) NULL DEFAULT NULL COMMENT '实际打款金额',
  `pay_time` datetime NULL DEFAULT NULL COMMENT '打款时间',
  `pay_voucher` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '打款凭证',
  `invoice_voucher` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '发票凭证',
  `is_paid` tinyint NULL DEFAULT 0 COMMENT '是否已打款 0否 1是',
  `is_shop_commission_paid` tinyint NULL DEFAULT 0 COMMENT '商家佣金是否发放 0否 1是',
  `shop_commission_time` datetime NULL DEFAULT NULL COMMENT '商家佣金发放时间',
  `is_recycler_commission_paid` tinyint NULL DEFAULT 0 COMMENT '回收员佣金是否发放 0否 1是',
  `recycler_commission_time` datetime NULL DEFAULT NULL COMMENT '回收员佣金发放时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `order_no`(`order_no`) USING BTREE,
  INDEX `idx_order_no`(`order_no`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_store_id`(`store_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_create_time`(`create_time`) USING BTREE,
  CONSTRAINT `fk_order_store` FOREIGN KEY (`store_id`) REFERENCES `t_store` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_order_user` FOREIGN KEY (`user_id`) REFERENCES `t_wx_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '电动车订单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_order_vehicle
-- ----------------------------

-- ----------------------------
-- Table structure for t_recycle_bin
-- ----------------------------
DROP TABLE IF EXISTS `t_recycle_bin`;
CREATE TABLE `t_recycle_bin`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '箱体ID',
  `bin_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '箱体编号',
  `bin_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '箱体名称',
  `bin_type` tinyint NULL DEFAULT NULL COMMENT '箱体类型：1废纸 2废金属 3废塑料 4其他',
  `province` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '区',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '详细地址',
  `latitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '纬度',
  `longitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '经度',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1正常 0维护 2已满',
  `capacity` decimal(8, 2) NULL DEFAULT NULL COMMENT '容量（千克）',
  `current_load` decimal(8, 2) NULL DEFAULT 0.00 COMMENT '当前负载（千克）',
  `last_collection_time` datetime NULL DEFAULT NULL COMMENT '上次收集时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `bin_no`(`bin_no`) USING BTREE,
  INDEX `idx_bin_no`(`bin_no`) USING BTREE,
  INDEX `idx_city`(`city`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '回收箱体表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_recycle_bin
-- ----------------------------

-- ----------------------------
-- Table structure for t_recycle_order
-- ----------------------------
DROP TABLE IF EXISTS `t_recycle_order`;
CREATE TABLE `t_recycle_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单号',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `order_type` tinyint NOT NULL COMMENT '订单类型：1废品 2旧设备 3报废机动车4清旧货物',
  `recycle_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回收类型（废品类型/设备类型等）',
  `recycler_id` bigint NULL DEFAULT NULL COMMENT '回收员ID（废品/设备用）',
  `status` tinyint NOT NULL COMMENT '状态：1待接单 2待上门 3已完成 4已取消',
  `total_amount` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '成交金额',
  `shop_commission` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '商家佣金',
  `recycler_commission` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '回收员佣金',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
  `cancel_time` datetime NULL DEFAULT NULL COMMENT '取消时间',
  `complete_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `cancel_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '取消原因',
  `recycle_category` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '回收类别',
  `recycle_desc` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回收描述',
  `photos_before` json NULL COMMENT '回收前照片',
  `photos_after` json NULL COMMENT '回收后照片',
  `scheduled_time` datetime NULL DEFAULT NULL COMMENT '预约上门时间',
  `actual_time` datetime NULL DEFAULT NULL COMMENT '实际上门时间',
  `offer_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '回收员报价',
  `pay_amount` decimal(12, 2) NULL DEFAULT NULL COMMENT '打款金额',
  `pay_time` datetime NULL DEFAULT NULL COMMENT '打款时间',
  `pay_voucher` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '打款凭证',
  `is_paid` tinyint NULL DEFAULT 0 COMMENT '是否已打款 0否 1是',
  `is_recycler_commission_paid` tinyint NULL DEFAULT 0 COMMENT '回收员佣金是否发放 0否 1是',
  `recycler_commission_time` datetime NULL DEFAULT NULL COMMENT '回收员佣金发放时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `order_no_r`(`order_no`) USING BTREE,
  INDEX `idx_order_no_r`(`order_no`) USING BTREE,
  INDEX `idx_user_id_r`(`user_id`) USING BTREE,
  INDEX `idx_recycler_id_r`(`recycler_id`) USING BTREE,
  INDEX `idx_order_type_r`(`order_type`) USING BTREE,
  INDEX `idx_status_r`(`status`) USING BTREE,
  INDEX `idx_create_time_r`(`create_time`) USING BTREE,
  CONSTRAINT `fk_recycle_order_id` FOREIGN KEY (`recycler_id`) REFERENCES `t_recycler` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_recycle_user_id` FOREIGN KEY (`user_id`) REFERENCES `t_wx_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '回收订单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_recycle_order
-- ----------------------------

-- ----------------------------
-- Table structure for t_recycler
-- ----------------------------
DROP TABLE IF EXISTS `t_recycler`;
CREATE TABLE `t_recycler`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '回收员ID',
  `user_id` bigint NULL DEFAULT NULL COMMENT '关联用户ID',
  `real_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '姓名',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `bank_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `bank_account` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `apply_desc` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '申请说明',
  `status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '待审核' COMMENT '状态：待审核 已通过 已拒绝 已取消',
  `apply_time` datetime NULL DEFAULT NULL COMMENT '申请时间',
  `pass_time` datetime NULL DEFAULT NULL COMMENT '通过时间',
  `total_recycle_count` int NULL DEFAULT 0 COMMENT '累计回收数',
  `total_commission` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '累计佣金',
  `total_online_hours` int NULL DEFAULT 0 COMMENT '累计在线时长（小时）',
  `is_online` tinyint NULL DEFAULT 0 COMMENT '是否在线 0否 1是',
  `last_online_time` datetime NULL DEFAULT NULL COMMENT '最后上线时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_phone`(`phone`) USING BTREE,
  INDEX `idx_id_card`(`id_card`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_is_online`(`is_online`) USING BTREE,
  CONSTRAINT `fk_recycler_user` FOREIGN KEY (`user_id`) REFERENCES `t_wx_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '回收员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_recycler
-- ----------------------------

-- ----------------------------
-- Table structure for t_review_log
-- ----------------------------
DROP TABLE IF EXISTS `t_review_log`;
CREATE TABLE `t_review_log`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `review_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_520_ci NULL DEFAULT NULL COMMENT '审核类型',
  `parent_id` int NULL DEFAULT NULL COMMENT '父id',
  `reviewer_id` int NULL DEFAULT NULL COMMENT '审核人Id',
  `reviewer` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核人',
  `review_comments` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审核意见',
  `opert_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_520_ci COMMENT = '审核记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_review_log
-- ----------------------------

-- ----------------------------
-- Table structure for t_salesman
-- ----------------------------
DROP TABLE IF EXISTS `t_salesman`;
CREATE TABLE `t_salesman`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '业务员ID',
  `user_id` bigint NULL DEFAULT NULL COMMENT '关联用户ID',
  `real_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1正常 0禁用',
  `responsible_shop_count` int NULL DEFAULT 0 COMMENT '负责门店数量',
  `total_commission` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '累计佣金',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证',
  `bank_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `bank_account` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `apply_desc` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '申请说明',
  `apply_status` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '待审核' COMMENT '申请状态：待审核 已通过 已拒绝 已取消',
  `apply_time` datetime NULL DEFAULT NULL COMMENT '申请时间',
  `pass_time` datetime NULL DEFAULT NULL COMMENT '通过时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  CONSTRAINT `fk_salesman_user` FOREIGN KEY (`user_id`) REFERENCES `t_wx_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '业务员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_salesman
-- ----------------------------

-- ----------------------------
-- Table structure for t_salesman_store
-- ----------------------------
DROP TABLE IF EXISTS `t_salesman_store`;
CREATE TABLE `t_salesman_store`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '关联ID',
  `salesman_id` bigint NOT NULL COMMENT '业务员ID',
  `store_id` bigint NOT NULL COMMENT '门店ID',
  `assign_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '分配时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_salesman_store`(`salesman_id`, `store_id`) USING BTREE,
  INDEX `idx_salesman_id`(`salesman_id`) USING BTREE,
  INDEX `idx_store_id`(`store_id`) USING BTREE,
  CONSTRAINT `fk_salesman_store` FOREIGN KEY (`store_id`) REFERENCES `t_store` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_salesman_store_salesman` FOREIGN KEY (`salesman_id`) REFERENCES `t_salesman` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '业务员-门店关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_salesman_store
-- ----------------------------

-- ----------------------------
-- Table structure for t_store
-- ----------------------------
DROP TABLE IF EXISTS `t_store`;
CREATE TABLE `t_store`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '门店ID',
  `user_id` bigint NULL DEFAULT NULL COMMENT '用户id',
  `store_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '门店名称',
  `store_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '门店图片',
  `brand_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '品牌',
  `province` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '区',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '详细地址',
  `latitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '纬度',
  `longitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '经度',
  `contact_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系电话',
  `business_license` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '营业执照图片',
  `business_hours` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '营业时间',
  `status` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '待审核' COMMENT '状态',
  `apply_time` datetime NULL DEFAULT NULL COMMENT '申请时间',
  `pass_time` datetime NULL DEFAULT NULL COMMENT '通过时间',
  `is_self_operated` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '否' COMMENT '是否直营',
  `pending_count` int NULL DEFAULT 0 COMMENT '待报价数量',
  `current_vehicles` int NULL DEFAULT 0 COMMENT '现有车辆数',
  `total_deal_count` int NULL DEFAULT 0 COMMENT '累计成交数',
  `total_deal_amount` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '累计成交金额',
  `total_commission` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '累计佣金',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_city`(`city`) USING BTREE,
  INDEX `idx_pass_time`(`pass_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '门店表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_store
-- ----------------------------

-- ----------------------------
-- Table structure for t_store_activity
-- ----------------------------
DROP TABLE IF EXISTS `t_store_activity`;
CREATE TABLE `t_store_activity`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '活动ID',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '活动标题',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '活动说明',
  `cover_image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '封面图片',
  `activity_time` datetime NULL DEFAULT NULL COMMENT '活动时间',
  `location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '活动地点',
  `fee` decimal(8, 2) NULL DEFAULT NULL COMMENT '报名费用',
  `status` tinyint NULL DEFAULT 1 COMMENT '活动状态：1进行中 0已结束',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_activity_time`(`activity_time`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '商家活动表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_store_activity
-- ----------------------------

-- ----------------------------
-- Table structure for t_store_activity_apply
-- ----------------------------
DROP TABLE IF EXISTS `t_store_activity_apply`;
CREATE TABLE `t_store_activity_apply`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '报名ID',
  `activity_id` bigint NOT NULL COMMENT '活动ID',
  `store_id` bigint NOT NULL COMMENT '商家ID',
  `contact_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系电话',
  `apply_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
  `payment_status` tinyint NULL DEFAULT 0 COMMENT '支付状态：0未支付 1已支付',
  `payment_time` datetime NULL DEFAULT NULL COMMENT '支付时间',
  `payment_order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '支付订单号',
  `is_refund` tinyint NULL DEFAULT 0 COMMENT '是否退款 0否 1是',
  `refund_time` datetime NULL DEFAULT NULL COMMENT '退款时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_activity_shop`(`activity_id`, `store_id`) USING BTREE,
  INDEX `idx_activity_id`(`activity_id`) USING BTREE,
  INDEX `idx_payment_status`(`payment_status`) USING BTREE,
  INDEX `idx_store_id`(`store_id`) USING BTREE,
  CONSTRAINT `fk_activity_apply_activity` FOREIGN KEY (`activity_id`) REFERENCES `t_store_activity` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_activity_apply_store` FOREIGN KEY (`store_id`) REFERENCES `t_store` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '商家报名表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_store_activity_apply
-- ----------------------------

-- ----------------------------
-- Table structure for t_transport_staff
-- ----------------------------
DROP TABLE IF EXISTS `t_transport_staff`;
CREATE TABLE `t_transport_staff`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '清运人员ID',
  `user_id` bigint NULL DEFAULT NULL COMMENT '关联用户ID',
  `real_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1正常 0禁用',
  `is_online` tinyint NULL DEFAULT 0 COMMENT '是否在线 0否 1是',
  `total_transport_count` int NULL DEFAULT 0 COMMENT '累计清运数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_is_online`(`is_online`) USING BTREE,
  CONSTRAINT `fk_transport_staff_user` FOREIGN KEY (`user_id`) REFERENCES `t_wx_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '清运人员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_transport_staff
-- ----------------------------

-- ----------------------------
-- Table structure for t_transport_task
-- ----------------------------
DROP TABLE IF EXISTS `t_transport_task`;
CREATE TABLE `t_transport_task`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `task_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '任务编号',
  `store_id` bigint NULL DEFAULT NULL COMMENT '门店ID',
  `transport_staff_id` bigint NULL DEFAULT NULL COMMENT '清运人员ID',
  `vehicle_count` int NULL DEFAULT 0 COMMENT '车辆数量',
  `battery_count` int NULL DEFAULT 0 COMMENT '电瓶数量',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1待清运 2清运中 3已清运',
  `scheduled_time` datetime NULL DEFAULT NULL COMMENT '计划清运时间',
  `actual_time` datetime NULL DEFAULT NULL COMMENT '实际清运时间',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `task_no`(`task_no`) USING BTREE,
  INDEX `idx_task_no`(`task_no`) USING BTREE,
  INDEX `idx_store_id`(`store_id`) USING BTREE,
  INDEX `idx_transport_staff_id`(`transport_staff_id`) USING BTREE,
  INDEX `idx_status`(`status`) USING BTREE,
  INDEX `idx_scheduled_time`(`scheduled_time`) USING BTREE,
  CONSTRAINT `fk_transport_task_staff` FOREIGN KEY (`transport_staff_id`) REFERENCES `t_transport_staff` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `fk_transport_task_store` FOREIGN KEY (`store_id`) REFERENCES `t_store` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '清运任务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_transport_task
-- ----------------------------

-- ----------------------------
-- Table structure for t_wx_user
-- ----------------------------
DROP TABLE IF EXISTS `t_wx_user`;
CREATE TABLE `t_wx_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `openid` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '小程序openid',
  `gzh_open_id` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '公众号openid',
  `union_id` varchar(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'unionId',
  `nickname` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `real_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证号',
  `is_real_auth` varchar(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '未认证' COMMENT '是否实名认证',
  `auth_time` datetime NULL DEFAULT NULL COMMENT '认证时间',
  `register_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  `ia_card_img_f` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证照片',
  `ia_card_img_z` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证照片',
  `bank_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行名称',
  `bank_account` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '银行账号',
  `status` tinyint NULL DEFAULT 0 COMMENT '用户状态',
  `order_count` int NULL DEFAULT 0 COMMENT '下单数量',
  `deal_count` int NULL DEFAULT 0 COMMENT '成交数量',
  `deal_amount` decimal(12, 2) NULL DEFAULT 0.00 COMMENT '累计成交金额',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `openid`(`openid`) USING BTREE,
  INDEX `idx_phone`(`phone`) USING BTREE,
  INDEX `idx_id_card`(`id_card`) USING BTREE,
  INDEX `idx_register_time`(`register_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '微信用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of t_wx_user
-- ----------------------------
INSERT INTO `t_wx_user` VALUES (2, NULL, 'oxsFa5qiQbU2bcYle2C2xiLnI2e0', NULL, '梦醒ノ时分', 'https://thirdwx.qlogo.cn/mmopen/vi_32/PiajxSqBRaEL2bJzIicaAaaXL0DkzP67zWJcJfsticUclvia6sDPpiaK5mUKI54yOJ6HdsB1gbd66n2Y6o04MDW03zjCoY8fzLwNrCbWib8nFiaGC7ibHbNlLzgKGw/132', '13427788592', '张跃华', '360731199209271115', '已认证', NULL, '2026-04-17 08:45:41', 'http://localhost:8092/profile/img/2026/04/17/张跃华-国徽_20260417111645A004.png', 'http://localhost:8092/profile/img/2026/04/17/张跃华-人像_20260417111642A003.png', NULL, NULL, 0, 0, 0, 0.00);

-- ----------------------------
-- View structure for dashboard_statistics
-- ----------------------------
DROP VIEW IF EXISTS `dashboard_statistics`;
CREATE ALGORITHM = UNDEFINED SQL SECURITY DEFINER VIEW `dashboard_statistics` AS select (select count(0) from `t_wx_user`) AS `total_users`,(select count(0) from `t_wx_user` `u` where (`u`.`is_real_auth` = 1)) AS `verified_users`,(select count(0) from `t_order_vehicle`) AS `total_orders`,(select count(0) from `t_store` `s` where (`s`.`status` = 1)) AS `active_stores`,(select count(0) from `t_recycler` `r` where (`r`.`status` = 1)) AS `active_recyclers`,(select sum(`o`.`total_amount`) from `t_order_vehicle` `o` where (`o`.`status` in (3,3))) AS `total_deal_amount`,(select sum(`o2`.`shop_commission`) from `t_order_vehicle` `o2`) AS `total_shop_commission`,(select sum(`o3`.`recycler_commission`) from `t_order_vehicle` `o3`) AS `total_recycler_commission`;

-- ----------------------------
-- Procedure structure for generate_order_no
-- ----------------------------
DROP PROCEDURE IF EXISTS `generate_order_no`;
delimiter ;;
CREATE PROCEDURE `generate_order_no`(OUT order_no VARCHAR(32))
BEGIN
  SET order_no = CONCAT('ORD', DATE_FORMAT(NOW(), '%Y%m%d%H%i%s'), LPAD(FLOOR(RAND() * 10000), 4, '0'));
END
;;
delimiter ;

-- ----------------------------
-- Triggers structure for table t_order_vehicle
-- ----------------------------
DROP TRIGGER IF EXISTS `after_order_insert`;
delimiter ;;
CREATE TRIGGER `after_order_insert` AFTER INSERT ON `t_order_vehicle` FOR EACH ROW BEGIN
  -- 更新用户订单统计
  UPDATE `t_wx_user` 
  SET order_count = order_count + 1 
  WHERE id = NEW.user_id;
  
  -- 如果是电动车订单，更新门店待报价数量
  IF NEW.store_id IS NOT NULL AND NEW.status = 1 THEN
    UPDATE `t_store`
    SET pending_count = pending_count + 1
    WHERE id = NEW.store_id;
  END IF;
END
;;
delimiter ;

-- ----------------------------
-- Triggers structure for table t_order_vehicle
-- ----------------------------
DROP TRIGGER IF EXISTS `after_order_update`;
delimiter ;;
CREATE TRIGGER `after_order_update` AFTER UPDATE ON `t_order_vehicle` FOR EACH ROW BEGIN
  -- 订单成交后更新用户成交统计
  IF NEW.status = 3 AND OLD.status != 3 THEN
    UPDATE `t_wx_user`
    SET deal_count = deal_count + 1,
        deal_amount = deal_amount + NEW.total_amount
    WHERE id = NEW.user_id;
    
    -- 更新门店成交统计
    IF NEW.store_id IS NOT NULL THEN
      UPDATE `t_store`
      SET total_deal_count = total_deal_count + 1,
          total_deal_amount = total_deal_amount + NEW.total_amount,
          total_commission = total_commission + NEW.shop_commission,
          current_vehicles = GREATEST(0, current_vehicles - 1)
      WHERE id = NEW.store_id;
    END IF;
    
  END IF;
  
  -- 取消订单时更新门店待报价数量
  IF NEW.status = 4 AND OLD.status = 1 AND NEW.store_id IS NOT NULL THEN
    UPDATE `t_store`
    SET pending_count = GREATEST(0, pending_count - 1)
    WHERE id = NEW.store_id;
  END IF;
END
;;
delimiter ;

-- ----------------------------
-- Triggers structure for table t_recycle_order
-- ----------------------------
DROP TRIGGER IF EXISTS `after_recycle_order_insert`;
delimiter ;;
CREATE TRIGGER `after_recycle_order_insert` AFTER INSERT ON `t_recycle_order` FOR EACH ROW BEGIN
  -- 更新用户订单统计
  UPDATE `t_wx_user` 
  SET order_count = order_count + 1 
  WHERE id = NEW.user_id;
END
;;
delimiter ;

-- ----------------------------
-- Triggers structure for table t_recycle_order
-- ----------------------------
DROP TRIGGER IF EXISTS `after_recycle_order_update`;
delimiter ;;
CREATE TRIGGER `after_recycle_order_update` AFTER UPDATE ON `t_recycle_order` FOR EACH ROW BEGIN
  -- 订单成交后更新用户成交统计
  IF NEW.status = 3 AND OLD.status != 3 THEN
    UPDATE `t_wx_user`
    SET deal_count = deal_count + 1,
        deal_amount = deal_amount + NEW.total_amount
    WHERE id = NEW.user_id;
    
    -- 更新回收员成交统计
    IF NEW.recycler_id IS NOT NULL THEN
      UPDATE `t_recycler`
      SET total_recycle_count = total_recycle_count + 1,
          total_commission = total_commission + NEW.recycler_commission
      WHERE id = NEW.recycler_id;
    END IF;
  END IF;
  
END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
