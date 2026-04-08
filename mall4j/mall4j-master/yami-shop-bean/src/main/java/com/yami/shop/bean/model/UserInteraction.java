package com.yami.shop.bean.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户行为数据模型
 */
@Data
@TableName("tz_user_interaction")
public class UserInteraction implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 物品ID（商品ID）
     */
    private Long itemId;

    /**
     * 行为类型：VIEW-浏览, LIKE-点赞, COLLECT-收藏, PURCHASE-购买
     */
    private String actionType;

    /**
     * 行为权重（可自定义，如：浏览=1, 点赞=2, 收藏=3, 购买=5）
     */
    private Double weight;

    /**
     * 行为时间戳
     */
    private Long timestamp;

    /**
     * 创建时间
     */
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新时间
     */
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
}