package com.codercampus.Assignment11.web;


import com.codercampus.Assignment11.domain.Transaction;
import com.codercampus.Assignment11.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Comparator;
import java.util.List;

@Controller
public class TransactionController {

    private final TransactionRepository transactionRepository;

    @Autowired
    public TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @GetMapping("/transactions")
    public String getTransactions(ModelMap model) {
        List<Transaction> transactionList = transactionRepository.findAll();
//        System.out.println("The number of transactions found is:" + transactionList.size());
        transactionList.sort(Comparator.comparing(Transaction::getDate));
        model.put("transactionList", transactionList);
        return "transactions";
    }

    @GetMapping("/transactions/{theTransactionId}")
    public String getOneTransaction(@PathVariable Integer theTransactionId, ModelMap model) {
        Transaction theTransaction = transactionRepository.findById(theTransactionId);
        model.put("theTransaction", theTransaction);
        return "onetransaction";
    }

}
