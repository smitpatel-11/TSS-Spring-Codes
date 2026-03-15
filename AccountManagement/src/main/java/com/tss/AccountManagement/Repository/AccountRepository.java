package com.tss.AccountManagement.Repository;

import com.tss.AccountManagement.Model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(long accountNumber);
    void deleteByAccountNumber(long accountNumber);
}
