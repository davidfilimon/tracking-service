package com.shipping.query.controller;

import com.shipping.query.readmodel.DeliveryReadModel;
import com.shipping.query.repository.DeliveryReadModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/query/deliveries")
@RequiredArgsConstructor
public class DeliveryQueryController {

    private final DeliveryReadModelRepository repository;

    @GetMapping("/{id}/status")
    public ResponseEntity<DeliveryReadModel> getDeliveryStatus(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}