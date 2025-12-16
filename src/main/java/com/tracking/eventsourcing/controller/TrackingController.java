package com.tracking.eventsourcing.controller;

import com.tracking.eventsourcing.domain.TrackingAggregate;
import com.tracking.eventsourcing.eventstore.StoredEvent;
import com.tracking.eventsourcing.eventstore.StoredEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tracking")
@RequiredArgsConstructor
public class TrackingController {

    private final StoredEventRepository repository;

    @GetMapping("/{deliveryId}/reconstruct")
    public ResponseEntity<TrackingAggregate> reconstructState(@PathVariable String deliveryId) {
        List<StoredEvent> history = repository.findAllByAggregateIdOrderByVersionAsc(deliveryId);

        return TrackingAggregate.loadFromHistory(history)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{deliveryId}/history")
    public List<StoredEvent> getHistory(@PathVariable String deliveryId) {
        return repository.findAllByAggregateIdOrderByVersionAsc(deliveryId);
    }
}