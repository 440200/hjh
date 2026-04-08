<template>
  <view class="recommend-item" @click="handleClick">
    <image 
      :src="item.image || defaultImage" 
      mode="aspectFill" 
      class="item-image"
    ></image>
    <view class="item-info">
      <text class="item-name">{{ item.name }}</text>
      <text class="item-price">¥{{ item.price }}</text>
      <text class="item-reason" v-if="item.reason">{{ item.reason }}</text>
    </view>
  </view>
</template>

<script>
export default {
  name: 'recommend-item',
  props: {
    item: {
      type: Object,
      required: true
    }
  },
  data() {
    return {
      defaultImage: '../../static/images/icon/def.png'
    };
  },
  methods: {
    handleClick() {
      // 跳转到商品详情页
      uni.navigateTo({
        url: `/pages/prod/prod?id=${this.item.itemId}`
      });
    }
  }
};
</script>

<style scoped>
.recommend-item {
  display: flex;
  padding: 10px;
  background: #fff;
  margin-bottom: 10px;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.item-image {
  width: 100px;
  height: 100px;
  border-radius: 4px;
  margin-right: 10px;
}

.item-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: space-between;
}

.item-name {
  font-size: 14px;
  color: #333;
  line-height: 18px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.item-price {
  font-size: 16px;
  font-weight: bold;
  color: #ff4d4f;
  margin-top: 5px;
}

.item-reason {
  font-size: 12px;
  color: #999;
  margin-top: 5px;
}
</style>
