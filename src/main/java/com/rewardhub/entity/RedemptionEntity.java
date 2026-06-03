package com.rewardhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.rewardhub.enums.RedemptionStatus;

@Entity
@Table(name = "redemptions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RedemptionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "redemption_id", unique = true)
    private String redemptionId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    private String productId;

    @Column(name = "idempotency_key", unique = true)
    private String idempotencyKey;

    private Long pointsRedeemed;

    @Enumerated(EnumType.STRING)
    private RedemptionStatus status;

    private String xoxodayOrderId;
    private String voucherCode;
    private String voucherUrl;
    private String errorMessage;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
