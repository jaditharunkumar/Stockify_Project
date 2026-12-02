package com.inventory.smartinventory.service;

import com.inventory.smartinventory.repository.*;
import org.springframework.stereotype.Service;

@Service
public class ReportService {
	private final ProductRepository p;
	private final StockTransactionRepository t;

	public ReportService(ProductRepository p, StockTransactionRepository t) {
		this.p = p;
		this.t = t;
	}

	public Object inventory() {
		return p.findAll();
	}

	public Object transactions() {
		return t.findAll();
	}
}
