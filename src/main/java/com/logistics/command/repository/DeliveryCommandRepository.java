package com.logistics.command.repository;

import com.logistics.command.domain.DeliveryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryCommandRepository extends JpaRepository<DeliveryEntity, String> {
}