package com.tracking.eventsourcing.eventstore;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

@Entity
@Table(name = "event_store")
@Data
@NoArgsConstructor
public class StoredEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String aggregateId;
    private String eventType;

    @Column(columnDefinition = "TEXT")
    private String eventData;

    private long timestamp;
    private int version;

    public StoredEvent(String aggregateId, String eventType, String eventData, int version) {
        this.aggregateId = aggregateId;
        this.eventType = eventType;
        this.eventData = eventData;
        this.timestamp = System.currentTimeMillis();
        this.version = version;
    }
}