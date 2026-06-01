package com.ebms.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class FraudReport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    private String cardNumber;
    private String description;
    private String status; // OPEN, RESOLVED
}
