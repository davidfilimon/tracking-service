package com.logistics.command.controller;

import com.logistics.command.domain.DeliveryEntity;
import com.logistics.command.events.DeliveryCreatedEvent;
import com.logistics.command.repository.DeliveryCommandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/command/deliveries")
@RequiredArgsConstructor
public class DeliveryCommandController {

    private final DeliveryCommandRepository repository;
    private final StreamBridge streamBridge;

    @PostMapping
    public ResponseEntity<String> createDelivery(@RequestBody String recipientAddress) {
        String deliveryId = UUID.randomUUID().toString();

        DeliveryEntity entity = new DeliveryEntity(deliveryId, recipientAddress);
        repository.save(entity);

        DeliveryCreatedEvent event = new DeliveryCreatedEvent(deliveryId, recipientAddress, System.currentTimeMillis());

        streamBridge.send("delivery-out", event);

        return new ResponseEntity<>(deliveryId, HttpStatus.CREATED);
    }

}