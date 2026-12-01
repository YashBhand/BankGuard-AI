
package com.banking.frauddetection.controller;

import com.banking.frauddetection.service.TransactionService;
import com.banking.frauddetection.entity.Transaction;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Comparator;
import java.util.List;

@Controller
public class DashboardController {

    private final TransactionService transactionService;

    public DashboardController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {

        List<Transaction> transactions =
                transactionService.getAllTransactions();

        long totalTransactions = transactions.size();

        long normalTransactions = transactions.stream()
                .filter(t -> "NORMAL".equalsIgnoreCase(
                        t.getFraudStatus() == null
                                ? ""
                                : t.getFraudStatus().trim()))
                .count();

        long fraudTransactions = transactions.stream()
                .filter(t -> "POTENTIAL FRAUD".equalsIgnoreCase(
                        t.getFraudStatus() == null
                                ? ""
                                : t.getFraudStatus().trim()))
                .count();

        long notAnalyzedTransactions = transactions.stream()
                .filter(t -> t.getFraudStatus() == null
                        || t.getFraudStatus().isBlank())
                .count();

        double totalAmount = transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        double fraudDetectionRate = totalTransactions > 0
                ? fraudTransactions * 100.0 / totalTransactions
                : 0.0;

        List<Transaction> recentTransactions = transactions.stream()
                .sorted(Comparator.comparing(
                        Transaction::getTransactionDate,
                        Comparator.nullsLast(Comparator.reverseOrder())
                ))
                .limit(5)
                .toList();

        model.addAttribute("totalTransactions", totalTransactions);
        model.addAttribute("normalTransactions", normalTransactions);
        model.addAttribute("fraudTransactions", fraudTransactions);
        model.addAttribute("notAnalyzedTransactions", notAnalyzedTransactions);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("fraudDetectionRate", fraudDetectionRate);
        model.addAttribute("recentTransactions", recentTransactions);

        return "dashboard";
    }
}
