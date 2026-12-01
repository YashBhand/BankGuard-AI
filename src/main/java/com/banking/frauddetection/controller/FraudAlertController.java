
package com.banking.frauddetection.controller;

import com.banking.frauddetection.entity.Transaction;
import com.banking.frauddetection.service.TransactionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class FraudAlertController {

    private final TransactionService transactionService;

    public FraudAlertController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/fraud-alerts")
    public String showFraudAlerts(Model model) {

        List<Transaction> fraudAlerts =
                transactionService.getAllTransactions()
                .stream()
                .filter(t -> "POTENTIAL FRAUD".equals(t.getFraudStatus()))
                .toList();

        model.addAttribute("fraudAlerts", fraudAlerts);

        model.addAttribute("totalFraudAlerts", fraudAlerts.size());

        return "fraud-alerts";
    }
}
