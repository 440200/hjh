package org.example.service;

import org.example.dto.UserInteractionDTO;
import org.example.dto.RecommendResultDTO;
import java.util.List;

/**
 * 推荐服务接口
 */
public interface RecommendService {

    /**
     * 为用户生成推荐
     * @param userId 用户ID
     * @param count 推荐数量
     * @return 推荐结果
     */
    RecommendResultDTO recommendForUser(Long userId, int count);

    /**
     * 批量导入用户行为数据
     * @param interactions 用户行为列表
     */
    void importUserInteractions(List<UserInteractionDTO> interactions);

    /**
     * 记录单条用户行为
     * @param interaction 用户行为
     */
    void recordInteraction(UserInteractionDTO interaction);

    /**
     * 获取相似物品
     * @param itemId 物品ID
     * @param count 数量
     * @return 相似物品列表
     */
    List<RecommendResultDTO.RecommendedItem> getSimilarItems(Long itemId, int count);
}