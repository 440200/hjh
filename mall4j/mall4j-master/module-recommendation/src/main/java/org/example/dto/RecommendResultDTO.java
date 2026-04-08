package org.example.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import java.util.List;

/**
 * 推荐结果数据传输对象
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecommendResultDTO {

    /** 用户ID */
    private Long userId;

    /** 推荐物品列表 */
    private List<RecommendedItem> items;

    /** 推荐算法类型 */
    private String algorithmType;

    /** 推荐时间 */
    private Long recommendTime;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RecommendedItem {
        /** 物品ID */
        private Long itemId;
        /** 推荐分数 */
        private Double score;
        /** 推荐理由 */
        private String reason;
    }
}