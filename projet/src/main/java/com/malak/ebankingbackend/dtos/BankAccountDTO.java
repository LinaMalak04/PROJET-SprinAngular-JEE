package com.malak.ebankingbackend.dtos;

import com.malak.ebankingbackend.enums.AccountStatus;
import lombok.Data;

import java.util.Date;

@Data
public class BankAccountDTO {
    private String id;
    private Date createdAt;
    private Double balance;
    private AccountStatus status;
    private String currency;
    private String type; // "CurrentAccount" or "SavingAccount" – JSON discriminator
    private CustomerDTO customerDTO;
}
