
package com.app.banking_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@Table(name = "Transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String transType;

    private LocalDateTime time;

    @ManyToOne
    @JoinColumn(name = "acc_id", nullable = false)
    private Account account;

    @PrePersist
    public void onCreate() {
        time = LocalDateTime.now();
    }
}
