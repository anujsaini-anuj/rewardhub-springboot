package com.rewardhub.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "external_user_id", unique = true)
    private String externalUserId;

    @Column(name = "xoxoday_user_id", unique = true)
    private String xoxodayUserId;

    @Column(name = "points_balance")
    private Long pointsBalance;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "user")
    private List<TransactionEntity>transactions;

    @OneToMany(mappedBy = "user")
    private List<RedemptionEntity>redemptions;
}
