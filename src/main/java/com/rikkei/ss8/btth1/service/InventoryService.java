package com.rikkei.ss8.btth1.service;

import com.rikkei.ss8.btth1.service.model.InventorySummary;

public interface InventoryService {
    void stockIn(String sku, int quantity, String username, String role);

    void stockOut(String sku, int quantity, String username, String role);

    InventorySummary inspectInventory(String username, String role);

    void deleteProduct(Long id, String username, String role);
}

