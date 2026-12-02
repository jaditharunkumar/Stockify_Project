package com.inventory.smartinventory.service;

import com.inventory.smartinventory.entity.*;
import com.inventory.smartinventory.repository.*;
import com.inventory.smartinventory.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ProductService {
	private final ProductRepository repo;
	private final SupplierRepository supplierRepo;

	public ProductService(ProductRepository r, SupplierRepository s) {
		repo = r;
		supplierRepo = s;
	}

	public List<Product> all() {
		return repo.findAll();
	}

	public Product get(Long id) {
		return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
	}

	public Product save(Product p) {
		if (p.getSupplier() != null && p.getSupplier().getId() != null)
			p.setSupplier(supplierRepo.findById(p.getSupplier().getId()).orElseThrow());
		return repo.save(p);
	}

	public void delete(Long id) {
		repo.delete(get(id));
	}

	public List<Product> low() {
		return repo.findAll().stream().filter(p -> p.getQuantity() <= p.getReorderLevel()).toList();
	}
}
