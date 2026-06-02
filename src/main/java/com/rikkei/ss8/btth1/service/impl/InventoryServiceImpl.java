package com.rikkei.ss8.btth1.service.impl;

import com.rikkei.ss8.btth1.repository.ProductRepository;
import com.rikkei.ss8.btth1.service.InventoryService;
import com.rikkei.ss8.btth1.service.model.InventorySummary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {
    private final ProductRepository productRepository;

    @Override
    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm với SKU: " + sku);
        }
    }

    @Override
    public void stockOut(String sku, int quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Xuất kho thất bại (không đủ hàng hoặc không tìm thấy SKU): " + sku);
        }
    }

    @Override
    public InventorySummary inspectInventory(String username, String role) {
        long totalQuantity = productRepository.sumQuantity();
        double totalValue = productRepository.sumInventoryValue();
        return new InventorySummary(totalQuantity, totalValue);
    }

    @Override
    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sản phẩm id=" + id);
        }
        productRepository.deleteById(id);
    }
}

