package com.example.fakebaf.company;

// Решение по контрагенту в BAF. Значения совпадают с теми, что понимает магазин
public enum BafCompanyStatus {
    PENDING,   // ждёт бухгалтера
    APPROVED,
    REJECTED,
    BLOCKED
}
