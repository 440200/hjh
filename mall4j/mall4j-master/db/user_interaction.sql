-- 用户行为数据表
CREATE TABLE `tz_user_interaction` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` varchar(32) NOT NULL COMMENT '用户ID',
  `item_id` bigint(20) NOT NULL COMMENT '物品ID（商品ID）',
  `action_type` varchar(20) NOT NULL COMMENT '行为类型：VIEW-浏览, LIKE-点赞, COLLECT-收藏, PURCHASE-购买',
  `weight` double DEFAULT 1.0 COMMENT '行为权重',
  `timestamp` bigint(20) NOT NULL COMMENT '行为时间戳',
  `create_time` datetime NOT NULL COMMENT '创建时间',
  `update_time` datetime NOT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_item` (`user_id`,`item_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_item_id` (`item_id`),
  KEY `idx_timestamp` (`timestamp`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='用户行为数据';