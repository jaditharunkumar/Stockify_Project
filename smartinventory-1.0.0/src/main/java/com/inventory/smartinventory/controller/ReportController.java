package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
	private final ReportService s;

	public ReportController(ReportService s) {
		this.s = s;
	}

	@GetMapping("/inventory")
	public Object inventory() {
		return s.inventory();
	}

	@GetMapping("/transactions")
	public Object transactions() {
		return s.transactions();
	}
}
