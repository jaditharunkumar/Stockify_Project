package com.inventory.smartinventory.service;

import com.inventory.smartinventory.entity.*;
import com.inventory.smartinventory.enums.OrderStatus;
import com.inventory.smartinventory.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class PurchaseOrderService {
	private final PurchaseOrderRepository repo;
	private final ProductRepository products;
	private final SupplierRepository suppliers;

	public PurchaseOrderService(PurchaseOrderRepository r, ProductRepository p, SupplierRepository s) {
		repo = r;
		products = p;
		suppliers = s;
	}

	public List<PurchaseOrder> all() {
		return repo.findAll();
	}

	public PurchaseOrder create(Long productId, Long supplierId, int qty, double price) {
		if (qty <= 0)
			throw new IllegalArgumentException("Quantity must be positive");
		PurchaseOrder o = new PurchaseOrder();
		o.setProduct(products.findById(productId).orElseThrow());
		o.setSupplier(suppliers.findById(supplierId).orElseThrow());
		o.setQuantity(qty);
		o.setUnitPrice(price);
		return repo.save(o);
	}

	@Transactional
	public PurchaseOrder receive(Long id) {
		PurchaseOrder o = repo.findById(id).orElseThrow();
		if (o.getStatus() != OrderStatus.RECEIVED) {
			Product p = o.getProduct();
			p.setQuantity(p.getQuantity() + o.getQuantity());
			products.save(p);
			o.setStatus(OrderStatus.RECEIVED);
		}
		return repo.save(o);
	}
}
