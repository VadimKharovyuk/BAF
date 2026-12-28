package com.example.shop.repository;

import com.example.shop.company.Company;
import org.springframework.data.jpa.repository.JpaRepository;

// Доступ к таблице company
public interface CompanyRepository extends JpaRepository<Company, Long> {

    // зарегистрировано ли уже предприятие с таким кодом
    boolean existsByEdrpou(String edrpou);
}
