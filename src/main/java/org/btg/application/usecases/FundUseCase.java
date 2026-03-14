package org.btg.application.usecases;

import org.btg.application.dto.FundCancelRequest;
import org.btg.application.dto.FundSubscribeRequest;

public interface FundUseCase {
    String subscribe(FundSubscribeRequest request);
    String cancel(FundCancelRequest request);
}
