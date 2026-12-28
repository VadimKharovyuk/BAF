package com.example.shop.repository;

import com.example.shop.company.Contract;
import com.example.shop.dto.ContractView;
import com.example.shop.dto.StoredFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

// Доступ к таблице contract.
// Клиентские запросы ищут по id пользователя из сессии, чужой договор по ним не получить
public interface ContractRepository extends JpaRepository<Contract, Long> {

    Optional<Contract> findByCompanyId(Long companyId);

    @Query("""
            select new com.example.shop.dto.ContractView(
                c.number, c.validFrom, c.validUntil, c.paymentType, c.deferralDays, c.creditLimit,
                c.managerName, c.managerEmail, c.managerPhone, c.managerPhotoType)
            from Contract c, AppUser u
            where u.company = c.company and u.id = :userId
            """)
    Optional<ContractView> findView(@Param("userId") Long userId);

    @Query("""
            select new com.example.shop.dto.StoredFile(c.file, 'application/pdf')
            from Contract c, AppUser u
            where u.company = c.company and u.id = :userId
            """)
    Optional<StoredFile> findFile(@Param("userId") Long userId);

    @Query("""
            select new com.example.shop.dto.StoredFile(c.managerPhoto, c.managerPhotoType)
            from Contract c, AppUser u
            where u.company = c.company and u.id = :userId and c.managerPhotoType is not null
            """)
    Optional<StoredFile> findManagerPhoto(@Param("userId") Long userId);
}
