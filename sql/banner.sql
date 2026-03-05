-- ----------------------------
-- 轮播图表
-- ----------------------------
DROP TABLE IF EXISTS `sys_banner`;
CREATE TABLE `sys_banner` (
  `banner_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '轮播图ID',
  `title` varchar(100) DEFAULT NULL COMMENT '标题',
  `image_url` varchar(500) NOT NULL COMMENT '图片地址',
  `link_url` varchar(500) DEFAULT NULL COMMENT '跳转链接',
  `sort_order` int(11) DEFAULT '0' COMMENT '排序号',
  `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`banner_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='轮播图表';

-- ----------------------------
-- 初始化轮播图数据
-- ----------------------------
INSERT INTO `sys_banner` VALUES (1, '欢迎访问钢材网站', '/upload/banner/banner1.jpg', '/', 1, '0', 'admin', sysdate(), '', NULL, '首页轮播图1');
INSERT INTO `sys_banner` VALUES (2, '优质钢材供应商', '/upload/banner/banner2.jpg', '/products', 2, '0', 'admin', sysdate(), '', NULL, '首页轮播图2');
INSERT INTO `sys_banner` VALUES (3, '联系我们', '/upload/banner/banner3.jpg', '/contact', 3, '0', 'admin', sysdate(), '', NULL, '首页轮播图3');
