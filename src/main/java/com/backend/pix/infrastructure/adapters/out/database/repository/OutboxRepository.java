package com.backend.pix.infrastructure.adapters.out.database.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.pix.infrastructure.adapters.out.database.entity.OutboxEventEntity;

@Repository
public interface OutboxRepository extends JpaRepository<OutboxEventEntity, UUID> {

}
