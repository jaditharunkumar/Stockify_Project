package com.inventory.smartinventory.dto;

public record ProductRequest(String name, String sku, String category, int quantity, int reorderLevel, double unitPrice,
		Long supplierId) {
}
