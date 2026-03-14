package org.btg.adapter.rest;

import jakarta.validation.Valid;
import org.btg.application.dto.FundCancelRequest;
import org.btg.application.dto.FundSubscribeRequest;
import org.btg.application.usecases.FundUseCase;
import org.btg.domain.models.Fund;
import org.btg.domain.ports.out.FundRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funds")
@CrossOrigin("*")
public class FundController {

    private final FundUseCase fundUseCase;
    private final FundRepository fundRepository; // Quick injection for GET /funds

    public FundController(FundUseCase fundUseCase, FundRepository fundRepository) {
        this.fundUseCase = fundUseCase;
        this.fundRepository = fundRepository;
    }

    @GetMapping
    public ResponseEntity<List<Fund>> getAllFunds() {
        return ResponseEntity.ok(fundRepository.findAll());
    }

    @PostMapping("/subscribe")
    public ResponseEntity<String> subscribe(@Valid @RequestBody FundSubscribeRequest request) {
        String transactionId = fundUseCase.subscribe(request);
        return ResponseEntity.ok(transactionId);
    }

    @PostMapping("/cancel")
    public ResponseEntity<String> cancel(@Valid @RequestBody FundCancelRequest request) {
        String transactionId = fundUseCase.cancel(request);
        return ResponseEntity.ok(transactionId);
    }
}
