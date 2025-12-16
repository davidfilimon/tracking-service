package com.shipping.query.listener;

import com.shipping.query.events.DeliveryCreatedEvent;
import com.shipping.query.readmodel.DeliveryReadModel;
import com.shipping.query.repository.DeliveryReadModelRepository;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DeliveryEventListener {

    private final DeliveryReadModelRepository repository;
    private final MongoTemplate mongoTemplate;

    public DeliveryEventListener(DeliveryReadModelRepository repository, MongoTemplate mongoTemplate) {
        this.repository = repository;
        this.mongoTemplate = mongoTemplate;
    }


    @KafkaListener(topics = "logistics-events", groupId = "shipping-query-group")
    public void handleDeliveryCreated(DeliveryCreatedEvent event) {
        try {
            System.out.println("MONGO-RECEIVE: Received DeliveryCreatedEvent for ID: " + event.getDeliveryId());

            DeliveryReadModel readModel = new DeliveryReadModel(event.getDeliveryId());
            readModel.setRecipientAddress(event.getRecipientAddress());
            readModel.setCurrentStatus("CREATED");
            readModel.setLastUpdated(event.getTimestamp());

            System.out.println("MONGO-DEBUG: Before save - deliveryId: " + readModel.getDeliveryId());

            DeliveryReadModel saved = repository.save(readModel);

            System.out.println("MONGO-DEBUG: After save - returned object: " + saved);
            System.out.println("MONGO-DEBUG: Checking if saved...");

            System.out.println("MONGO-DEBUG: Database name: " + mongoTemplate.getDb().getName());
            System.out.println("MONGO-DEBUG: Collection names: " + mongoTemplate.getDb().listCollectionNames());

            DeliveryReadModel found = repository.findById(event.getDeliveryId()).orElse(null);
            if (found != null) {
                System.out.println("✅ MONGO-SAVE: Verified in DB! ID: " + found.getDeliveryId());
            } else {
                System.err.println("❌ MONGO-ERROR: Save returned success but document not found in DB!");
            }

        } catch (Exception e) {
            System.err.println("❌ ERROR processing event: " + e.getClass().getName());
            System.err.println("❌ Message: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}