package com.inventory.smartinventory.util;

public final class InventoryCalculator {
	private InventoryCalculator() {
	}

	public static boolean isLowStock(int quantity, int reorderLevel) {
		return quantity <= reorderLevel;
	}

	public static int suggestedOrder(int quantity, int reorderLevel) {
		return Math.max(0, reorderLevel * 2 - quantity);
	}
}
