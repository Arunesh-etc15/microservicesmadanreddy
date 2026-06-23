package com.arshtech.accounts.controller;

import com.arshtech.accounts.constants.AccountsConstants;
import com.arshtech.accounts.dto.CustomerDto;
import com.arshtech.accounts.dto.ResponseDto;
import com.arshtech.accounts.service.IAccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api",produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class AccountController {

    private IAccountService accountService;

    @GetMapping("/sayhello")
    public String sayHello(){
        return "<h1>Hello Microservices<h1>";
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@RequestBody CustomerDto customerDto){
        System.out.println("Arunesh"+customerDto.toString());
        accountService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body( new ResponseDto(AccountsConstants.STATUS_201,AccountsConstants.MESSAGE_201));
    }
    @GetMapping("/fetch")
    public ResponseEntity<CustomerDto> fetchAccountDetails(@RequestParam String mobileNumber){

        CustomerDto customerDto = accountService.fecthAccount(mobileNumber);

        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }
}
