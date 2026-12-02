package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.DashboardService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
	private final DashboardService s;

	public DashboardController(DashboardService s) {
		this.s = s;
	}

	@GetMapping
	public Map<String, Object> stats() {
		return s.stats();
	}
}
