package com.examly.springapp.repository;

import com.examly.springapp.model.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {
	List<FoodOrder> findByCustomerId(Long customerId);

	List<FoodOrder> findByRestaurantId(Long restaurantId);
}
