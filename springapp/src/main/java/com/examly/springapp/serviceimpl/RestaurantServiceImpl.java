package com.examly.springapp.serviceimpl;

import com.examly.springapp.entity.Restaurant;
import com.examly.springapp.repository.RestaurantRepository;
import com.examly.springapp.service.RestaurantService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class RestaurantServiceImpl implements RestaurantService {
	private final RestaurantRepository restaurantRepository;

	public RestaurantServiceImpl(RestaurantRepository restaurantRepository) {
		this.restaurantRepository = restaurantRepository;
	}

	@Override
	public Restaurant createRestaurant(Restaurant restaurant) {
		return restaurantRepository.save(restaurant);
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		return restaurantRepository.findAll();
	}

	@Override
	public Optional<Restaurant> getRestaurantById(Long id) {
		return restaurantRepository.findById(id);
	}

	@Override
	public Restaurant updateRestaurant(Long id, Restaurant restaurant) {
		return restaurantRepository.findById(id)
				.map(existing -> {
					existing.setName(restaurant.getName());
					existing.setAddress(restaurant.getAddress());
					existing.setUser(restaurant.getUser());
					return restaurantRepository.save(existing);
				})
				.orElse(null);
	}

	@Override
	public void deleteRestaurant(Long id) {
		restaurantRepository.deleteById(id);
	}
}
