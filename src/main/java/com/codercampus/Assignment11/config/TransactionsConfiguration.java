package com.codercampus.Assignment11.config;

import com.codercampus.Assignment11.repository.TransactionRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TransactionsConfiguration {

    @Bean
    public TransactionRepository transactionRepository() {
        return new TransactionRepository();
    }
}
