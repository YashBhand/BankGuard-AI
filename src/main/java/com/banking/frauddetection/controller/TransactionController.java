package com.banking.frauddetection.controller;

import com.banking.frauddetection.entity.Transaction;
import com.banking.frauddetection.service.TransactionService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // Get transactions after applying search and filters
    private List<Transaction> getFilteredTransactions(
            String accountNumber,
            String merchant,
            String fraudStatus,
            String transactionType) {

        List<Transaction> allTransactions =
                transactionService.getAllTransactions();

        return allTransactions.stream()

                .filter(t -> accountNumber == null
                        || accountNumber.isBlank()
                        || (t.getAccountNumber() != null
                        && t.getAccountNumber().toLowerCase()
                        .contains(accountNumber.trim().toLowerCase())))

                .filter(t -> merchant == null
                        || merchant.isBlank()
                        || (t.getMerchant() != null
                        && t.getMerchant().toLowerCase()
                        .contains(merchant.trim().toLowerCase())))

                .filter(t -> fraudStatus == null
                        || fraudStatus.isBlank()
                        || fraudStatus.equalsIgnoreCase("ALL")
                        || (fraudStatus.equalsIgnoreCase("NOT ANALYZED")
                        && (t.getFraudStatus() == null
                        || t.getFraudStatus().isBlank()))
                        || fraudStatus.equalsIgnoreCase(
                                t.getFraudStatus() == null
                                        ? ""
                                        : t.getFraudStatus().trim()))

                .filter(t -> transactionType == null
                        || transactionType.isBlank()
                        || transactionType.equalsIgnoreCase("ALL")
                        || transactionType.equalsIgnoreCase(
                                t.getTransactionType() == null
                                        ? ""
                                        : t.getTransactionType().trim()))

                .collect(Collectors.toList());
    }

    // Display Transactions with Search and Filters
    @GetMapping("/transactions")
    public String showTransactions(

            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) String merchant,
            @RequestParam(required = false) String fraudStatus,
            @RequestParam(required = false) String transactionType,

            Model model) {

        List<Transaction> allTransactions =
                transactionService.getAllTransactions();

        List<Transaction> filteredTransactions =
                getFilteredTransactions(
                        accountNumber,
                        merchant,
                        fraudStatus,
                        transactionType
                );

        model.addAttribute("transactions", filteredTransactions);
        model.addAttribute("totalTransactions", allTransactions.size());
        model.addAttribute("filteredCount", filteredTransactions.size());

        model.addAttribute("accountNumber", accountNumber);
        model.addAttribute("merchant", merchant);
        model.addAttribute("fraudStatus", fraudStatus);
        model.addAttribute("transactionType", transactionType);

        return "transactions";
    }

    // Export Filtered Transactions to CSV
    @GetMapping("/transactions/export")
    public ResponseEntity<byte[]> exportTransactions(

            @RequestParam(required = false) String accountNumber,
            @RequestParam(required = false) String merchant,
            @RequestParam(required = false) String fraudStatus,
            @RequestParam(required = false) String transactionType) {

        List<Transaction> transactions =
                getFilteredTransactions(
                        accountNumber,
                        merchant,
                        fraudStatus,
                        transactionType
                );

        StringBuilder csv = new StringBuilder();

        csv.append("ID,Account Number,Amount,Transaction Type,")
           .append("Merchant,Merchant Category,Location,")
           .append("Transactions Last 24 Hours,International,")
           .append("Transaction Date,Fraud Status\n");

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        for (Transaction transaction : transactions) {

            csv.append(transaction.getId()).append(",");
            csv.append(csvValue(transaction.getAccountNumber())).append(",");
            csv.append(transaction.getAmount()).append(",");
            csv.append(csvValue(transaction.getTransactionType())).append(",");
            csv.append(csvValue(transaction.getMerchant())).append(",");
            csv.append(csvValue(transaction.getMerchantCategory())).append(",");
            csv.append(csvValue(transaction.getLocation())).append(",");
            csv.append(transaction.getTransactionsLast24h()).append(",");
            csv.append(transaction.isInternational() ? "Yes" : "No").append(",");

            String date = transaction.getTransactionDate() != null
                    ? transaction.getTransactionDate().format(formatter)
                    : "Not Available";

            csv.append(csvValue(date)).append(",");
            csv.append(csvValue(transaction.getFraudStatus())).append("\n");
        }

        byte[] csvBytes = csv.toString()
                .getBytes(StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=BankGuard_Transactions.csv"
                )
                .contentType(new MediaType(
                        "text", "csv", StandardCharsets.UTF_8
                ))
                .body(csvBytes);
    }

    // Escape CSV values safely
    private String csvValue(String value) {

        if (value == null) {
            value = "";
        }

        if (value.matches("^[\\s]*[=+@].*")
                || value.matches("^[\\s]*-.*")) {
            value = "'" + value;
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // Open Add Transaction Form
    @GetMapping("/add-transaction")
    public String showAddTransactionForm(Model model) {

        model.addAttribute("transaction", new Transaction());

        return "add-transaction";
    }

    // Save Transaction
    @PostMapping("/save-transaction")
    public String saveTransaction(
            @ModelAttribute("transaction") Transaction transaction) {

        transactionService.saveTransaction(transaction);

        return "redirect:/transactions";
    }

    // View Transaction Details
    @GetMapping("/transaction/{id}")
    public String showTransactionDetails(
            @PathVariable("id") Long id,
            Model model) {

        Transaction transaction =
                transactionService.getTransactionById(id);

        if (transaction == null) {
            return "redirect:/transactions";
        }

        model.addAttribute("transaction", transaction);

        return "transaction-details";
    }

    // Delete Transaction
    @PostMapping("/delete-transaction/{id}")
    public String deleteTransaction(
            @PathVariable("id") Long id) {

        Transaction transaction =
                transactionService.getTransactionById(id);

        if (transaction != null) {
            transactionService.deleteTransaction(id);
        }

        return "redirect:/transactions";
    }
}