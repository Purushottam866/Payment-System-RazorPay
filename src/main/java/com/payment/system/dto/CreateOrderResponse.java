package com.payment.system.dto;

import lombok.Data;

@Data
public class CreateOrderResponse {
	
		private String orderId;
	    private int amount;
	    private String currency;
	    private String status;

}
