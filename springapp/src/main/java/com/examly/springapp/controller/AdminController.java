package com.examly.springapp.controller;

import com.examly.springapp.entity.Restaurant;
import com.examly.springapp.entity.User;
import com.examly.springapp.service.RestaurantService;
import com.examly.springapp.service.UserService;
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
@RequestMapping("/api/admin")
public class AdminController {
	private final UserService userService;
	private final RestaurantService restaurantService;

	public AdminController(UserService userService, RestaurantService restaurantService) {
		this.userService = userService;
		this.restaurantService = restaurantService;
	}

	@GetMapping("/users")
	public ResponseEntity<List<User>> getAllUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	@DeleteMapping("/users/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}

	@PostMapping("/restaurants")
	public ResponseEntity<Restaurant> createRestaurant(@RequestBody Restaurant restaurant) {
		return ResponseEntity.ok(restaurantService.createRestaurant(restaurant));
	}

	@PutMapping("/restaurants/{id}")
	public ResponseEntity<Restaurant> updateRestaurant(@PathVariable Long id, @RequestBody Restaurant restaurant) {
		Restaurant updated = restaurantService.updateRestaurant(id, restaurant);
		return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
	}

	@DeleteMapping("/restaurants/{id}")
	public ResponseEntity<Void> deleteRestaurant(@PathVariable Long id) {
		restaurantService.deleteRestaurant(id);
		return ResponseEntity.noContent().build();
	}
}
