package com.examly.springapp.service;

import com.examly.springapp.entity.CartItem;
import java.util.List;
import java.util.Optional;

public interface CartService {
	CartItem addItem(CartItem cartItem);

	List<CartItem> getCart();

	Optional<CartItem> updateQuantity(Long id, Integer quantity);

	void removeItem(Long id);
}
