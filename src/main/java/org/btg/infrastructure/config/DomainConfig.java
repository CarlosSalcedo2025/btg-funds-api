package org.btg.infrastructure.config;

import org.btg.domain.ports.out.FundRepository;
import org.btg.domain.ports.out.NotificationPort;
import org.btg.domain.ports.out.TransactionRepository;
import org.btg.domain.ports.out.UserRepository;
import org.btg.domain.services.FundService;
import org.btg.domain.services.TransactionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainConfig {

    @Bean
    public FundService fundService(UserRepository userRepository,
                                   FundRepository fundRepository,
                                   TransactionRepository transactionRepository,
                                   NotificationPort notificationPort) {
        return new FundService(userRepository, fundRepository, transactionRepository, notificationPort);
    }

    @Bean
    public TransactionService transactionService(TransactionRepository transactionRepository) {
        return new TransactionService(transactionRepository);
    }
}
