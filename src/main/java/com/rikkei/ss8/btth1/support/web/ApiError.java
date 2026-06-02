package com.rikkei.ss8.btth1.support.web;

import java.time.LocalDateTime;

public record ApiError(int status, String error, String message, LocalDateTime timestamp) {
}

