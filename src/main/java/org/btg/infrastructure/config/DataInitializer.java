package org.btg.infrastructure.config;

import org.btg.infrastructure.entities.FundEntity;
import org.btg.infrastructure.entities.UserEntity;
import org.btg.infrastructure.repositories.MongoFundRepository;
import org.btg.infrastructure.repositories.MongoUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(MongoUserRepository userRepository, MongoFundRepository fundRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                UserEntity user = UserEntity.builder()
                        .name("Usuario Prueba")
                        .balance(new BigDecimal("500000"))
                        .notificationPreference("EMAIL") // or SMS
                        .build();
                userRepository.save(user);
                System.out.println("Created test user with ID: " + user.getId());
            }

            if (fundRepository.count() == 0) {
                List<FundEntity> funds = List.of(
                        FundEntity.builder().name("FPV_BTG_PACTUAL_RECAUDADORA").minimumAmount(new BigDecimal("75000")).category("FPV").build(),
                        FundEntity.builder().name("FPV_BTG_PACTUAL_ECOPETROL").minimumAmount(new BigDecimal("125000")).category("FPV").build(),
                        FundEntity.builder().name("DEUDAPRIVADA").minimumAmount(new BigDecimal("50000")).category("FIC").build(),
                        FundEntity.builder().name("FDO_ACCIONES").minimumAmount(new BigDecimal("250000")).category("FIC").build(),
                        FundEntity.builder().name("FPV_BTG_PACTUAL_DINAMICA").minimumAmount(new BigDecimal("100000")).category("FPV").build()
                );
                
                fundRepository.saveAll(funds);
                System.out.println("Initialized funds in the database");
            }
        };
    }
}
