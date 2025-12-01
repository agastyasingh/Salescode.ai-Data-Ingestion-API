package com.example.demo;

import org.springframework.stereotype.Component;
import io.swagger.v3.oas.annotations.media.Schema;


@Component
public class GetOrderByNumberParam {
	
    @Schema(description = "filter (e.g., id:0002698-company-user-shobhit)", example = "id:0002698-company-user-shobhit", required = true)
	private String filter;
    
    @Schema(description = "type (e.g., primary)", example = "primary", required = true)
	private String type;
    
    @Schema(description = "transformerOut (e.g., orderDetailSplitGet)", example = "orderDetailSplitGet", required = true)
	private String transformerOut;
	
	public String getFilter() {
		return filter;
	}
	public void setFilter(String filter) {
		this.filter = filter;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getTransformerOut() {
		return transformerOut;
	}
	public void setTransformerOut(String transformerOut) {
		this.transformerOut = transformerOut;
	}
	
}
