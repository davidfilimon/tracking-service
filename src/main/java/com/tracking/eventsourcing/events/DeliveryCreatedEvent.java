package com.tracking.eventsourcing.events;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DeliveryCreatedEvent {
    private String deliveryId;
    private String recipientAddress;
    private long timestamp;
}