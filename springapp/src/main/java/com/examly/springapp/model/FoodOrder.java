package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class FoodOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String restaurantName;
    private String cuisineType;
    private String menuItemName;
    private String menuItemDesceiption;
    private Double menuItemPrice;
    private Integer quantity;
    private String orderStatus; 
}
