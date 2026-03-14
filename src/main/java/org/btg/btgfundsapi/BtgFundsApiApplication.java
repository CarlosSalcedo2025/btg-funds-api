package org.btg.btgfundsapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication(scanBasePackages = "org.btg")
@EnableMongoRepositories(basePackages = "org.btg.infrastructure.repositories")
public class BtgFundsApiApplication {

    public static void main(String[] args) {
        String[] customArgs = new String[args.length + 1];
        System.arraycopy(args, 0, customArgs, 0, args.length);
        customArgs[customArgs.length - 1] = "--spring.data.mongodb.uri=mongodb://localhost:27018/btg_funds";
        SpringApplication.run(BtgFundsApiApplication.class, customArgs);
    }

}
