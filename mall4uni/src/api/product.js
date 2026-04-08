// API 调用封装 - 商品服务

export const productApi = {
  /**
   * 获取商品详情
   * @param {number} prodId - 商品ID
   * @returns {Promise} - 返回商品详情
   */
  getProdInfo: (prodId) => {
    return uni.request({
      url: `/prod/prodInfo`,
      method: 'GET',
      data: { prodId }
    });
  },
  
  /**
   * 批量获取商品详情
   * @param {array} prodIds - 商品ID列表
   * @returns {Promise} - 返回商品详情列表
   */
  getProdInfoBatch: async (prodIds) => {
    const promises = prodIds.map(prodId => productApi.getProdInfo(prodId));
    try {
      const results = await Promise.all(promises);
      return results.map(res => res.data);
    } catch (error) {
      console.error('批量获取商品详情失败', error);
      return [];
    }
  }
};
