
package com.inventory.smartinventory.controller;

import com.inventory.smartinventory.service.DemandForecastService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/forecast")
@CrossOrigin(origins = "http://localhost:5173")
public class DemandForecastController {

	private final DemandForecastService demandForecastService;

	public DemandForecastController(DemandForecastService demandForecastService) {
		this.demandForecastService = demandForecastService;
	}

	@GetMapping("/demand")
	public List<Map<String, Object>> getDemandForecast(@RequestParam(defaultValue = "30") int days) {

		return demandForecastService.forecastDemand(days);
	}
}
