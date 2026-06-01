package com.ebms.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    private String type; // SAVINGS, CHECKING
    private BigDecimal balance = BigDecimal.ZERO;
    private boolean active = true;
}
