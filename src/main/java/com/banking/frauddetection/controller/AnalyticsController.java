
package com.banking.frauddetection.controller;

import com.banking.frauddetection.entity.Transaction;
import com.banking.frauddetection.service.TransactionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class AnalyticsController {

    private final TransactionService transactionService;

    public AnalyticsController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/analytics")
    public String showAnalytics(Model model) {

        List<Transaction> transactions =
                transactionService.getAllTransactions();

        long totalTransactions = transactions.size();

        long normalTransactions = transactions.stream()
                .filter(t -> "NORMAL".equalsIgnoreCase(
                        t.getFraudStatus() == null ? "" : t.getFraudStatus().trim()))
                .count();

        long fraudTransactions = transactions.stream()
                .filter(t -> "POTENTIAL FRAUD".equalsIgnoreCase(
                        t.getFraudStatus() == null ? "" : t.getFraudStatus().trim()))
                .count();

        long notAnalyzedTransactions = transactions.stream()
                .filter(t -> t.getFraudStatus() == null
                        || t.getFraudStatus().isBlank())
                .count();

        double totalAmount = transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        double averageAmount = totalTransactions > 0
                ? totalAmount / totalTransactions
                : 0.0;

        double fraudShare = totalTransactions > 0
                ? fraudTransactions * 100.0 / totalTransactions
                : 0.0;

        Map<String, Long> categoryCounts = transactions.stream()
                .filter(t -> t.getMerchantCategory() != null)
                .collect(Collectors.groupingBy(
                        Transaction::getMerchantCategory,
                        Collectors.counting()
                ));

        model.addAttribute("totalTransactions", totalTransactions);
        model.addAttribute("normalTransactions", normalTransactions);
        model.addAttribute("fraudTransactions", fraudTransactions);
        model.addAttribute("notAnalyzedTransactions", notAnalyzedTransactions);
        model.addAttribute("totalAmount", totalAmount);
        model.addAttribute("averageAmount", averageAmount);
        model.addAttribute("fraudShare", fraudShare);
        model.addAttribute("categoryCounts", categoryCounts);

        return "analytics";
    }
}
