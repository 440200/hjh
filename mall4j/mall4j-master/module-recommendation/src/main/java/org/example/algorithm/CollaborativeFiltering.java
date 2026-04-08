package org.example.algorithm;

import org.example.dto.RecommendResultDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.math3.linear.*;
import org.springframework.stereotype.Component;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * 协同过滤算法实现
 * 支持基于用户和基于物品的协同过滤
 */
@Slf4j
@Component
public class CollaborativeFiltering {

    // 物品相似度缓存
    private Map<Long, Map<Long, Double>> itemSimilarityMatrix = new ConcurrentHashMap<>();

    // 用户相似度缓存
    private Map<Long, Map<Long, Double>> userSimilarityMatrix = new ConcurrentHashMap<>();

    /**
     * 为用户生成推荐（基于物品的协同过滤）
     */
    public List<RecommendResultDTO.RecommendedItem> recommend(
            Long userId,
            Map<Long, Map<Long, Double>> userItemMatrix,
            int topN) {

        Map<Long, Double> userRatings = userItemMatrix.get(userId);
        if (userRatings == null) return Collections.emptyList();

        // 计算推荐分数
        Map<Long, Double> recommendations = new HashMap<>();

        for (Map.Entry<Long, Double> entry : userRatings.entrySet()) {
            Long itemId = entry.getKey();
            Double rating = entry.getValue();

            // 找相似物品
            Map<Long, Double> similarItems = itemSimilarityMatrix.getOrDefault(itemId, Collections.emptyMap());

            for (Map.Entry<Long, Double> simEntry : similarItems.entrySet()) {
                Long simItemId = simEntry.getKey();
                Double similarity = simEntry.getValue();

                // 排除已交互物品
                if (!userRatings.containsKey(simItemId)) {
                    recommendations.merge(simItemId, rating * similarity, Double::sum);
                }
            }
        }

        // 排序并返回TopN
        return recommendations.entrySet().stream()
                .sorted(Map.Entry.<Long, Double>comparingByValue().reversed())
                .limit(topN)
                .map(e -> RecommendResultDTO.RecommendedItem.builder()
                        .itemId(e.getKey())
                        .score(e.getValue())
                        .reason("基于您的行为推荐")
                        .build())
                .collect(Collectors.toList());
    }

    /**
     * 计算余弦相似度
     */
    public double cosineSimilarity(Map<Long, Double> vec1, Map<Long, Double> vec2) {
        Set<Long> commonItems = new HashSet<>(vec1.keySet());
        commonItems.retainAll(vec2.keySet());

        if (commonItems.isEmpty()) return 0.0;

        double dotProduct = 0.0, norm1 = 0.0, norm2 = 0.0;

        for (Long item : commonItems) {
            dotProduct += vec1.get(item) * vec2.get(item);
        }

        for (Double val : vec1.values()) norm1 += val * val;
        for (Double val : vec2.values()) norm2 += val * val;

        return dotProduct / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    /**
     * 重建相似度矩阵
     */
    public void rebuildSimilarityMatrix(Map<Long, Map<Long, Double>> userItemMatrix) {
        log.info("开始重建相似度矩阵...");

        // 构建物品-用户倒排索引
        Map<Long, Map<Long, Double>> itemUserMatrix = new HashMap<>();
        for (Map.Entry<Long, Map<Long, Double>> entry : userItemMatrix.entrySet()) {
            Long userId = entry.getKey();
            for (Map.Entry<Long, Double> itemEntry : entry.getValue().entrySet()) {
                itemUserMatrix
                        .computeIfAbsent(itemEntry.getKey(), k -> new HashMap<>())
                        .put(userId, itemEntry.getValue());
            }
        }

        // 计算物品相似度
        itemSimilarityMatrix.clear();
        List<Long> items = new ArrayList<>(itemUserMatrix.keySet());

        for (int i = 0; i < items.size(); i++) {
            Long item1 = items.get(i);
            Map<Long, Double> item1Users = itemUserMatrix.get(item1);

            for (int j = i + 1; j < items.size(); j++) {
                Long item2 = items.get(j);
                Map<Long, Double> item2Users = itemUserMatrix.get(item2);

                double similarity = cosineSimilarity(item1Users, item2Users);

                if (similarity > 0.1) { // 过滤低相似度
                    itemSimilarityMatrix
                            .computeIfAbsent(item1, k -> new HashMap<>())
                            .put(item2, similarity);
                    itemSimilarityMatrix
                            .computeIfAbsent(item2, k -> new HashMap<>())
                            .put(item1, similarity);
                }
            }
        }

        log.info("相似度矩阵重建完成, 物品数: {}", items.size());
    }

    /**
     * 查找相似物品
     */
    public List<RecommendResultDTO.RecommendedItem> findSimilarItems(
            Long itemId,
            Map<Long, Map<Long, Double>> userItemMatrix,
            int topN) {

        Map<Long, Double> similarItems = itemSimilarityMatrix.getOrDefault(itemId, Collections.emptyMap());

        return similarItems.entrySet().stream()
                .sorted(Map.Entry.<Long, Double>comparingByValue().reversed())
                .limit(topN)
                .map(e -> RecommendResultDTO.RecommendedItem.builder()
                        .itemId(e.getKey())
                        .score(e.getValue())
                        .reason("与该物品相似")
                        .build())
                .collect(Collectors.toList());
    }
}