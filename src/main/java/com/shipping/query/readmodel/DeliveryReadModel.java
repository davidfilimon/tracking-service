package com.shipping.query.readmodel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "delivery_statuses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryReadModel {

    @Id
    private String deliveryId;

    private String recipientAddress;
    private String currentStatus;
    private long lastUpdated;

    public DeliveryReadModel(String id) {
        this.deliveryId = id;
        this.currentStatus = "UNKNOWN";
        this.lastUpdated = System.currentTimeMillis();
    }
}