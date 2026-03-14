package org.btg.domain.services;

import org.btg.application.dto.FundCancelRequest;
import org.btg.application.dto.FundSubscribeRequest;
import org.btg.application.usecases.FundUseCase;
import org.btg.domain.exceptions.FundNotFoundException;
import org.btg.domain.exceptions.InsufficientBalanceException;
import org.btg.domain.exceptions.SubscriptionNotFoundException;
import org.btg.domain.models.Fund;
import org.btg.domain.models.Transaction;
import org.btg.domain.models.User;
import org.btg.domain.ports.out.FundRepository;
import org.btg.domain.ports.out.NotificationPort;
import org.btg.domain.ports.out.TransactionRepository;
import org.btg.domain.ports.out.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class FundService implements FundUseCase {

    private final UserRepository userRepository;
    private final FundRepository fundRepository;
    private final TransactionRepository transactionRepository;
    private final NotificationPort notificationPort;

    public FundService(UserRepository userRepository,
                       FundRepository fundRepository,
                       TransactionRepository transactionRepository,
                       NotificationPort notificationPort) {
        this.userRepository = userRepository;
        this.fundRepository = fundRepository;
        this.transactionRepository = transactionRepository;
        this.notificationPort = notificationPort;
    }

    @Override
    public String subscribe(FundSubscribeRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Fund fund = fundRepository.findById(request.getFundId())
                .orElseThrow(() -> new FundNotFoundException("Fund not found"));

        if (request.getAmount().compareTo(fund.getMinimumAmount()) < 0) {
            throw new IllegalArgumentException("Amount must be greater than or equal to the minimum amount of " + fund.getMinimumAmount());
        }

        if (user.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("No tiene saldo disponible para vincularse al fondo " + fund.getName());
        }

        user.deductBalance(request.getAmount());
        userRepository.save(user);

        Transaction transaction = Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId(user.getId())
                .fundId(fund.getId())
                .type(Transaction.TransactionType.OPEN)
                .amount(request.getAmount())
                .date(LocalDateTime.now())
                .build();
        
        transactionRepository.save(transaction);

        String message = "Te has suscrito exitosamente al fondo " + fund.getName();
        if (User.NotificationPreference.EMAIL.equals(user.getNotificationPreference())) {
            notificationPort.sendEmail(user.getId(), message);
        } else if (User.NotificationPreference.SMS.equals(user.getNotificationPreference())) {
            notificationPort.sendSms(user.getId(), message);
        }

        return transaction.getId();
    }

    @Override
    public String cancel(FundCancelRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Fund fund = fundRepository.findById(request.getFundId())
                .orElseThrow(() -> new FundNotFoundException("Fund not found"));

        Transaction lastSubscription = transactionRepository.findTopByUserIdAndFundIdAndTypeOrderByDateDesc(
                user.getId(), fund.getId(), Transaction.TransactionType.OPEN)
                .orElseThrow(() -> new SubscriptionNotFoundException("No active subscription found for this fund"));

        user.addBalance(lastSubscription.getAmount());
        userRepository.save(user);

        Transaction cancelTransaction = Transaction.builder()
                .id(UUID.randomUUID().toString())
                .userId(user.getId())
                .fundId(fund.getId())
                .type(Transaction.TransactionType.CANCEL)
                .amount(lastSubscription.getAmount())
                .date(LocalDateTime.now())
                .build();

        transactionRepository.save(cancelTransaction);

        return cancelTransaction.getId();
    }
}
