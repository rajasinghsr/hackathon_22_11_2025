package com.example.hcl.service;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

// This class will be automatically converted to JSON by Spring/Jackson
@Getter
@Setter
public class AuditSummaryResponse implements Serializable {

    // Transaction Totals
    private int totalNoOfTransactions;
    private double totalWalletFee;
    private double totalCreditAmountFromCustomer;
    private double totalDebitAmountToMerchant;

    // Settlement Totals
    private double totalProcessedSettlement;
    private double totalReversedSettlement;
    private double totalHoldSettlement;

    // --- Constructor ---
    public AuditSummaryResponse(int totalNoOfTransactions, double totalWalletFee, double totalCreditAmountFromCustomer,
                                double totalDebitAmountToMerchant, double totalProcessedSettlement,
                                double totalReversedSettlement, double totalHoldSettlement) {
        this.totalNoOfTransactions = totalNoOfTransactions;
        this.totalWalletFee = totalWalletFee;
        this.totalCreditAmountFromCustomer = totalCreditAmountFromCustomer;
        this.totalDebitAmountToMerchant = totalDebitAmountToMerchant;
        this.totalProcessedSettlement = totalProcessedSettlement;
        this.totalReversedSettlement = totalReversedSettlement;
        this.totalHoldSettlement = totalHoldSettlement;
    }

    // --- Getters (Required by Jackson for serialization) ---
    public int getTotalNoOfTransactions() {
        return totalNoOfTransactions;
    }

    public double getTotalWalletFee() {
        return totalWalletFee;
    }

    public double getTotalCreditAmountFromCustomer() {
        return totalCreditAmountFromCustomer;
    }

    public double getTotalDebitAmountToMerchant() {
        return totalDebitAmountToMerchant;
    }

    public double getTotalProcessedSettlement() {
        return totalProcessedSettlement;
    }

    public double getTotalReversedSettlement() {
        return totalReversedSettlement;
    }

    public double getTotalHoldSettlement() {
        return totalHoldSettlement;
    }
}
