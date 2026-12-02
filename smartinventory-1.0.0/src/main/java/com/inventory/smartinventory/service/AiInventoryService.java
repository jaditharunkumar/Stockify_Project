package com.inventory.smartinventory.service;

import com.inventory.smartinventory.entity.Product;
import com.inventory.smartinventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.ChatClient;
import java.util.*;

@Service
public class AiInventoryService {
	private final ProductRepository products;
	private final ChatClient chat;

	public AiInventoryService(ProductRepository p, ChatClient c) {
		products = p;
		chat = c;
	}

	public String ask(String q) {
		String context = products.findAll().stream().map(p -> p.getName() + ": quantity=" + p.getQuantity()
				+ ", reorderLevel=" + p.getReorderLevel() + ", unitPrice=" + p.getUnitPrice())
				.reduce("", (a, b) -> a + "\n" + b);
		return chat.prompt().system(
				"You are an inventory assistant. Answer only using supplied inventory data where possible; explain limitations and assumptions.")
				.user("Inventory data:\n" + context + "\nQuestion:" + q).call().content();
	}

	public List<Map<String, Object>> recommendations() {
		return products.findAll().stream().filter(p -> p.getQuantity() <= p.getReorderLevel())
				.map(p -> Map.<String, Object>of("product", p.getName(), "stock", p.getQuantity(), "reorderLevel",
						p.getReorderLevel(), "suggestedPurchase",
						Math.max(p.getReorderLevel() * 2 - p.getQuantity(), p.getReorderLevel())))
				.toList();
	}

	public List<Map<String, Object>> forecast() {
		return products.findAll().stream()
				.map(p -> Map.<String, Object>of("product", p.getName(), "stock", p.getQuantity(), "forecast",
						"Insufficient historical dated sales data for statistical forecasting", "action",
						p.getQuantity() <= p.getReorderLevel() ? "Review reorder" : "Monitor"))
				.toList();
	}
}
