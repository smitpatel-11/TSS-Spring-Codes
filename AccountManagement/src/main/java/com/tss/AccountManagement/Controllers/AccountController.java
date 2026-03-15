package com.tss.AccountManagement.Controllers;

import com.tss.AccountManagement.Dto.AccountResponse;
import com.tss.AccountManagement.Dto.CreateAccountRequest;
import com.tss.AccountManagement.Service.AccountService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;


    @PostMapping
    public AccountResponse createAccount(@RequestBody CreateAccountRequest request) {
        return accountService.createAccount(request);
    }

    @GetMapping
    public Page<AccountResponse> getAllAccounts(Pageable pageable) {
        return accountService.getAllAccounts(pageable);
    }

    @GetMapping("/{accountNumber}")
    public AccountResponse getAccount(@PathVariable Long accountNumber) {
        return accountService.getAccountByNumber(accountNumber);
    }

    @DeleteMapping("/{accountNumber}")
    public String deleteAccount(@PathVariable Long accountNumber) {
        accountService.deleteAccount(accountNumber);
        return "Account deleted successfully";
    }

    @PutMapping("/update/{accountNumber}")
    public AccountResponse updateContact(
            @PathVariable Long accountNumber,
            @RequestParam String email,
            @RequestParam String mobileNumber) {

        return accountService.updateContact(accountNumber, email, mobileNumber);
    }

    @PostMapping("/credit/{accountNumber}")
    public AccountResponse credit(
            @PathVariable Long accountNumber,
            @RequestParam double amount) {

        return accountService.credit(accountNumber, amount);
    }

    @PostMapping("/debit/{accountNumber}")
    public AccountResponse debit(
            @PathVariable Long accountNumber,
            @RequestParam double amount) {

        return accountService.debit(accountNumber, amount);
    }
}