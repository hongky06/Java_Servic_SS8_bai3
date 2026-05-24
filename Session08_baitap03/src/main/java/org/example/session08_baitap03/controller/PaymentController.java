package org.example.session08_baitap03.controller;

import jakarta.validation.Valid;
import org.example.session08_baitap03.model.dto.PaymentRequestDTO;
import org.example.session08_baitap03.model.dto.RefundRequestDTO;
import org.example.session08_baitap03.model.entity.Transaction;
import org.example.session08_baitap03.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<Transaction> payDomestic(@Valid @RequestBody PaymentRequestDTO dto) {
        return ResponseEntity.ok(paymentService.processDomesticPayment(dto.getAmount(), dto.getCurrency()));
    }

    @PostMapping("/international")
    public ResponseEntity<Transaction> payInternational(@Valid @RequestBody PaymentRequestDTO dto) {
        return ResponseEntity.ok(paymentService.processInternationalPayment(dto.getAmount(), dto.getCurrency()));
    }

    @PostMapping("/refund")
    public ResponseEntity<Transaction> refund(@Valid @RequestBody RefundRequestDTO dto) {
        return ResponseEntity.ok(paymentService.processRefund(dto.getTransactionCode(), dto.getAmount()));
    }
}