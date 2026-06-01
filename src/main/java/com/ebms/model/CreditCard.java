package com.ebms.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CreditCard {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    private String cardNumber;
    private String status; // ACTIVE, LOCKED, REPLACED
}
