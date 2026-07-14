package com.examly.springapp.service;

import com.examly.springapp.model.FoodOrder;
import java.util.List;
import java.util.Optional;

public interface FoodOrderService {
	FoodOrder placeOrder(FoodOrder order);

	List<FoodOrder> getCustomerOrders();

	List<FoodOrder> getRestaurantOrders();

	Optional<FoodOrder> updateStatus(Long id, String status);

	void deleteOrder(Long id);

	FoodOrder saveOrder(FoodOrder order);

	List<FoodOrder> getAllOrders();
}
