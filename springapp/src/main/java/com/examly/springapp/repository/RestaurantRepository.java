package com.examly.springapp.repository;

import com.examly.springapp.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
	List<Restaurant> findByUserId(Long userId);
}
