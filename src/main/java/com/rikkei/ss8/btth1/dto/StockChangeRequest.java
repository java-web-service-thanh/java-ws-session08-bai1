package com.rikkei.ss8.btth1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record StockChangeRequest(
        @NotBlank(message = "sku không được để trống")
        String sku,
        @Positive(message = "quantity phải lớn hơn 0")
        Integer quantity
) {
}

