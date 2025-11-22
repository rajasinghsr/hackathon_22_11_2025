package com.example.hcl.service;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WalletTotals {
    private double totalCredit = 0.0;
    private double totalDebit = 0.0;
    private Integer userId;

    public WalletTotals(Integer userId) {
        this.userId = userId;
    }

    public void addCredit(double amount) {
        this.totalCredit += amount;
    }

    public void addDebit(double amount) {
        this.totalDebit += amount;
    }
}
