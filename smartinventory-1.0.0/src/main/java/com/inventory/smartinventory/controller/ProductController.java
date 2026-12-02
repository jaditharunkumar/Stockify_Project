package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.entity.Product;
import com.inventory.smartinventory.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	private final ProductService s;

	public ProductController(ProductService s) {
		this.s = s;
	}

	@GetMapping
	public List<Product> all() {
		return s.all();
	}

	@GetMapping("/{id}")
	public Product get(@PathVariable Long id) {
		return s.get(id);
	}

	@GetMapping("/low-stock")
	public List<Product> low() {
		return s.low();
	}

	@PostMapping
	public Product create(@RequestBody Product p) {
		return s.save(p);
	}

	@PutMapping("/{id}")
	public Product update(@PathVariable Long id, @RequestBody Product p) {
		p.setId(id);
		return s.save(p);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		s.delete(id);
	}
}
