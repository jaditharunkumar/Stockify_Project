package com.inventory.smartinventory.dto;

public record StockRequest(Long productId, String type, int quantity, String note) {
}
