package com.examly.springapp.controller;

import com.examly.springapp.entity.MenuItem;
import com.examly.springapp.service.MenuService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MenuController {
	private final MenuService menuService;

	public MenuController(MenuService menuService) {
		this.menuService = menuService;
	}

	@GetMapping("/menu")
	public ResponseEntity<List<MenuItem>> getAllMenus() {
		return ResponseEntity.ok(menuService.getAllMenus());
	}

	@GetMapping("/menu/{id}")
	public ResponseEntity<MenuItem> getMenuById(@PathVariable Long id) {
		return menuService.getMenuById(id)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping("/restaurant/menu")
	public ResponseEntity<MenuItem> addMenu(@RequestBody MenuItem menuItem) {
		return ResponseEntity.ok(menuService.addMenu(menuItem));
	}

	@PutMapping("/restaurant/menu/{id}")
	public ResponseEntity<MenuItem> updateMenu(@PathVariable Long id, @RequestBody MenuItem menuItem) {
		MenuItem updated = menuService.updateMenu(id, menuItem);
		return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
	}

	@PutMapping("/restaurant/menu/{id}/stock")
	public ResponseEntity<MenuItem> updateStock(@PathVariable Long id, @RequestParam Integer stock) {
		MenuItem updated = menuService.updateStock(id, stock);
		return updated == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
	}

	@DeleteMapping("/restaurant/menu/{id}")
	public ResponseEntity<Void> deleteMenu(@PathVariable Long id) {
		menuService.deleteMenu(id);
		return ResponseEntity.noContent().build();
	}
}
