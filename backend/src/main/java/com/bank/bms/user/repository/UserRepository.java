package com.bank.bms.user.repository;

import com.bank.bms.user.entity.User;
import com.bank.bms.user.enum_.UserStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    Page<User> findByStatusAndDeletedFalse(UserStatus status, Pageable pageable);

    Page<User> findByDeletedFalse(Pageable pageable);
}
