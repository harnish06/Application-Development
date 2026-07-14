package com.examly.springapp.controller;

import com.examly.springapp.model.FoodOrder;
import com.examly.springapp.service.FoodOrderService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OrderController {
	private final FoodOrderService foodOrderService;

	public OrderController(FoodOrderService foodOrderService) {
		this.foodOrderService = foodOrderService;
	}

	@PostMapping("/orders")
	public ResponseEntity<FoodOrder> placeOrder(@RequestBody FoodOrder order) {
		return ResponseEntity.ok(foodOrderService.placeOrder(order));
	}

	@GetMapping("/orders/my")
	public ResponseEntity<List<FoodOrder>> getCustomerOrders() {
		return ResponseEntity.ok(foodOrderService.getCustomerOrders());
	}

	@GetMapping("/restaurant/orders")
	public ResponseEntity<List<FoodOrder>> getRestaurantOrders() {
		return ResponseEntity.ok(foodOrderService.getRestaurantOrders());
	}

	@PutMapping("/orders/{id}/status")
	public ResponseEntity<FoodOrder> updateStatus(@PathVariable Long id, @RequestBody FoodOrder order) {
		String status = order.getStatus() == null ? null : order.getStatus().name();
		return foodOrderService.updateStatus(id, status)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
}
