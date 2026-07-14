package com.examly.springapp.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class OrderRequest {
	private Long restaurantId;
	private BigDecimal totalPrice;
}
