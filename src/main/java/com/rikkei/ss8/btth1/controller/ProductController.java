package com.rikkei.ss8.btth1.controller;

import com.rikkei.ss8.btth1.dto.InspectInventoryResponse;
import com.rikkei.ss8.btth1.dto.StockChangeRequest;
import com.rikkei.ss8.btth1.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final InventoryService inventoryService;

    @PostMapping("/stock-in")
    public ResponseEntity<Void> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockChangeRequest request
    ) {
        inventoryService.stockIn(request.sku(), request.quantity(), username, role);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/stock-out")
    public ResponseEntity<Void> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockChangeRequest request
    ) {
        inventoryService.stockOut(request.sku(), request.quantity(), username, role);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/inspect")
    public ResponseEntity<InspectInventoryResponse> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        var summary = inventoryService.inspectInventory(username, role);
        return ResponseEntity.ok(new InspectInventoryResponse(summary.totalQuantity(), summary.totalValue()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id
    ) {
        inventoryService.deleteProduct(id, username, role);
        return ResponseEntity.noContent().build();
    }
}

