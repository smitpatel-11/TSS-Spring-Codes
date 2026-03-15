package com.tss.AccountManagement.Service;

import com.tss.AccountManagement.Dto.CreateAccountRequest;
import com.tss.AccountManagement.Dto.AccountResponse;
import com.tss.AccountManagement.mapper.AccountMapper;
import com.tss.AccountManagement.Model.Account;
import com.tss.AccountManagement.Repository.AccountRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;


    public AccountResponse createAccount(CreateAccountRequest request) {

        Account account = AccountMapper.toEntity(request);
        account.setAccountNumber(generateAccountNumber());
        Account savedAccount = accountRepository.save(account);

        return AccountMapper.toResponse(savedAccount);
    }

    public Page<AccountResponse> getAllAccounts(Pageable pageable) {

        return accountRepository.findAll(pageable)
                .map(AccountMapper::toResponse);
    }


    public AccountResponse getAccountByNumber(Long accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return AccountMapper.toResponse(account);
    }


    public void deleteAccount(Long accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        accountRepository.delete(account);
    }


    public AccountResponse updateContact(Long accountNumber, String email, String mobileNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setEmail(email);
        account.setMobileNumber(mobileNumber);
        Account updatedAccount = accountRepository.save(account);

        return AccountMapper.toResponse(updatedAccount);
    }

    public AccountResponse credit(Long accountNumber, double amount) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        account.setBalance(account.getBalance() + amount);
        Account updatedAccount = accountRepository.save(account);

        return AccountMapper.toResponse(updatedAccount);
    }

    public AccountResponse debit(Long accountNumber, double amount) {

        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        Account updatedAccount = accountRepository.save(account);

        return AccountMapper.toResponse(updatedAccount);
    }

    private Long generateAccountNumber() {

        Long accountNumber;
        Random random = new Random();

        do {
            accountNumber = 1000000000L + random.nextInt(900000000);
        }
        while (accountRepository.findByAccountNumber(accountNumber).isPresent());

        return accountNumber;
    }
}