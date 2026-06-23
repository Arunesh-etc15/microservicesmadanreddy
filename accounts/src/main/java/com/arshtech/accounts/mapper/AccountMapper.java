package com.arshtech.accounts.mapper;

import com.arshtech.accounts.dto.AccountDto;
import com.arshtech.accounts.entity.Accounts;

public class AccountMapper {

    public static AccountDto maptoAccountDto(Accounts accounts,AccountDto accountDto){

        accountDto.setAccountNumber(accounts.getAccountNumber());
        accountDto.setAccountType(accounts.getAccountType());
        accountDto.setBranchAddress(accounts.getBranchAddress());
        return accountDto;
    }

    public static  Accounts maptoAccounts(AccountDto accountDto,Accounts accounts){
        accounts.setAccountNumber(accountDto.getAccountNumber());
        accounts.setAccountType(accountDto.getAccountType());
        accounts.setBranchAddress(accountDto.getBranchAddress());
        return accounts;
    }
}
