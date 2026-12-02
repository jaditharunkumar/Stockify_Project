
package com.inventory.smartinventory.service;

import com.inventory.smartinventory.entity.Product;
import com.inventory.smartinventory.entity.StockTransaction;
import com.inventory.smartinventory.enums.TransactionType;
import com.inventory.smartinventory.repository.ProductRepository;
import com.inventory.smartinventory.repository.StockTransactionRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class DemandForecastService {

	private final ProductRepository productRepository;
	private final StockTransactionRepository transactionRepository;

	public DemandForecastService(ProductRepository productRepository,
			StockTransactionRepository transactionRepository) {
		this.productRepository = productRepository;
		this.transactionRepository = transactionRepository;
	}

	public List<Map<String, Object>> forecastDemand(int forecastDays) {

		if (forecastDays <= 0) {
			throw new IllegalArgumentException("Forecast days must be positive");
		}

		List<Product> products = productRepository.findAll();

		List<StockTransaction> transactions = transactionRepository.findByType(TransactionType.OUT);

		List<Map<String, Object>> results = new ArrayList<>();

		LocalDateTime cutoffDate = LocalDateTime.now().minusDays(30);

		for (Product product : products) {

			int totalOut = 0;
			int recentOut = 0;

			for (StockTransaction transaction : transactions) {

				if (transaction.getProduct() != null && transaction.getProduct().getId().equals(product.getId())) {

					totalOut += transaction.getQuantity();

					if (transaction.getTransactionDate() != null
							&& transaction.getTransactionDate().isAfter(cutoffDate)) {

						recentOut += transaction.getQuantity();
					}
				}
			}

			double averageDailyDemand = recentOut / 30.0;

			double predictedDemand = averageDailyDemand * forecastDays;

			double daysUntilStockout = averageDailyDemand > 0 ? product.getQuantity() / averageDailyDemand : -1;

			int recommendedStock = (int) Math.ceil(predictedDemand);

			String risk;

			if (averageDailyDemand == 0) {
				risk = "NO_DEMAND_DATA";
			} else if (daysUntilStockout <= 7) {
				risk = "CRITICAL";
			} else if (daysUntilStockout <= 15) {
				risk = "HIGH";
			} else if (daysUntilStockout <= 30) {
				risk = "MEDIUM";
			} else {
				risk = "LOW";
			}

			Map<String, Object> row = new LinkedHashMap<>();

			row.put("productId", product.getId());
			row.put("productName", product.getName());
			row.put("currentStock", product.getQuantity());
			row.put("totalOutTransactions", totalOut);
			row.put("recentDemand30Days", recentOut);
			row.put("averageDailyDemand", Math.round(averageDailyDemand * 100.0) / 100.0);
			row.put("forecastDays", forecastDays);
			row.put("predictedDemand", Math.ceil(predictedDemand));
			row.put("daysUntilStockout", daysUntilStockout < 0 ? null : Math.round(daysUntilStockout * 100.0) / 100.0);
			row.put("recommendedStock", recommendedStock);
			row.put("riskLevel", risk);

			results.add(row);
		}

		return results;
	}
}
