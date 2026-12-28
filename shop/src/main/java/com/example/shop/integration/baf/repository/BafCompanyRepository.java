package com.example.shop.integration.baf.repository;

import com.example.shop.integration.baf.dto.NewCompanyDto;
import com.example.shop.user.AppUser;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.List;

// Выборки для BAF. Лежат здесь, чтобы основной код не знал о формате BAF
public interface BafCompanyRepository extends Repository<AppUser, Long> {

    // Заявки, которые BAF ещё не получил, старые первыми. Одним запросом вместе с контактным лицом:
    // это первый пользователь предприятия
    @Query("""
            select new com.example.shop.integration.baf.dto.NewCompanyDto(
                c.edrpou, c.name, c.legalAddress, c.iban, c.vatPayer, c.ipn,
                u.fullName, u.email, u.phone, c.createdAt)
            from AppUser u join u.company c
            where c.status = com.example.shop.company.CompanyStatus.PENDING
              and c.bafReceivedAt is null
              and u.id = (select min(first.id) from AppUser first where first.company = c)
            order by c.createdAt
            """)
    List<NewCompanyDto> findNew(Pageable pageable);
}
