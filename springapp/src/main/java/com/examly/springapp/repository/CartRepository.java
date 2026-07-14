package com.examly.springapp.repository;

import com.examly.springapp.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<CartItem, Long> {
	List<CartItem> findByCustomerId(Long customerId);
}
