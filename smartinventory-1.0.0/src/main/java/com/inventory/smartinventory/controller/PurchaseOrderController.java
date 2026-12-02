package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.PurchaseOrderService;
import com.inventory.smartinventory.entity.PurchaseOrder;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
public class PurchaseOrderController {
	private final PurchaseOrderService s;

	public PurchaseOrderController(PurchaseOrderService s) {
		this.s = s;
	}

	@GetMapping
	public List<PurchaseOrder> all() {
		return s.all();
	}

	@PostMapping
	public PurchaseOrder create(@RequestBody Map<String, Object> b) {
		return s.create(Long.valueOf(b.get("productId").toString()), Long.valueOf(b.get("supplierId").toString()),
				Integer.parseInt(b.get("quantity").toString()),
				Double.parseDouble(b.getOrDefault("unitPrice", "0").toString()));
	}

	@PutMapping("/{id}/receive")
	public PurchaseOrder receive(@PathVariable Long id) {
		return s.receive(id);
	}
}
