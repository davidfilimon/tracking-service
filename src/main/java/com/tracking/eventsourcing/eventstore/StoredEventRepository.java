package com.tracking.eventsourcing.eventstore;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoredEventRepository extends JpaRepository<StoredEvent, Long> {

    // Metoda cheie pentru Event Sourcing: Reconstruiește starea!
    List<StoredEvent> findAllByAggregateIdOrderByVersionAsc(String aggregateId);
}