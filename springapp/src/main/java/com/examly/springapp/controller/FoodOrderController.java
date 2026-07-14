package com.examly.springapp.controller;

import com.examly.springapp.model.FoodOrder;
import com.examly.springapp.service.FoodOrderService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class FoodOrderController {
	private final FoodOrderService foodOrderService;

	public FoodOrderController(FoodOrderService foodOrderService) {
		this.foodOrderService = foodOrderService;
	}

	@PostMapping
	public ResponseEntity<FoodOrder> saveOrder(@RequestBody FoodOrder order) {
		return ResponseEntity.ok(foodOrderService.saveOrder(order));
	}

	@GetMapping
	public ResponseEntity<List<FoodOrder>> getAllOrders() {
		return ResponseEntity.ok(foodOrderService.getAllOrders());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
		foodOrderService.deleteOrder(id);
		return ResponseEntity.ok().build();
	}
}
