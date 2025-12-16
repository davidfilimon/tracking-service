package com.shipping.query.repository;

import com.shipping.query.readmodel.DeliveryReadModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeliveryReadModelRepository extends MongoRepository<DeliveryReadModel, String> {
}