package org.btg.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FundCancelRequest {
    @NotBlank(message = "User ID cannot be blank")
    private String userId;
    
    @NotBlank(message = "Fund ID cannot be blank")
    private String fundId;
}
