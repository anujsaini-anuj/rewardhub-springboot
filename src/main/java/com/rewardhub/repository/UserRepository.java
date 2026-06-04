package com.rewardhub.repository;

import com.rewardhub.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity>
    findByExternalUserId(String externalUserId);

    boolean existsByExternalUserId(String externalUserId);

    boolean existsByXoxodayUserId(String xoxodayUserId);
}

