// API 调用封装 - 推荐服务

export const recommendApi = {
  /**
   * 获取用户推荐
   * @param {number} userId - 用户ID
   * @param {number} count - 推荐数量，默认10
   * @returns {Promise} - 返回推荐结果
   */
  getUserRecommendations: (userId, count = 10) => {
    return uni.request({
      url: `/api/recommend/user/${userId}`,
      method: 'GET',
      data: { count }
    });
  },
  
  /**
   * 获取相似商品
   * @param {number} itemId - 商品ID
   * @param {number} count - 推荐数量，默认5
   * @returns {Promise} - 返回相似商品列表
   */
  getSimilarItems: (itemId, count = 5) => {
    return uni.request({
      url: `/api/recommend/similar/${itemId}`,
      method: 'GET',
      data: { count }
    });
  },
  
  /**
   * 记录用户行为
   * @param {object} data - 行为数据
   * @returns {Promise} - 返回操作结果
   */
  recordInteraction: (data) => {
    return uni.request({
      url: '/api/recommend/interaction',
      method: 'POST',
      data
    });
  },
  
  /**
   * 批量导入用户行为
   * @param {array} interactions - 行为数据列表
   * @returns {Promise} - 返回操作结果
   */
  batchImport: (interactions) => {
    return uni.request({
      url: '/api/recommend/interactions/batch',
      method: 'POST',
      data: interactions
    });
  }
};
