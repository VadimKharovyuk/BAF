package com.example.fakebaf.company;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

// Доступ к таблице baf_company
public interface BafCompanyRepository extends JpaRepository<BafCompany, String> {

    Optional<BafCompany> findByEdrpou(String edrpou);

    // кому ещё не отправлено подтверждение о получении
    List<BafCompany> findByAcknowledgedFalse();

    // решения, которые магазин ещё не принял
    List<BafCompany> findByStatusNotAndDecisionSentFalse(BafCompanyStatus status);

    // для дашборда: новые сверху
    List<BafCompany> findTop100ByOrderByReceivedAtDesc();
}
