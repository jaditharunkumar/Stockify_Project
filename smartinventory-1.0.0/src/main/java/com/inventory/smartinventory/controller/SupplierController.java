
package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.entity.Supplier;
import com.inventory.smartinventory.service.SupplierService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

	private final SupplierService s;

	public SupplierController(SupplierService s) {
		this.s = s;
	}

	// Get all suppliers
	@GetMapping
	public List<Supplier> all() {
		return s.all();
	}

	// Add supplier
	@PostMapping
	public Supplier create(@RequestBody Supplier x) {
		return s.save(x);
	}

	// Update supplier
	@PutMapping("/{id}")
	public Supplier update(@PathVariable Long id, @RequestBody Supplier x) {
		x.setId(id);
		return s.save(x);
	}

	// Delete supplier
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		s.delete(id);
	}
}
