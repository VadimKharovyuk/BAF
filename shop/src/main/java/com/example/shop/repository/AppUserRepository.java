package com.example.shop.repository;

import com.example.shop.company.CompanyStatus;
import com.example.shop.dto.AccountView;
import com.example.shop.user.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

// Доступ к таблице app_user
public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    // занят ли email
    boolean existsByEmail(String email);

    // в таком ли статусе предприятие пользователя
    boolean existsByIdAndCompanyStatus(Long id, CompanyStatus status);

    // пользователь для входа
    Optional<AppUser> findByEmail(String email);

    // кабинет: пользователь и его предприятие одним запросом
    @Query("""
            select new com.example.shop.dto.AccountView(
                u.fullName, u.email, u.phone,
                c.name, c.edrpou, c.legalAddress, c.iban, c.vatPayer, c.ipn, c.status)
            from AppUser u join u.company c
            where u.id = :userId
            """)
    Optional<AccountView> findAccount(@Param("userId") Long userId);
}
