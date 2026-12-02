package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.StockTransactionService;
import com.inventory.smartinventory.entity.StockTransaction;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/transactions")
public class StockTransactionController {
	private final StockTransactionService s;

	public StockTransactionController(StockTransactionService s) {
		this.s = s;
	}

	@GetMapping
	public List<StockTransaction> all() {
		return s.all();
	}

	@PostMapping
	public StockTransaction record(@RequestBody com.inventory.smartinventory.dto.StockRequest r) {
		return s.record(r.productId(), r.type(), r.quantity(), r.note());
	}
}
