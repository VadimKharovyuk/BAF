package com.example.shop.dto;

// Файл из базы: содержимое и его тип
public record StoredFile(byte[] content, String contentType) {
}
