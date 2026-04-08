package org.example.service.impl;

import org.example.algorithm.CollaborativeFiltering;
import org.example.dto.UserInteractionDTO;
import org.example.dto.RecommendResultDTO;
import org.example.service.RecommendService;
import com.yami.shop.bean.model.UserInteraction;
import com.yami.shop.bean.model.Product;
import com.yami.shop.dao.UserInteractionMapper;
import com.yami.shop.dao.ProductMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;
import java.util.Date;

/**
 * 推荐服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RecommendServiceImpl implements org.example.service.RecommendService {

    private final CollaborativeFiltering collaborativeFiltering;
    private final UserInteractionMapper userInteractionMapper;
    private final ProductMapper productMapper;

    // 内存缓存用户行为矩阵（用于提高性能）
    private final Map<Long, Map<Long, Double>> userItemMatrixCache = new ConcurrentHashMap<>();

    @Override
    public RecommendResultDTO recommendForUser(Long userId, int count) {
        log.info("为用户 {} 生成推荐, 数量: {}", userId, count);

        // 获取用户历史行为（从数据库）
        Map<Long, Double> userPreferences = getUserItemMatrix().get(userId);

        if (userPreferences == null || userPreferences.isEmpty()) {
            log.warn("用户 {} 无历史行为数据，使用冷启动推荐", userId);
            List<RecommendResultDTO.RecommendedItem> coldRecommendations = recommendForColdUser(userId, count);
            return RecommendResultDTO.builder()
                    .userId(userId)
                    .items(coldRecommendations)
                    .algorithmType("COLD_START")
                    .recommendTime(System.currentTimeMillis())
                    .build();
        }

        // 调用协同过滤算法
        List<RecommendResultDTO.RecommendedItem> recommendations = 
                collaborativeFiltering.recommend(userId, getUserItemMatrix(), count);

        // 如果协同过滤推荐为空，使用冷启动推荐
        if (recommendations == null || recommendations.isEmpty()) {
            log.warn("协同过滤推荐为空，使用冷启动推荐", userId);
            List<RecommendResultDTO.RecommendedItem> coldRecommendations = recommendForColdUser(userId, count);
            return RecommendResultDTO.builder()
                    .userId(userId)
                    .items(coldRecommendations)
                    .algorithmType("COLD_START")
                    .recommendTime(System.currentTimeMillis())
                    .build();
        }

        return RecommendResultDTO.builder()
                .userId(userId)
                .items(recommendations)
                .algorithmType("COLLABORATIVE_FILTERING")
                .recommendTime(System.currentTimeMillis())
                .build();
    }

    /**
     * 冷启动推荐方法
     * 为无历史行为的新用户提供推荐
     */
    private List<RecommendResultDTO.RecommendedItem> recommendForColdUser(Long userId, int count) {
        log.info("为新用户 {} 生成冷启动推荐, 数量: {}", userId, count);
        
        // 基于热门商品推荐
        List<RecommendResultDTO.RecommendedItem> hotItems = getHotItems(count);
        
        return hotItems;
    }

    /**
     * 获取热门商品
     * 基于用户行为数据计算热门商品
     */
    private List<RecommendResultDTO.RecommendedItem> getHotItems(int count) {
        // 从用户行为矩阵中计算热门商品
        Map<Long, Double> itemPopularity = new ConcurrentHashMap<>();
        
        // 遍历所有用户行为，计算商品热度
        getUserItemMatrix().values().forEach(userPreferences -> {
            userPreferences.forEach((itemId, weight) -> {
                itemPopularity.merge(itemId, weight, Double::sum);
            });
        });
        
        // 如果没有热度数据，或者热度数据中的商品ID不存在，从商品数据库中获取热门商品
        if (itemPopularity.isEmpty() || !validateItemIds(itemPopularity.keySet())) {
            log.info("从商品数据库获取热门商品");
            try {
                // 从商品数据库中获取销量最高的商品
                QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
                queryWrapper.eq("status", 1) // 只获取上架商品
                           .orderByDesc("sold_num") // 按销量降序
                           .last("LIMIT " + count);
                
                List<Product> hotProducts = productMapper.selectList(queryWrapper);
                
                if (hotProducts != null && !hotProducts.isEmpty()) {
                    itemPopularity.clear(); // 清空虚拟商品数据
                    for (int i = 0; i < hotProducts.size(); i++) {
                        Product product = hotProducts.get(i);
                        itemPopularity.put(product.getProdId(), 5.0 - i * 0.3); // 热度递减
                    }
                } else {
                    // 如果数据库中没有商品，使用默认商品ID
                    log.warn("商品数据库中没有商品，使用默认商品ID");
                    long[] hotItemIds = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
                    for (int i = 0; i < hotItemIds.length && i < count; i++) {
                        itemPopularity.put(hotItemIds[i], 5.0 - i * 0.3); // 热度递减
                    }
                }
            } catch (Exception e) {
                log.error("从商品数据库获取热门商品失败", e);
                // 使用默认商品ID
                long[] hotItemIds = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
                for (int i = 0; i < hotItemIds.length && i < count; i++) {
                    itemPopularity.put(hotItemIds[i], 5.0 - i * 0.3); // 热度递减
                }
            }
        }
        
        // 按热度排序，取前count个
        return itemPopularity.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(count)
                .map(entry -> RecommendResultDTO.RecommendedItem.builder()
                        .itemId(entry.getKey())
                        .score(entry.getValue())
                        .reason("热门商品推荐")
                        .build())
                .collect(Collectors.toList());
    }
    
    /**
     * 验证商品ID是否存在且上架
     */
    private boolean validateItemIds(Set<Long> itemIds) {
        for (Long itemId : itemIds) {
            Product product = productMapper.selectById(itemId);
            if (product == null || product.getStatus() != 1) {
                log.warn("商品ID {} 不存在或未上架", itemId);
                return false;
            }
        }
        return true;
    }

    @Override
    @Transactional
    public void importUserInteractions(List<UserInteractionDTO> interactions) {
        log.info("批量导入用户行为数据, 数量: {}", interactions.size());

        // 转换为数据库实体
        List<UserInteraction> userInteractions = interactions.stream().map(dto -> {
            UserInteraction interaction = new UserInteraction();
            interaction.setUserId(dto.getUserId().toString());
            interaction.setItemId(dto.getItemId());
            interaction.setActionType(dto.getActionType());
            interaction.setWeight(dto.getWeight());
            interaction.setTimestamp(dto.getTimestamp());
            interaction.setCreateTime(new Date());
            interaction.setUpdateTime(new Date());
            return interaction;
        }).collect(Collectors.toList());

        // 批量插入
        if (!userInteractions.isEmpty()) {
            userInteractionMapper.batchInsert(userInteractions);
        }

        // 清除缓存，重新加载
        userItemMatrixCache.clear();

        // 重新计算相似度矩阵
        collaborativeFiltering.rebuildSimilarityMatrix(getUserItemMatrix());
    }

    @Override
    @Transactional
    public void recordInteraction(UserInteractionDTO interaction) {
        log.info("记录用户行为: 用户ID={}, 物品ID={}, 行为类型={}", 
                interaction.getUserId(), interaction.getItemId(), interaction.getActionType());

        // 检查是否已存在该用户对该物品的行为
        UserInteraction existing = userInteractionMapper.selectByUserIdAndItemId(
                interaction.getUserId().toString(), interaction.getItemId());

        if (existing != null) {
            // 更新现有行为
            existing.setWeight(existing.getWeight() + interaction.getWeight());
            existing.setActionType(interaction.getActionType());
            existing.setTimestamp(interaction.getTimestamp());
            existing.setUpdateTime(new Date());
            userInteractionMapper.updateById(existing);
        } else {
            // 创建新行为
            UserInteraction newInteraction = new UserInteraction();
            newInteraction.setUserId(interaction.getUserId().toString());
            newInteraction.setItemId(interaction.getItemId());
            newInteraction.setActionType(interaction.getActionType());
            newInteraction.setWeight(interaction.getWeight());
            newInteraction.setTimestamp(interaction.getTimestamp());
            newInteraction.setCreateTime(new Date());
            newInteraction.setUpdateTime(new Date());
            userInteractionMapper.insert(newInteraction);
        }

        // 清除缓存
        userItemMatrixCache.clear();
    }

    @Override
    public List<RecommendResultDTO.RecommendedItem> getSimilarItems(Long itemId, int count) {
        return collaborativeFiltering.findSimilarItems(itemId, getUserItemMatrix(), count);
    }

    /**
     * 从数据库获取用户行为矩阵
     */
    private Map<Long, Map<Long, Double>> getUserItemMatrix() {
        if (userItemMatrixCache.isEmpty()) {
            try {
                // 从数据库加载数据
                List<Map<String, Object>> matrixData = userInteractionMapper.selectUserItemMatrix();
                
                for (Map<String, Object> data : matrixData) {
                    Long userId = Long.parseLong(data.get("user_id").toString());
                    Long itemId = Long.parseLong(data.get("item_id").toString());
                    Double weight = Double.parseDouble(data.get("weight").toString());
                    
                    userItemMatrixCache
                            .computeIfAbsent(userId, k -> new ConcurrentHashMap<>())
                            .put(itemId, weight);
                }
            } catch (Exception e) {
                log.warn("从数据库加载用户行为矩阵失败，使用默认数据", e);
                // 提供默认的热门商品数据
                addDefaultHotItems();
            }
        }
        return userItemMatrixCache;
    }

    /**
     * 添加默认的热门商品数据
     * 当数据库中没有数据时使用
     */
    private void addDefaultHotItems() {
        try {
            // 从商品数据库中获取销量最高的商品
            QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("status", 1) // 只获取上架商品
                       .orderByDesc("sold_num") // 按销量降序
                       .last("LIMIT 10");
            
            List<Product> hotProducts = productMapper.selectList(queryWrapper);
            
            if (hotProducts != null && !hotProducts.isEmpty()) {
                // 为默认用户添加行为数据
                Map<Long, Double> defaultUserPreferences = new ConcurrentHashMap<>();
                for (int i = 0; i < hotProducts.size(); i++) {
                    Product product = hotProducts.get(i);
                    defaultUserPreferences.put(product.getProdId(), 5.0 - i * 0.3); // 热度递减
                }
                userItemMatrixCache.put(0L, defaultUserPreferences);
            } else {
                // 如果数据库中没有商品，使用默认商品ID
                log.warn("商品数据库中没有商品，使用默认商品ID");
                long[] hotItemIds = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
                Map<Long, Double> defaultUserPreferences = new ConcurrentHashMap<>();
                for (int i = 0; i < hotItemIds.length; i++) {
                    defaultUserPreferences.put(hotItemIds[i], 5.0 - i * 0.3);
                }
                userItemMatrixCache.put(0L, defaultUserPreferences);
            }
        } catch (Exception e) {
            log.error("从商品数据库获取热门商品失败，使用默认商品ID", e);
            // 使用默认商品ID
            long[] hotItemIds = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            Map<Long, Double> defaultUserPreferences = new ConcurrentHashMap<>();
            for (int i = 0; i < hotItemIds.length; i++) {
                defaultUserPreferences.put(hotItemIds[i], 5.0 - i * 0.3);
            }
            userItemMatrixCache.put(0L, defaultUserPreferences);
        }
    }
}