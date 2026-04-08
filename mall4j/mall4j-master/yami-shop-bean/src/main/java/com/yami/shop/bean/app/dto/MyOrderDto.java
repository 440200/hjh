/*
 *
 *
 *
 *
 *
 *
 *
 */

package com.yami.shop.bean.app.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**

 */
@Data
@Schema(description = "我的订单")
public class MyOrderDto {
	
	@Schema(description = "订单项" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private List<MyOrderItemDto> orderItemDtos;
	
	@Schema(description = "订单号" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private String orderNumber;
	
	@Schema(description = "总价" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private Double actualTotal;
	
	@Schema(description = "订单状态" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private Integer status;
	
}
