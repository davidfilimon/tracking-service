package com.logistics.command.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "deliveries")
@Data // Lombok: Getters, Setters, toString, equals, hashCode
public class DeliveryEntity {

    @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    private String recipientAddress;


    public DeliveryEntity() {
        this.status = DeliveryStatus.REQUESTED;
    }

    public DeliveryEntity(String id, String address) {
        this.id = id;
        this.recipientAddress = address;
        this.status = DeliveryStatus.REQUESTED;
    }
}