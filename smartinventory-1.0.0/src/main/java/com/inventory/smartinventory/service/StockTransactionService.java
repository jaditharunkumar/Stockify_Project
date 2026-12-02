package com.inventory.smartinventory.service;

import com.inventory.smartinventory.entity.*;
import com.inventory.smartinventory.enums.TransactionType;
import com.inventory.smartinventory.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class StockTransactionService {
	private final StockTransactionRepository tx;
	private final ProductRepository pr;

	public StockTransactionService(StockTransactionRepository t, ProductRepository p) {
		tx = t;
		pr = p;
	}

	public List<StockTransaction> all() {
		return tx.findAll();
	}

	@Transactional
	public StockTransaction record(Long productId, String type, int qty, String note) {
		if (qty <= 0)
			throw new IllegalArgumentException("Quantity must be positive");
		Product p = pr.findById(productId).orElseThrow();
		TransactionType t = TransactionType.valueOf(type.toUpperCase());
		if (t == TransactionType.IN)
			p.setQuantity(p.getQuantity() + qty);
		else {
			if (p.getQuantity() < qty)
				throw new IllegalArgumentException("Insufficient stock");
			p.setQuantity(p.getQuantity() - qty);
		}
		pr.save(p);
		StockTransaction row = new StockTransaction();
		row.setProduct(p);
		row.setType(t);
		row.setQuantity(qty);
		row.setNote(note);
		return tx.save(row);
	}
}
