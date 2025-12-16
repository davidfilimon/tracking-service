package com.logistics.command.domain;

public enum DeliveryStatus {
    REQUESTED,
    SCHEDULED,
    IN_TRANSIT,
    DELIVERED,
    FAILED,
    CANCELED_COMPENSATED
}