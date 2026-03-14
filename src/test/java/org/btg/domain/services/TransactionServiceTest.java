package org.btg.domain.services;

import org.btg.application.dto.TransactionResponse;
import org.btg.domain.models.Transaction;

import org.btg.domain.ports.out.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionService transactionService;

    private Transaction transaction1;
    private Transaction transaction2;

    @BeforeEach
    void setUp() {
        transaction1 = Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId("user123")
                .fundId("fund1")
                .type(Transaction.TransactionType.OPEN)
                .amount(new BigDecimal("100000"))
                .date(LocalDateTime.now().minusDays(1))
                .build();

        transaction2 = Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId("user123")
                .fundId("fund2")
                .type(Transaction.TransactionType.CANCEL)
                .amount(new BigDecimal("50000"))
                .date(LocalDateTime.now())
                .build();
    }

    @Test
    void getTransactionsByUserId_ShouldReturnMappedResponses() {
        // Arrange
        String userId = "user123";
        when(transactionRepository.findByUserId(userId)).thenReturn(Arrays.asList(transaction1, transaction2));

        // Act
        List<TransactionResponse> responses = transactionService.getTransactionsByUserId(userId);

        // Assert
        assertNotNull(responses);
        assertEquals(2, responses.size());

        // Assert mapping of first transaction
        TransactionResponse response1 = responses.get(0);
        assertEquals(transaction1.getId(), response1.getId());
        assertEquals(transaction1.getUserId(), response1.getUserId());
        assertEquals(transaction1.getFundId(), response1.getFundId());
        assertEquals(transaction1.getType(), response1.getType());
        assertEquals(transaction1.getAmount(), response1.getAmount());
        assertEquals(transaction1.getDate(), response1.getDate());

        // Assert mapping of second transaction
        TransactionResponse response2 = responses.get(1);
        assertEquals(transaction2.getId(), response2.getId());
        assertEquals(transaction2.getUserId(), response2.getUserId());
        assertEquals(transaction2.getFundId(), response2.getFundId());
        assertEquals(transaction2.getType(), response2.getType());
        assertEquals(transaction2.getAmount(), response2.getAmount());
        assertEquals(transaction2.getDate(), response2.getDate());

        verify(transactionRepository, times(1)).findByUserId(userId);
    }

    @Test
    void getTransactionsByUserId_WhenNoTransactionsExist_ShouldReturnEmptyList() {
        // Arrange
        String userId = "user123";
        when(transactionRepository.findByUserId(userId)).thenReturn(Collections.emptyList());

        // Act
        List<TransactionResponse> responses = transactionService.getTransactionsByUserId(userId);

        // Assert
        assertNotNull(responses);
        assertTrue(responses.isEmpty());
        verify(transactionRepository, times(1)).findByUserId(userId);
    }
}
