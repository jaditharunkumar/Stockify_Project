package com.inventory.smartinventory.service;

import com.inventory.smartinventory.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DashboardService {
	private final ProductRepository p;
	private final SupplierRepository s;
	private final PurchaseOrderRepository o;
	private final StockTransactionRepository t;

	public DashboardService(ProductRepository p, SupplierRepository s, PurchaseOrderRepository o,
			StockTransactionRepository t) {
		this.p = p;
		this.s = s;
		this.o = o;
		this.t = t;
	}

	public Map<String, Object> stats() {
		var ps = p.findAll();
		return Map.of("productCount", ps.size(), "supplierCount", s.count(), "orderCount", o.count(),
				"transactionCount", t.count(), "lowStockCount",
				ps.stream().filter(x -> x.getQuantity() <= x.getReorderLevel()).count(), "inventoryValue",
				ps.stream().mapToDouble(x -> x.getQuantity() * x.getUnitPrice()).sum(), "lowStockProducts",
				ps.stream().filter(x -> x.getQuantity() <= x.getReorderLevel()).toList());
	}
}
