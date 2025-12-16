package com.logistics.command.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryCreatedEvent {
    private String deliveryId;
    private String recipientAddress;
    private long timestamp = System.currentTimeMillis();
}