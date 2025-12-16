package com.tracking.eventsourcing.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tracking.eventsourcing.eventstore.StoredEvent;
import com.tracking.eventsourcing.eventstore.StoredEventRepository;
import com.tracking.eventsourcing.events.DeliveryCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener; // NOU: Folosim Spring Kafka Nativ
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
@Slf4j
public class TrackingEventListener {

    private final StoredEventRepository repository;
    private final ObjectMapper objectMapper;


    @KafkaListener(
            topics = "${spring.cloud.stream.bindings.deliveryIn.destination}", // logistics-events
            groupId = "${spring.kafka.consumer.group-id}" // tracking-group (setare din YAML)
    )
    @Transactional
    public void handleDeliveryCreated(DeliveryCreatedEvent event) {
        log.info("DEBUG-RECEIVE: Received DeliveryCreatedEvent for ID: {}", event.getDeliveryId());
        storeEvent(event.getDeliveryId(), event, 1);
    }

    @Transactional
    private void storeEvent(String deliveryId, Object event, int version) {
        String eventType = event.getClass().getSimpleName();

        try {
            String eventData = objectMapper.writeValueAsString(event);

            StoredEvent storedEvent = new StoredEvent(
                    deliveryId,
                    eventType,
                    eventData,
                    version
            );

            log.info("DEBUG-JPA: Attempting repository.save() for ID: {}", deliveryId);
            repository.save(storedEvent);

            log.info("SUCCESS-FINAL: Event Stored successfully in DB for ID {}", deliveryId);
        } catch (Exception e) {
            log.error("FATAL ERROR: Failed to process event {} for ID {}. Triggering ROLLBACK.",
                    eventType, deliveryId, e);

            throw new RuntimeException("Transaction failed for " + eventType, e);
        }
    }
}