package com.example.shop.company;

// Результат проверки предприятия
public enum CompanyStatus {
    PENDING,   // заявка подана, BAF ещё не проверил
    APPROVED,  // одобрено: видны цены и можно заказывать
    REJECTED,  // отклонено
    BLOCKED    // было одобрено, но доступ закрыт
}
