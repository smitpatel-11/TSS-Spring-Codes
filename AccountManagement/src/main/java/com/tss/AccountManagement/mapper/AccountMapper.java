package com.tss.AccountManagement.mapper;

import com.tss.AccountManagement.Model.Account;
import com.tss.AccountManagement.Dto.CreateAccountRequest;
import com.tss.AccountManagement.Dto.AccountResponse;

public class AccountMapper {

    public static Account toEntity(CreateAccountRequest request) {

        Account account = new Account();
        account.setName(request.getName());
        account.setBalance(request.getBalance());
        account.setEmail(request.getEmail());
        account.setMobileNumber(request.getMobileNumber());

        return account;
    }

    public static AccountResponse toResponse(Account account) {

        AccountResponse response = new AccountResponse();
        response.setAccountNumber(account.getAccountNumber());
        response.setName(account.getName());
        response.setBalance(account.getBalance());
        response.setEmail(account.getEmail());
        response.setMobileNumber(account.getMobileNumber());

        return response;
    }
}