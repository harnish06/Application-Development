package com.examly.springapp.dto;

import com.examly.springapp.enums.OrderStatus;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
	private Long id;
	private BigDecimal totalPrice;
	private OrderStatus status;
}
