package com.examly.springapp.serviceimpl;

import com.examly.springapp.entity.CartItem;
import com.examly.springapp.repository.CartRepository;
import com.examly.springapp.service.CartService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {
	private final CartRepository cartRepository;

	public CartServiceImpl(CartRepository cartRepository) {
		this.cartRepository = cartRepository;
	}

	@Override
	public CartItem addItem(CartItem cartItem) {
		return cartRepository.save(cartItem);
	}

	@Override
	public List<CartItem> getCart() {
		return cartRepository.findAll();
	}

	@Override
	public Optional<CartItem> updateQuantity(Long id, Integer quantity) {
		return cartRepository.findById(id)
				.map(existing -> {
					existing.setQuantity(quantity);
					return cartRepository.save(existing);
				});
	}

	@Override
	public void removeItem(Long id) {
		cartRepository.deleteById(id);
	}
}
