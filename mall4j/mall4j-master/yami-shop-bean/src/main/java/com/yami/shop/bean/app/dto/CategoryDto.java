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

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.yami.shop.common.serializer.json.ImgJsonSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**

 */
@Data
public class CategoryDto {

	@Schema(description = "分类id" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private Long categoryId;

	@Schema(description = "分类父id" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private Long parentId;

	@Schema(description = "分类名称" ,requiredMode = Schema.RequiredMode.REQUIRED)
	private String categoryName;

	@Schema(description = "分类图片" ,requiredMode = Schema.RequiredMode.REQUIRED)
	@JsonSerialize(using = ImgJsonSerializer.class)
	private String pic;

}
