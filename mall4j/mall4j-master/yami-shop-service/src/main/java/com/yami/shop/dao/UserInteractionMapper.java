package com.yami.shop.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yami.shop.bean.model.UserInteraction;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 用户行为数据Mapper接口
 */
public interface UserInteractionMapper extends BaseMapper<UserInteraction> {

    /**
     * 根据用户ID获取用户行为数据
     * @param userId 用户ID
     * @return 用户行为列表
     */
    List<UserInteraction> selectByUserId(@Param("userId") String userId);

    /**
     * 根据用户ID和物品ID获取用户行为数据
     * @param userId 用户ID
     * @param itemId 物品ID
     * @return 用户行为数据
     */
    UserInteraction selectByUserIdAndItemId(@Param("userId") String userId, @Param("itemId") Long itemId);

    /**
     * 获取用户行为矩阵数据
     * @return 用户行为矩阵
     */
    List<Map<String, Object>> selectUserItemMatrix();

    /**
     * 批量插入用户行为数据
     * @param interactions 用户行为列表
     */
    void batchInsert(@Param("list") List<UserInteraction> interactions);
}