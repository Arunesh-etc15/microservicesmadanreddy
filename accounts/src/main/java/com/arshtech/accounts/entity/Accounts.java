package com.arshtech.accounts.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
//@Data  // create extra method like equal hascode  and value
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Accounts extends BaseEntity{

    private long customerId;
    @Id
    private long accountNumber;
    private String accountType;
    private String mobileNumber;
    private String branchAddress;

}
