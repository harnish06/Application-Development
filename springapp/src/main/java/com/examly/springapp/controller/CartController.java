package com.examly.springapp.controller;

import com.examly.springapp.entity.CartItem;
import com.examly.springapp.service.CartService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
public class CartController {
	private final CartService cartService;

	public CartController(CartService cartService) {
		this.cartService = cartService;
	}

	@GetMapping
	public ResponseEntity<List<CartItem>> getCart() {
		return ResponseEntity.ok(cartService.getCart());
	}

	@PostMapping
	public ResponseEntity<CartItem> addItem(@RequestBody CartItem cartItem) {
		return ResponseEntity.ok(cartService.addItem(cartItem));
	}

	@PutMapping("/{id}")
	public ResponseEntity<CartItem> updateQuantity(@PathVariable Long id, @RequestBody CartItem cartItem) {
		return cartService.updateQuantity(id, cartItem.getQuantity())
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> removeItem(@PathVariable Long id) {
		cartService.removeItem(id);
		return ResponseEntity.noContent().build();
	}
}
