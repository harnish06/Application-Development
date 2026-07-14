package com.examly.springapp.service;

import com.examly.springapp.entity.MenuItem;
import java.util.List;
import java.util.Optional;

public interface MenuService {
	MenuItem addMenu(MenuItem menuItem);

	List<MenuItem> getAllMenus();

	Optional<MenuItem> getMenuById(Long id);

	MenuItem updateMenu(Long id, MenuItem menuItem);

	void deleteMenu(Long id);

	MenuItem updateStock(Long id, Integer stock);
}
