/*
 Navicat Premium Data Transfer

 Source Server         : local
 Source Server Type    : MySQL
 Source Server Version : 80028
 Source Host           : localhost:3306
 Source Schema         : shiro_jwt_vue_file

 Target Server Type    : MySQL
 Target Server Version : 80028
 File Encoding         : 65001

 Date: 22/04/2023 00:52:29
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for files
-- ----------------------------
DROP TABLE IF EXISTS `files`;
CREATE TABLE `files`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '文件名称',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '文件类型',
  `size` bigint(0) NULL DEFAULT NULL COMMENT '文件大小(kb)',
  `url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '下载链接',
  `md5` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '文件md5',
  `is_delete` tinyint(1) NULL DEFAULT 0 COMMENT '是否删除',
  `enable` tinyint(1) NULL DEFAULT 1 COMMENT '是否禁用链接',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 68 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of files
-- ----------------------------
INSERT INTO `files` VALUES (69, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230421052553000000051.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-21 17:25:53', '2023-04-21 17:26:05');
INSERT INTO `files` VALUES (70, 'share_ee75f3c80f365477f4825173824fbde4.mp4', 'mp4', 21346, 'http://localhost:9090/files/20230421061005000000174.mp4', 'd2549e49792fd8a318ac53a6cad19f5e', 1, 1, '2023-04-21 18:10:05', '2023-04-21 18:11:37');
INSERT INTO `files` VALUES (71, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230421083141000000448.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-21 20:31:41', NULL);
INSERT INTO `files` VALUES (72, 'share_ee75f3c80f365477f4825173824fbde4.mp4', 'mp4', 21346, 'http://localhost:9090/files/20230421095858000000507.mp4', 'd2549e49792fd8a318ac53a6cad19f5e', 1, 1, '2023-04-21 21:58:59', '2023-04-22 00:37:48');
INSERT INTO `files` VALUES (73, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230422123830000000890.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-22 00:38:31', NULL);
INSERT INTO `files` VALUES (74, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422123830000000890.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:38:31', NULL);
INSERT INTO `files` VALUES (75, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230422124020000000767.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-22 00:40:21', NULL);
INSERT INTO `files` VALUES (76, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422124102000000696.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:41:03', NULL);
INSERT INTO `files` VALUES (77, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230422124102000000700.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-22 00:41:03', NULL);
INSERT INTO `files` VALUES (78, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422124159000000478.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:41:59', NULL);
INSERT INTO `files` VALUES (79, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230422124327000000625.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-22 00:43:28', NULL);
INSERT INTO `files` VALUES (80, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422124428000000468.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:44:28', NULL);
INSERT INTO `files` VALUES (81, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230422124428000000471.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-22 00:44:28', NULL);
INSERT INTO `files` VALUES (82, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422124507000000069.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:45:07', NULL);
INSERT INTO `files` VALUES (83, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422124526000000682.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:45:27', NULL);
INSERT INTO `files` VALUES (84, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422124558000000627.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:45:59', NULL);
INSERT INTO `files` VALUES (85, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230422124658000000838.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-22 00:46:59', NULL);
INSERT INTO `files` VALUES (86, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422125023000000783.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:50:24', NULL);
INSERT INTO `files` VALUES (87, 'lgy.jpg', 'jpg', 35, 'http://localhost:9090/files/20230422125107000000118.jpg', 'eb81db8974a4924ba39ccc049c078516', 1, 1, '2023-04-22 00:51:07', NULL);
INSERT INTO `files` VALUES (88, 'lgy.png', 'png', 197, 'http://localhost:9090/files/20230422125107000000121.png', '466ebb0a2ea027b04ab2f60f2dcbf1f6', 1, 1, '2023-04-22 00:51:07', NULL);

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict`  (
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '名称',
  `value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '内容',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '类型'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict
-- ----------------------------
INSERT INTO `sys_dict` VALUES ('user', 'el-icon-user', 'icon');
INSERT INTO `sys_dict` VALUES ('house', 'el-icon-house', 'icon');
INSERT INTO `sys_dict` VALUES ('menu', 'el-icon-menu', 'icon');
INSERT INTO `sys_dict` VALUES ('s-custom', 'el-icon-s-custom', 'icon');
INSERT INTO `sys_dict` VALUES ('s-grid', 'el-icon-s-grid', 'icon');
INSERT INTO `sys_dict` VALUES ('document', 'el-icon-document', 'icon');
INSERT INTO `sys_dict` VALUES ('coffee', 'el-icon-coffee\r\n', 'icon');
INSERT INTO `sys_dict` VALUES ('s-marketing', 'el-icon-s-marketing', 'icon');
INSERT INTO `sys_dict` VALUES ('files', 'el-icon-files', 'icon');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '名称',
  `path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '路径',
  `icon` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '图标',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `permission` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '权限标识',
  `pid` int(0) NULL DEFAULT NULL COMMENT '父级id',
  `page_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '页面路径',
  `sort_num` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `is_delete` tinyint(0) NULL DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (4, '系统管理', NULL, 'el-icon-s-grid', NULL, NULL, NULL, NULL, 300, NULL, NULL, 0);
INSERT INTO `sys_menu` VALUES (5, '用户管理', '/user', 'el-icon-user', NULL, 'user', 4, 'User', 301, NULL, '2023-04-20 10:17:23', 0);
INSERT INTO `sys_menu` VALUES (6, '角色管理', '/role', 'el-icon-s-custom', NULL, 'role', 4, 'Role', 302, NULL, '2023-04-20 10:53:11', 0);
INSERT INTO `sys_menu` VALUES (7, '菜单管理', '/menu', 'el-icon-menu', NULL, NULL, 4, 'Menu', 303, NULL, NULL, 0);
INSERT INTO `sys_menu` VALUES (10, '主页', '/home', 'el-icon-house', '主页', NULL, NULL, 'Home', 0, NULL, '2023-04-20 09:45:07', 0);
INSERT INTO `sys_menu` VALUES (47, '文件管理', '/allfile', 'el-icon-files', NULL, 'file', 4, 'File', 304, '2023-04-21 17:02:22', '2023-04-21 17:05:54', 0);

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `role_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '唯一标识',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '描述',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `is_delete` tinyint(0) NULL DEFAULT 0 COMMENT '是否删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, 'admin', '超级管理员', '烦烦烦', NULL, '2023-04-20 09:32:12', 0);
INSERT INTO `sys_role` VALUES (2, 'user', '普通用户', NULL, NULL, NULL, 0);
INSERT INTO `sys_role` VALUES (3, 'vip', 'Vip用户', NULL, NULL, NULL, 0);
INSERT INTO `sys_role` VALUES (5, 'aa', 'aa', 'aa', '2023-04-21 23:30:38', '2023-04-21 23:32:45', 1);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色id',
  `menu_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '菜单id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色-菜单-关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES ('1', '10', '2023-04-21 17:02:29', NULL);
INSERT INTO `sys_role_menu` VALUES ('1', '4', '2023-04-21 17:02:29', NULL);
INSERT INTO `sys_role_menu` VALUES ('1', '47', '2023-04-21 17:02:29', NULL);
INSERT INTO `sys_role_menu` VALUES ('1', '5', '2023-04-21 17:02:29', NULL);
INSERT INTO `sys_role_menu` VALUES ('1', '6', '2023-04-21 17:02:29', NULL);
INSERT INTO `sys_role_menu` VALUES ('1', '7', '2023-04-21 17:02:29', NULL);
INSERT INTO `sys_role_menu` VALUES ('2', '4', '2023-04-21 12:01:35', NULL);
INSERT INTO `sys_role_menu` VALUES ('2', '5', '2023-04-21 12:01:35', NULL);
INSERT INTO `sys_role_menu` VALUES ('2', '6', '2023-04-21 12:01:35', NULL);
INSERT INTO `sys_role_menu` VALUES ('3', '10', '2023-04-21 23:35:53', NULL);
INSERT INTO `sys_role_menu` VALUES ('3', '4', '2023-04-21 23:35:53', NULL);
INSERT INTO `sys_role_menu` VALUES ('3', '48', '2023-04-21 23:35:53', NULL);
INSERT INTO `sys_role_menu` VALUES ('3', '6', '2023-04-21 23:35:53', NULL);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `password` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '昵称',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phonenumber` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '地址',
  `avatar_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'http://localhost:9090/files/20230409082108000000936.jpg' COMMENT '头像',
  `is_delete` tinyint(0) NULL DEFAULT 0 COMMENT '是否删除',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 36 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '202cb962ac59075b964b07152d234b70', '无所谓^_^', '2673152463@qq.com', '2673152463', '浙江省', 'http://localhost:9090/files/20230421052553000000051.jpg', 0, '2022-01-22 21:10:27', '2023-04-22 00:11:30');
INSERT INTO `sys_user` VALUES (16, 'jjj', '123', '小黑子', '2', '2', '2', NULL, 0, '2022-02-26 22:10:14', NULL);
INSERT INTO `sys_user` VALUES (17, '333', '202cb962ac59075b964b07152d234b70', '我是三三哦豁', '3', '2673152463', '3', 'http://localhost:9090/files/20230409082108000000936.jpg', 0, '2022-02-26 22:10:18', '2023-04-21 23:30:49');
INSERT INTO `sys_user` VALUES (18, 'nzz', '202cb962ac59075b964b07152d234b70', '哪吒', '2', '2', '2', '', 1, '2022-03-29 16:59:44', '2023-04-21 23:16:50');
INSERT INTO `sys_user` VALUES (25, 'sir', '202cb962ac59075b964b07152d234b70', '安琪拉', NULL, NULL, NULL, NULL, 1, '2022-06-08 17:00:47', '2023-04-21 23:16:50');
INSERT INTO `sys_user` VALUES (26, 'err', '202cb962ac59075b964b07152d234b70', '妲己', '11', '1', '1', NULL, 1, '2022-07-08 17:20:01', '2023-04-21 23:10:29');
INSERT INTO `sys_user` VALUES (28, 'ddd', '202cb962ac59075b964b07152d234b70', 'ddd', '', '', '', 'http://localhost:9090/file/7de0e50f915547539db12023cf997276.jpg', 1, '2022-11-09 10:41:07', '2023-04-21 23:10:29');
INSERT INTO `sys_user` VALUES (29, 'ffff', '202cb962ac59075b964b07152d234b70', 'ffff', NULL, NULL, NULL, NULL, 1, '2022-12-10 11:53:31', '2023-04-21 23:10:29');
INSERT INTO `sys_user` VALUES (36, 'aaa', '47bce5c74f589f4867dbd57e9ca9f808', NULL, NULL, NULL, NULL, 'http://localhost:9090/files/20230409082108000000936.jpg', 1, '2023-04-21 22:45:25', '2023-04-21 23:10:16');
INSERT INTO `sys_user` VALUES (37, 'fff', '343d9040a671c45832ee5381860e2996', NULL, NULL, NULL, NULL, 'http://localhost:9090/files/20230409082108000000936.jpg', 1, '2023-04-21 23:02:56', '2023-04-21 23:17:24');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户id',
  `role_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户-角色关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES ('1', '1', '2023-04-20 11:03:24', NULL);
INSERT INTO `sys_user_role` VALUES ('16', '1', '2023-04-20 18:02:49', NULL);
INSERT INTO `sys_user_role` VALUES ('16', '2', '2023-04-20 18:02:49', NULL);
INSERT INTO `sys_user_role` VALUES ('17', '2', '2023-04-21 23:32:37', NULL);
INSERT INTO `sys_user_role` VALUES ('35', '1', '2023-04-20 09:07:19', NULL);

SET FOREIGN_KEY_CHECKS = 1;
