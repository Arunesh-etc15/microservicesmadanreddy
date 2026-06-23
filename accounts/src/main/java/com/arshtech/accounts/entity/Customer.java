package com.arshtech.accounts.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
//@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter@Setter
public class Customer extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "native")
    private long customerId;
    private String name;
    private String email;
    private String mobileNumber;

}
