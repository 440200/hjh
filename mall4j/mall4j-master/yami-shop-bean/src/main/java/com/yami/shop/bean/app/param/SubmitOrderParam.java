/*
 * 
 *
 * 
 *
 * 
 *
 * 
 */

package com.yami.shop.bean.app.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**

 */
@Data
@Schema(description = "提交订单参数")
public class SubmitOrderParam {
	@Schema(description = "每个店铺提交的订单信息" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private List<OrderShopParam> orderShopParam;
}
