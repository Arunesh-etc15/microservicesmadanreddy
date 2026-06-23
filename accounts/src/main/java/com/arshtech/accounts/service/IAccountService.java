package com.arshtech.accounts.service;

import com.arshtech.accounts.dto.AccountDto;
import com.arshtech.accounts.dto.CustomerDto;

public interface IAccountService {

    void createAccount(CustomerDto customerDto);
    CustomerDto fecthAccount(String mboile);
}
