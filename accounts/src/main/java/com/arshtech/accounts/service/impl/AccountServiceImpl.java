package com.arshtech.accounts.service.impl;

import com.arshtech.accounts.constants.AccountsConstants;
import com.arshtech.accounts.dto.AccountDto;
import com.arshtech.accounts.dto.CustomerDto;
import com.arshtech.accounts.entity.Accounts;
import com.arshtech.accounts.entity.Customer;
import com.arshtech.accounts.exception.CustomerAlreadyExistException;
import com.arshtech.accounts.exception.ResourceNotFoundException;
import com.arshtech.accounts.mapper.AccountMapper;
import com.arshtech.accounts.mapper.CustomerMapper;
import com.arshtech.accounts.repository.AccountRepository;
import com.arshtech.accounts.repository.CustomerRepository;
import com.arshtech.accounts.service.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService {
    private CustomerRepository customerRepository;
    private AccountRepository accountRepository;
    /**
     * @param customerDto
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistException("Customer already exist with mobile number "
                    +customerDto.getMobileNumber());
        }
        Customer customer = CustomerMapper.maptoCustomer(customerDto, new Customer());
        customer.setCreatedAt(LocalDate.now());
        customer.setCreatedBy("Arunesh");
        Customer savedCustomer = customerRepository.save(customer);
        accountRepository.save(createAccount(savedCustomer));
    }



    private Accounts createAccount(Customer customer){
        Accounts newAccount=new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAcctNumber=1000000000L+new Random().nextInt(900000000);
        newAccount.setAccountNumber(randomAcctNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setCreatedAt(LocalDate.now());
        newAccount.setCreatedBy("Arunesh");
        return newAccount;
    }

    /**
     * @param mboile
     * @return
     */
    @Override
    public CustomerDto fecthAccount(String mboile) {
        Customer customer = customerRepository.findByMobileNumber(mboile).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mpbile Number", mboile)
        );
        Accounts accounts = accountRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(
                () -> new ResourceNotFoundException("Account", "CustomerId",String.valueOf(customer.getCustomerId()))
        );
        CustomerDto customerDto=CustomerMapper.maptoCustomerDto(customer,new CustomerDto());
        customerDto.setAccountDto(AccountMapper.maptoAccountDto(accounts,new AccountDto()));

        return customerDto;
    }
}
