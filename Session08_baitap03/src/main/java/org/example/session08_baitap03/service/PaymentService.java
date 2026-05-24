package org.example.session08_baitap03.service;

import lombok.RequiredArgsConstructor;
import org.example.session08_baitap03.annotation.RequireManagerApproval;
import org.example.session08_baitap03.annotation.RequireOtp;
import org.example.session08_baitap03.model.entity.Transaction;
import org.example.session08_baitap03.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(Double amount, String currency) {
        Transaction tx = new Transaction();
        tx.setTransactionCode("DOM" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        tx.setAmount(amount);
        tx.setCurrency(currency);
        tx.setType("DOMESTIC");
        return transactionRepository.save(tx);
    }

    @RequireOtp
    public Transaction processInternationalPayment(Double amount, String currency) {
        Transaction tx = new Transaction();
        tx.setTransactionCode("INT" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        tx.setAmount(amount);
        tx.setCurrency(currency);
        tx.setType("INTERNATIONAL");
        return transactionRepository.save(tx);
    }

    @RequireManagerApproval // Bảo mật bằng Annotation
    public Transaction processRefund(String transactionCode, Double amount) {
        Transaction tx = new Transaction();
        tx.setTransactionCode(transactionCode);
        tx.setAmount(amount);
        tx.setCurrency("USD");
        tx.setType("REFUND");
        return transactionRepository.save(tx);
    }
}