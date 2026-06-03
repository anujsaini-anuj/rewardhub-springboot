package com.rewardhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.rewardhub.enums.TransactionStatus;

import com.rewardhub.enums.TransactionType;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
    
    @Column(name = "refrence_id", unique = true)
    private String referenceId;

    @Column(name = "idempotency_key", unique = true)
    private String idempotencyKey;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    private Long points;

     @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    @Column(name = "xoxoday_transaction_id")
    private String xoxodayTransactionId;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
