package org.btg.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FundSubscribeRequest {
    @NotBlank(message = "User ID cannot be blank")
    private String userId;
    
    @NotBlank(message = "Fund ID cannot be blank")
    private String fundId;
    
    @NotNull(message = "Amount cannot be null")
    @DecimalMin(value = "0.0", inclusive = false, message = "Amount must be strictly positive")
    private BigDecimal amount;
}
