
package com.banking.frauddetection.service;

import com.banking.frauddetection.entity.Transaction;
import com.banking.frauddetection.ml.FraudDetectionModel;
import com.banking.frauddetection.repository.TransactionRepository;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    private final FraudDetectionModel fraudDetectionModel =
            new FraudDetectionModel();

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @PostConstruct
    public void initializeModel() {
        try {
            fraudDetectionModel.trainModel();
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Unable to train the fraud detection model", e
            );
        }
    }

    public Transaction saveTransaction(Transaction transaction) {
        try {
            double amount = transaction.getAmount();
            String transactionType = transaction.getTransactionType();
            String merchantCategory = transaction.getMerchantCategory();
            double hour = transaction.getHourOfDay();
            int transactionsLast24h = transaction.getTransactionsLast24h();

            String international =
                    transaction.isInternational() ? "1" : "0";

            System.out.println("\n========== WEBSITE ML INPUT ==========");
            System.out.println("Amount: " + amount);
            System.out.println("Transaction Type: " + transactionType);
            System.out.println("Merchant Category: " + merchantCategory);
            System.out.println("Hour: " + hour);
            System.out.println("Transactions Last 24 Hours: " + transactionsLast24h);
            System.out.println("International: " + international);

            String prediction = fraudDetectionModel.predictFraud(
                    amount,
                    transactionType,
                    merchantCategory,
                    hour,
                    transactionsLast24h,
                    international
            );

            System.out.println("ML Prediction: " + prediction);
            System.out.println("======================================\n");

            if ("1".equals(prediction)) {
                transaction.setFraudStatus("POTENTIAL FRAUD");
            } else {
                transaction.setFraudStatus("NORMAL");
            }

            return transactionRepository.save(transaction);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Unable to predict transaction fraud", e
            );
        }
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id).orElse(null);
    }

    public long getTotalTransactions() {
        return transactionRepository.count();
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }
}
