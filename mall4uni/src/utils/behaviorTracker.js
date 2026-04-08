// 行为采集工具 - 记录用户行为
import { recommendApi } from '../api/recommend';

export const behaviorTracker = {
  /**
   * 记录浏览行为
   * @param {number} userId - 用户ID
   * @param {number} goodsId - 商品ID
   * @returns {Promise} - 返回操作结果
   */
  async trackView(userId, goodsId) {
    return this.recordInteraction(userId, goodsId, 'VIEW', 1.0);
  },
  
  /**
   * 记录点赞行为
   * @param {number} userId - 用户ID
   * @param {number} goodsId - 商品ID
   * @returns {Promise} - 返回操作结果
   */
  async trackLike(userId, goodsId) {
    return this.recordInteraction(userId, goodsId, 'LIKE', 2.0);
  },
  
  /**
   * 记录收藏行为
   * @param {number} userId - 用户ID
   * @param {number} goodsId - 商品ID
   * @returns {Promise} - 返回操作结果
   */
  async trackCollect(userId, goodsId) {
    return this.recordInteraction(userId, goodsId, 'COLLECT', 3.0);
  },
  
  /**
   * 记录购买行为
   * @param {number} userId - 用户ID
   * @param {number} goodsId - 商品ID
   * @returns {Promise} - 返回操作结果
   */
  async trackPurchase(userId, goodsId) {
    return this.recordInteraction(userId, goodsId, 'PURCHASE', 5.0);
  },
  
  /**
   * 通用记录方法
   * @param {number} userId - 用户ID
   * @param {number} goodsId - 商品ID
   * @param {string} actionType - 行为类型
   * @param {number} weight - 行为权重
   * @returns {Promise} - 返回操作结果
   */
  async recordInteraction(userId, goodsId, actionType, weight) {
    // 如果没有用户ID，不记录行为
    if (!userId) return Promise.resolve();
    
    try {
      const result = await recommendApi.recordInteraction({
        userId,
        itemId: goodsId,
        actionType,
        weight,
        timestamp: Date.now()
      });
      
      if (result.data && result.data.success) {
        console.log('行为记录成功:', { userId, goodsId, actionType });
      } else {
        console.warn('行为记录失败:', result.data?.msg || '未知错误');
      }
      
      return result;
    } catch (error) {
      console.error('记录行为失败:', error);
      return Promise.resolve(); // 失败不影响用户操作
    }
  }
};
