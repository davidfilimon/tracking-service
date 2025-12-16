package com.tracking.eventsourcing.domain;

import com.tracking.eventsourcing.eventstore.StoredEvent;
import lombok.Data;
import java.util.List;
import java.util.Optional;

@Data
public class TrackingAggregate {
    private String deliveryId;
    private String currentStatus;
    private int version;

    public TrackingAggregate() {}

    public static Optional<TrackingAggregate> loadFromHistory(List<StoredEvent> history) {
        if (history.isEmpty()) {
            return Optional.empty();
        }

        TrackingAggregate aggregate = new TrackingAggregate();
        for (StoredEvent event : history) {
            aggregate.applyEvent(event);
        }
        return Optional.of(aggregate);
    }

    private void applyEvent(StoredEvent event) {
        this.deliveryId = event.getAggregateId();
        this.version = event.getVersion();

        if (event.getEventType().equals("DeliveryCreatedEvent")) {
            this.currentStatus = "Requested";
        } else if (event.getEventType().equals("LocationUpdatedEvent")) {
            this.currentStatus = "In Transit (Version " + event.getVersion() + ")";
        }
    }
}