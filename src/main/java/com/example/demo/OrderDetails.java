package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class OrderDetails {
	private String orderNumber;
	private String status;
	
//	private String transformerId ;
	
	public String getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	
//	public void settransformerId(String transformerId) {
//		this.transformerId = transformerId;
//	}
	
	public String getStatus() {
		return status;
	}
	
//	public String gettransformerId() {
//		return transformerId;
//	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}
