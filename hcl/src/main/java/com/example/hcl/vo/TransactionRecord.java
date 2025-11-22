package com.example.hcl.vo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "transaction_record")
@Getter
@Setter
public class TransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "debit_wallet_id")
    private Integer debitWalletId;

    @Column(name = "credit_wallet_id")
    private Integer creditWalletId;

    @Column(name = "product_id")
    private Integer productId;

    @Column(name = "transaction_type")
    private String transactionType;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private Double amount;

}
