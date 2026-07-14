package com.examly.springapp.service;

import com.examly.springapp.entity.Restaurant;
import java.util.List;
import java.util.Optional;

public interface RestaurantService {
	Restaurant createRestaurant(Restaurant restaurant);

	List<Restaurant> getAllRestaurants();

	Optional<Restaurant> getRestaurantById(Long id);

	Restaurant updateRestaurant(Long id, Restaurant restaurant);

	void deleteRestaurant(Long id);
}
