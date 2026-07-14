package com.examly.springapp.serviceimpl;

import com.examly.springapp.entity.MenuItem;
import com.examly.springapp.repository.MenuItemRepository;
import com.examly.springapp.service.MenuService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class MenuServiceImpl implements MenuService {
	private final MenuItemRepository menuItemRepository;

	public MenuServiceImpl(MenuItemRepository menuItemRepository) {
		this.menuItemRepository = menuItemRepository;
	}

	@Override
	public MenuItem addMenu(MenuItem menuItem) {
		return menuItemRepository.save(menuItem);
	}

	@Override
	public List<MenuItem> getAllMenus() {
		return menuItemRepository.findAll();
	}

	@Override
	public Optional<MenuItem> getMenuById(Long id) {
		return menuItemRepository.findById(id);
	}

	@Override
	public MenuItem updateMenu(Long id, MenuItem menuItem) {
		return menuItemRepository.findById(id)
				.map(existing -> {
					existing.setName(menuItem.getName());
					existing.setDescription(menuItem.getDescription());
					existing.setPrice(menuItem.getPrice());
					existing.setRestaurant(menuItem.getRestaurant());
					existing.setStock(menuItem.getStock());
					return menuItemRepository.save(existing);
				})
				.orElse(null);
	}

	@Override
	public void deleteMenu(Long id) {
		menuItemRepository.deleteById(id);
	}

	@Override
	public MenuItem updateStock(Long id, Integer stock) {
		return menuItemRepository.findById(id)
				.map(existing -> {
					existing.setStock(stock);
					return menuItemRepository.save(existing);
				})
				.orElse(null);
	}
}
