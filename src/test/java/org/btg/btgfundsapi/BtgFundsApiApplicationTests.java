package org.btg.btgfundsapi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.btg.infrastructure.repositories.MongoFundRepository;
import org.btg.infrastructure.repositories.MongoTransactionRepository;
import org.btg.infrastructure.repositories.MongoUserRepository;

@SpringBootTest
class BtgFundsApiApplicationTests {

    @MockitoBean
    private MongoFundRepository mongoFundRepository;

    @MockitoBean
    private MongoTransactionRepository mongoTransactionRepository;

    @MockitoBean
    private MongoUserRepository mongoUserRepository;

    @Test
    void contextLoads() {
    }

}
