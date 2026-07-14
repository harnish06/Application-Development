package com.examly.springapp.serviceimpl;

import com.examly.springapp.enums.OrderStatus;
import com.examly.springapp.repository.FoodOrderRepository;
import com.examly.springapp.service.FoodOrderService;
import com.examly.springapp.model.FoodOrder;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class FoodOrderServiceImpl implements FoodOrderService {
	private final FoodOrderRepository foodOrderRepository;

	public FoodOrderServiceImpl(FoodOrderRepository foodOrderRepository) {
		this.foodOrderRepository = foodOrderRepository;
	}

	@Override
	public FoodOrder placeOrder(FoodOrder order) {
		if (order.getStatus() == null) {
			order.setStatus(OrderStatus.PENDING);
		}
		if (order.getOrderStatus() == null) {
			order.setOrderStatus(order.getStatus().name());
		}
		return foodOrderRepository.save(order);
	}

	@Override
	public List<FoodOrder> getCustomerOrders() {
		return foodOrderRepository.findAll();
	}

	@Override
	public List<FoodOrder> getRestaurantOrders() {
		return foodOrderRepository.findAll();
	}

	@Override
	public Optional<FoodOrder> updateStatus(Long id, String status) {
		return foodOrderRepository.findById(id)
				.map(existing -> {
					existing.setStatus(OrderStatus.valueOf(status));
					existing.setOrderStatus(status);
					return foodOrderRepository.save(existing);
				});
	}

	@Override
	public void deleteOrder(Long id) {
		foodOrderRepository.deleteById(id);
	}

	@Override
	public FoodOrder saveOrder(FoodOrder order) {
		return placeOrder(order);
	}

	@Override
	public List<FoodOrder> getAllOrders() {
		return foodOrderRepository.findAll();
	}
}
