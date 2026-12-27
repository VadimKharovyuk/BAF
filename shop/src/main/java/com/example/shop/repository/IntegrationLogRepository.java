package com.example.shop.repository;

import com.example.shop.integration.baf.log.IntegrationLog;
import org.springframework.data.jpa.repository.JpaRepository;

// Доступ к таблице integration_log
public interface IntegrationLogRepository extends JpaRepository<IntegrationLog, Long> {
}
