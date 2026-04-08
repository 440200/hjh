package org.example.controller;

import org.example.dto.UserInteractionDTO;
import org.example.dto.RecommendResultDTO;
import org.example.service.RecommendService;
import com.yami.shop.common.response.ServerResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 推荐接口控制器
 */
@RestController
@RequestMapping("/api/recommend")
@RequiredArgsConstructor
public class RecommendController {

    private final RecommendService recommendService;

    /**
     * 获取用户推荐
     * GET /api/recommend/user/{userId}?count=10
     */
    @GetMapping("/user/{userId}")
    public ServerResponseEntity<RecommendResultDTO> getUserRecommendations(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "10") int count) {
        RecommendResultDTO result = recommendService.recommendForUser(userId, count);
        return ServerResponseEntity.success(result);
    }

    /**
     * 记录用户行为
     * POST /api/recommend/interaction
     */
    @PostMapping("/interaction")
    public ServerResponseEntity<Void> recordInteraction(@RequestBody UserInteractionDTO interaction) {
        recommendService.recordInteraction(interaction);
        return ServerResponseEntity.success();
    }

    /**
     * 批量导入用户行为
     * POST /api/recommend/interactions/batch
     */
    @PostMapping("/interactions/batch")
    public ServerResponseEntity<Void> batchImport(@RequestBody List<UserInteractionDTO> interactions) {
        recommendService.importUserInteractions(interactions);
        return ServerResponseEntity.success();
    }

    /**
     * 获取相似物品
     * GET /api/recommend/similar/{itemId}?count=5
     */
    @GetMapping("/similar/{itemId}")
    public ServerResponseEntity<List<RecommendResultDTO.RecommendedItem>> getSimilarItems(
            @PathVariable Long itemId,
            @RequestParam(defaultValue = "5") int count) {
        List<RecommendResultDTO.RecommendedItem> result = recommendService.getSimilarItems(itemId, count);
        return ServerResponseEntity.success(result);
    }
}
