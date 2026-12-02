
package com.inventory.smartinventory.service;

import com.inventory.smartinventory.entity.Supplier;
import com.inventory.smartinventory.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

	private final SupplierRepository r;

	public SupplierService(SupplierRepository r) {
		this.r = r;
	}

	// Get all suppliers
	public List<Supplier> all() {
		return r.findAll();
	}

	// Add or update supplier
	public Supplier save(Supplier s) {
		return r.save(s);
	}

	// Get supplier by ID
	public Supplier get(Long id) {
		return r.findById(id).orElseThrow(() -> new RuntimeException("Supplier not found with ID: " + id));
	}

	// Delete supplier
	public void delete(Long id) {
		if (!r.existsById(id)) {
			throw new RuntimeException("Supplier not found with ID: " + id);
		}
		r.deleteById(id);
	}
}
