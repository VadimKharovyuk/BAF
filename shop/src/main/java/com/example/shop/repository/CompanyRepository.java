package com.example.shop.repository;

import com.example.shop.company.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Доступ к таблице company
public interface CompanyRepository extends JpaRepository<Company, Long> {

    // зарегистрировано ли уже предприятие с таким кодом
    boolean existsByEdrpou(String edrpou);

    Optional<Company> findByEdrpou(String edrpou);

    // не занят ли ID контрагента другим предприятием
    boolean existsByExternalIdAndIdNot(String externalId, Long id);
}
