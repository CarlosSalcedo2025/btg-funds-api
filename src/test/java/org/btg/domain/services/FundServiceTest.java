package org.btg.domain.services;

import org.btg.application.dto.FundCancelRequest;
import org.btg.application.dto.FundSubscribeRequest;
import org.btg.domain.exceptions.InsufficientBalanceException;
import org.btg.domain.models.Fund;
import org.btg.domain.models.Transaction;
import org.btg.domain.models.User;
import org.btg.domain.ports.out.FundRepository;
import org.btg.domain.ports.out.NotificationPort;
import org.btg.domain.ports.out.TransactionRepository;
import org.btg.domain.ports.out.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FundServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private FundRepository fundRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private NotificationPort notificationPort;

    @InjectMocks
    private FundService fundService;

    private User testUser;
    private Fund testFund;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id("u1")
                .name("Carlos")
                .balance(new BigDecimal("500000"))
                .notificationPreference(User.NotificationPreference.EMAIL)
                .build();

        testFund = Fund.builder()
                .id("f1")
                .name("FPV_BTG_PACTUAL_RECAUDADORA")
                .minimumAmount(new BigDecimal("75000"))
                .build();
    }

    @Test
    void shouldSubscribeSuccessfully() {
        FundSubscribeRequest request = new FundSubscribeRequest();
        request.setUserId("u1");
        request.setFundId("f1");
        request.setAmount(new BigDecimal("100000"));

        when(userRepository.findById("u1")).thenReturn(Optional.of(testUser));
        when(fundRepository.findById("f1")).thenReturn(Optional.of(testFund));

        String transactionId = fundService.subscribe(request);

        assertNotNull(transactionId);
        assertEquals(new BigDecimal("400000"), testUser.getBalance());
        verify(userRepository, times(1)).save(testUser);
        verify(transactionRepository, times(1)).save(any(Transaction.class));
        verify(notificationPort, times(1)).sendEmail(eq("u1"), anyString());
    }

    @Test
    void shouldThrowInsufficientBalanceExceptionWhenBalanceIsLow() {
        FundSubscribeRequest request = new FundSubscribeRequest();
        request.setUserId("u1");
        request.setFundId("f1");
        request.setAmount(new BigDecimal("600000"));

        when(userRepository.findById("u1")).thenReturn(Optional.of(testUser));
        when(fundRepository.findById("f1")).thenReturn(Optional.of(testFund));

        InsufficientBalanceException exception = assertThrows(InsufficientBalanceException.class, () -> {
            fundService.subscribe(request);
        });

        assertEquals("No tiene saldo disponible para vincularse al fondo FPV_BTG_PACTUAL_RECAUDADORA", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
        verify(transactionRepository, never()).save(any(Transaction.class));
    }

    @Test
    void shouldCancelSubscriptionSuccessfully() {
        FundCancelRequest request = new FundCancelRequest();
        request.setUserId("u1");
        request.setFundId("f1");

        testUser.setBalance(new BigDecimal("400000"));

        Transaction openTransaction = Transaction.builder()
                .id("t1")
                .userId("u1")
                .fundId("f1")
                .type(Transaction.TransactionType.OPEN)
                .amount(new BigDecimal("100000"))
                .date(LocalDateTime.now())
                .build();

        when(userRepository.findById("u1")).thenReturn(Optional.of(testUser));
        when(fundRepository.findById("f1")).thenReturn(Optional.of(testFund));
        when(transactionRepository.findTopByUserIdAndFundIdAndTypeOrderByDateDesc("u1", "f1", Transaction.TransactionType.OPEN))
                .thenReturn(Optional.of(openTransaction));

        String transactionId = fundService.cancel(request);

        assertNotNull(transactionId);
        assertEquals(new BigDecimal("500000"), testUser.getBalance());
        verify(userRepository, times(1)).save(testUser);
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }
}
