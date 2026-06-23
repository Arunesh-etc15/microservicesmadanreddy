package com.arshtech.accounts.dto;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class AccountDto
{

    private long accountNumber;
    private String accountType;
    private String branchAddress;
}
