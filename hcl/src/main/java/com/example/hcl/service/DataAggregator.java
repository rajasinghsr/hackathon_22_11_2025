package com.example.hcl.service;

import com.example.hcl.vo.Settlement;
import com.example.hcl.vo.TransactionRecord;
import com.example.hcl.vo.WalletFeeRecord;
import org.springframework.stereotype.Service;
import java.util.List;

// You must ensure this class is annotated as a Spring bean
@Service
public class DataAggregator {

    // Renamed the method to reflect its purpose: calculating and returning data
    public AuditSummaryResponse calculateAuditSummary(
            List<WalletFeeRecord> walletFeeRecords,
            List<Settlement> settlements,
            List<TransactionRecord> transactionRecords) {

        // 1. Initialize Accumulator Variables
        double totalWalletFee = 0.0;
        double totalCreditAmount = 0.0;
        double totalDebitAmount = 0.0;
        double totalProcessedSettlement = 0.0;
        double totalReversedSettlement = 0.0;
        double totalHoldSettlement = 0.0;


        // 2. Loop for WalletFeeRecord (Calculates Total Wallet Fee)
        for (WalletFeeRecord record : walletFeeRecords) {
            totalWalletFee += record.getAmount();
        }


        // 3. Loop for Settlement (Calculates Total Settlement by Status)
        for (Settlement record : settlements) {
            // Note: Assuming Settlement.Status enum is accessible
            switch (record.getStatus()) {
                case PROCESSED:
                    totalProcessedSettlement += record.getAmount();
                    break;
                case REVERSED:
                    totalReversedSettlement += record.getAmount();
                    break;
                case HOLD: // Mapped to 'Total Settlement In Progress'
                    totalHoldSettlement += record.getAmount();
                    break;
            }
        }


        // 4. Loop for TransactionRecord (Calculates Total Credit/Debit Amount)
        for (TransactionRecord record : transactionRecords) {
            double amount = record.getAmount();
            // A transaction amount is both a debit and a credit globally
            totalDebitAmount += amount;
            totalCreditAmount += amount;
        }

        // 5. Create and return the AuditSummaryResponse DTO
        return new AuditSummaryResponse(
                transactionRecords.size(),
                totalWalletFee,
                totalCreditAmount,
                totalDebitAmount,
                totalProcessedSettlement,
                totalReversedSettlement,
                totalHoldSettlement
        );
    }
}
