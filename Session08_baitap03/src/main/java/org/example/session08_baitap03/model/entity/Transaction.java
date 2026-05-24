package org.example.session08_baitap03.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "transactions")
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionCode;
    private Double amount;
    private String currency;
    private String type; // DOMESTIC, INTERNATIONAL, REFUND
}