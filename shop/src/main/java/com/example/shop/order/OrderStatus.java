package com.example.shop.order;

// Состояние заказа
public enum OrderStatus {
    NEW,      // оформлен, BAF ещё не подтвердил получение
    EXPORTED  // BAF забрал заказ и прислал ack
}
