package com.rewardhub.repository;

import com.rewardhub.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    List<TransactionEntity>
    findByUserId(Long userId);

    Optional<TransactionEntity> findByReferenceId(String referenceId);

    Optional<TransactionEntity> findByIdempotencyKey(String idempotencyKey);

    boolean existsByReferenceId(String referenceId);

    boolean existsByIdempotencyKey(String idempotencyKey);
}
