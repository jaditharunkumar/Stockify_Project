package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.AiInventoryService;
import com.inventory.smartinventory.dto.AiRequest;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {
	private final AiInventoryService s;

	public AiController(AiInventoryService s) {
		this.s = s;
	}

	@PostMapping("/ask")
	public Map<String, String> ask(@RequestBody AiRequest r) {
		return Map.of("answer", s.ask(r.question()));
	}

	@GetMapping("/recommendations")
	public List<Map<String, Object>> recommendations() {
		return s.recommendations();
	}

	@GetMapping("/forecast")
	public List<Map<String, Object>> forecast() {
		return s.forecast();
	}
}
