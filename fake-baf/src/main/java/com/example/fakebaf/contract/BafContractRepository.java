package com.example.fakebaf.contract;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

// Доступ к таблице baf_contract
public interface BafContractRepository extends JpaRepository<BafContract, String> {

    // следующий номер договора
    @Query(value = "select nextval('baf_contract_seq')", nativeQuery = true)
    long nextNumber();
}
