package com.examly.springapp.model;

import com.examly.springapp.enums.OrderStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "orders")
public class FoodOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "restaurant_id")
    private Long restaurantId;

    @Column(name = "total_price")
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Column(name = "restaurant_name")
    private String restaurantName;

    @Column(name = "cuisine_type")
    private String cuisineType;

    @Column(name = "menu_item_name")
    private String menuItemName;

    @Column(name = "menu_item_description", columnDefinition = "TEXT")
    private String menuItemDescription;

    @Column(name = "menu_item_price")
    private Double menuItemPrice;

    private Integer quantity;

    @Column(name = "order_status")
    private String orderStatus;

    public OrderStatus getStatus() {
        if (status != null) {
            return status;
        }
        if (orderStatus == null) {
            return null;
        }
        try {
            return OrderStatus.valueOf(orderStatus);
        } catch (IllegalArgumentException exception) {
            return null;
        }
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        this.orderStatus = status == null ? null : status.name();
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
        try {
            this.status = orderStatus == null ? null : OrderStatus.valueOf(orderStatus);
        } catch (IllegalArgumentException exception) {
            this.status = null;
        }
    }
}