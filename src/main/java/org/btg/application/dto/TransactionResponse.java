package org.btg.application.dto;

import lombok.Builder;
import lombok.Data;
import org.btg.domain.models.Transaction.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {
    private String id;
    private String userId;
    private String fundId;
    private TransactionType type;
    private BigDecimal amount;
    private LocalDateTime date;
}
