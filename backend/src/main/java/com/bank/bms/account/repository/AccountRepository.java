package com.bank.bms.account.repository;

import com.bank.bms.account.entity.Account;
import com.bank.bms.account.enum_.AccountStatus;
import com.bank.bms.account.enum_.AccountType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByUserId(Long userId);

    Page<Account> findByStatus(AccountStatus status, Pageable pageable);

    Page<Account> findByAccountType(AccountType accountType, Pageable pageable);

    boolean existsByAccountNumber(String accountNumber);
}
