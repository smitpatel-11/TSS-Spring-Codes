package com.tss.AccountManagement.Dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AccountResponse {

    private Long accountNumber;
    private String name;
    private double balance;
    private String email;
    private String mobileNumber;
    private LocalDateTime accountCreationDate;
}