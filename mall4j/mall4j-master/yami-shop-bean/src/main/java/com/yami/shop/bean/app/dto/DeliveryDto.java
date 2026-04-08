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
public class DeliveryDto {

	@Schema(description = "物流公司名称" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private String companyName;
	
	@Schema(description = "物流公司官网" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private String companyHomeUrl;
	
	@Schema(description = "物流订单号" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private String dvyFlowId;
	
	@Schema(description = "查询出的物流信息" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private List<DeliveryInfoDto> data;

}
