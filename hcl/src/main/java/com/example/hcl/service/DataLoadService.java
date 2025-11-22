package com.example.hcl.service;

import com.example.hcl.vo.WalletFeeRecord;
import com.example.hcl.vo.Settlement;
import com.example.hcl.vo.TransactionRecord;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DataLoadService {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    AuditCalculator auditCalculator;

    @Autowired
    DataAggregator dataAggregator;

    public List<WalletFeeRecord> getWalletFeeRecordsByDate(LocalDateTime startDate, LocalDateTime endDate) {
        String query = "SELECT w FROM WalletFeeRecord w WHERE w.date BETWEEN :startDate AND :endDate";
        TypedQuery<WalletFeeRecord> typedQuery = entityManager.createQuery(query, WalletFeeRecord.class);
        typedQuery.setParameter("startDate", startDate);
        typedQuery.setParameter("endDate", endDate);
        return typedQuery.getResultList();
    }

    public List<Settlement> getSettlementsByDate(LocalDateTime startDate, LocalDateTime endDate) {
        String query = "SELECT s FROM Settlement s WHERE s.date BETWEEN :startDate AND :endDate";
        TypedQuery<Settlement> typedQuery = entityManager.createQuery(query, Settlement.class);
        typedQuery.setParameter("startDate", startDate);
        typedQuery.setParameter("endDate", endDate);
        return typedQuery.getResultList();
    }

    public List<TransactionRecord> getTransactionRecordsByDate(LocalDateTime startDate, LocalDateTime endDate) {
        String query = "SELECT t FROM TransactionRecord t WHERE t.date BETWEEN :startDate AND :endDate";
        TypedQuery<TransactionRecord> typedQuery = entityManager.createQuery(query, TransactionRecord.class);
        typedQuery.setParameter("startDate", startDate);
        typedQuery.setParameter("endDate", endDate);
        return typedQuery.getResultList();
    }

    public AuditSummaryResponse getAllData(LocalDateTime startDate, LocalDateTime endDate) {
        List<WalletFeeRecord> walletFeeRecords = getWalletFeeRecordsByDate(startDate, endDate);
        List<Settlement> settlements = getSettlementsByDate(startDate, endDate);
        List<TransactionRecord> transactionRecords = getTransactionRecordsByDate(startDate, endDate);

        // 1. Initialize Accumulator Variables
        // Use Double or BigDecimal for currency (Double used here for simplicity)
        double totalWalletFee = 0.0;
        double totalCreditAmount = 0.0;
        double totalDebitAmount = 0.0;
        double totalProcessedSettlement = 0.0;
        double totalReversedSettlement = 0.0;
        double totalHoldSettlement = 0.0;


        // 2. Loop for WalletFeeRecord (Calculates Total Wallet Fee)
        //System.out.println("\n--- WALLET FEE RECORDS ---");
        for (WalletFeeRecord record : walletFeeRecords) {

            // Calculation: Sum up all fee amounts
            totalWalletFee += record.getAmount();

            // Printing logic (as provided by you)
            //System.out.println("------------------------------------");
            //.out.println("ID: " + record.getId());
            //System.out.println("Amount: " + record.getAmount());
            //System.out.println("Date: " + record.getDate());
            //System.out.println("Merchant ID: " + record.getMerchantId());
        }


        // 3. Loop for Settlement (Calculates Total Settlement by Status)
        //System.out.println("\n--- SETTLEMENT RECORDS ---");
        for (Settlement record : settlements) {

            // Calculation: Check status and add to the correct total
            switch (record.getStatus()) {
                case PROCESSED:
                    totalProcessedSettlement += record.getAmount();
                    break;
                case REVERSED:
                    totalReversedSettlement += record.getAmount();
                    break;
                case HOLD:
                    totalHoldSettlement += record.getAmount();
                    break;
            }

            // Printing logic (as provided by you)
            //System.out.println("------------------------------------");
            //System.out.println("ID: " + record.getId());
            //System.out.println("Transaction ID: " + record.getTransactionId());
            //System.out.println("Customer ID: " + record.getCustomerId());
            //System.out.println("Merchant ID: " + record.getMerchantId());
            //System.out.println("Amount: " + record.getAmount());
            //System.out.println("Status: " + record.getStatus());
            //System.out.println("Date: " + record.getDate());
        }


        // 4. Loop for TransactionRecord (Calculates Total Credit/Debit Amount)
        //System.out.println("\n--- TRANSACTION RECORDS ---");
        for (TransactionRecord record : transactionRecords) {

            // Calculation: In this double-entry context, a transaction's
            // single 'amount' is both the debit and the credit amount.
            totalDebitAmount += record.getAmount();
            totalCreditAmount += record.getAmount();

            // Printing logic (as provided by you)
            //System.out.println("------------------------------------");
            //System.out.println("ID: " + record.getId());
            //System.out.println("Debit Wallet ID: " + record.getDebitWalletId());
            //System.out.println("Credit Wallet ID: " + record.getCreditWalletId());
            //System.out.println("Product ID: " + record.getProductId());
            //System.out.println("Transaction Type: " + record.getTransactionType());
            //System.out.println("Amount: " + record.getAmount());
            //System.out.println("Date: " + record.getDate());
        }

        System.out.println("------------------------------------");
        //auditCalculator.calculateCustomerAudit(settlements);

        // 5. Print the Final Calculated Totals
        System.out.println("\n====================================");
        System.out.println("            TOTALS SUMMARY            ");
        System.out.println("====================================");
        System.out.printf("Total No Of Transactions:          %d\n", transactionRecords.size());
        System.out.printf("Total Wallet Fee:                  %.2f\n", totalWalletFee);
        System.out.printf("Total Credit Amount from Customer: %.2f\n", totalCreditAmount);
        System.out.printf("Total Debit Amount to Merchant:    %.2f\n", totalDebitAmount);
        System.out.println("------------------------------------");
        System.out.printf("Total Processed Settlement:        %.2f\n", totalProcessedSettlement);
        System.out.printf("Total Reversed Settlement:         %.2f\n", totalReversedSettlement);
        System.out.printf("Total Settlement In Progress:      %.2f\n", totalHoldSettlement);
        System.out.println("====================================");
        return dataAggregator.calculateAuditSummary(walletFeeRecords, settlements, transactionRecords);

    }
}
