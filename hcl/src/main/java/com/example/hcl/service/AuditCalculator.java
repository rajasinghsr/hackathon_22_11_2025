package com.example.hcl.service;

import com.example.hcl.vo.Settlement;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AuditCalculator {

    public void calculateCustomerAudit(List<Settlement> settlementRecords) {

        // Map to store: Wallet ID -> Totals (Credit & Debit, and User ID)
        Map<Integer, WalletTotals> customerAuditMap = new HashMap<>();

        System.out.println("--- Processing Transaction Records for Audit ---");

        for (Settlement record : settlementRecords) {

            double amount = record.getAmount();
            int debitWalletId = record.getCustomerId();
            int creditWalletId = record.getMerchantId();

            // ASSUMPTION: The wallet ID is used as the User ID for initialization.
            // In a real application, you would fetch the actual User ID here.
            Integer debitUserId = debitWalletId;
            Integer creditUserId = creditWalletId;

            // 1. Handle DEBIT side of the transaction
            // Pass the User ID to the WalletTotals constructor when creating a new entry
            WalletTotals debitTotals = customerAuditMap.computeIfAbsent(
                    debitWalletId,
                    k -> new WalletTotals(debitUserId) // <-- Pass User ID
            );
            debitTotals.addDebit(amount);

            // 2. Handle CREDIT side of the transaction
            // Pass the User ID to the WalletTotals constructor when creating a new entry
            WalletTotals creditTotals = customerAuditMap.computeIfAbsent(
                    creditWalletId,
                    k -> new WalletTotals(creditUserId) // <-- Pass User ID
            );
            creditTotals.addCredit(amount);

            // Printing logic (as provided by you)
            //System.out.println("------------------------------------");
            //System.out.println("ID: " + record.getId() + " | Amount: " + amount);
            //System.out.println("DEBIT: Wallet " + debitWalletId + " | CREDIT: Wallet " + creditWalletId);
        }

        // 3. Print Final Customer-Wise Audit Summary
        System.out.println("\n==============================================");
        System.out.println("         CUSTOMER/WALLET AUDIT SUMMARY          ");
        System.out.println("==============================================");

        // Iterate through the map to print the calculated totals for each wallet
        for (Map.Entry<Integer, WalletTotals> entry : customerAuditMap.entrySet()) {
            Integer walletId = entry.getKey();
            WalletTotals totals = entry.getValue();

            // Print the Wallet ID AND the User ID
            System.out.printf("Wallet ID: %d (User ID: %d)\n", walletId, totals.getUserId()); // <-- PRINTING USER ID
            System.out.printf("  Total Credit: %.2f\n", totals.getTotalCredit());
            System.out.printf("  Total Debit:  %.2f\n", totals.getTotalDebit());
            System.out.println("----------------------------------------------");
        }
    }
}