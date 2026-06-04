package com.rewardhub.repository;

import com.rewardhub.entity.RedemptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository extends JpaRepository<RedemptionEntity, Long> {

    List<RedemptionEntity>
    findByUserId(Long userId);

    Optional<RedemptionEntity> findByRedemptionId(String redemptionId);

    Optional<RedemptionEntity> findByIdempotencyKey(String idempotencyKey);

    boolean existsByRedemptionId(String redemptionId);

    boolean existsByIdempotencyKey(String idempotencyKey);
}


