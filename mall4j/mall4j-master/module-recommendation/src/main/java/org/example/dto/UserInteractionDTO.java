package org.example.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;

/**
 * 用户行为数据传输对象
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserInteractionDTO {

    /** 用户ID */
    private Long userId;

    /** 物品ID（商品/内容等） */
    private Long itemId;

    /** 行为类型：VIEW-浏览, LIKE-点赞, COLLECT-收藏, PURCHASE-购买 */
    private String actionType;

    /** 行为权重（可自定义，如：浏览=1, 点赞=2, 收藏=3, 购买=5） */
    private Double weight;

    /** 行为时间戳 */
    private Long timestamp;
}