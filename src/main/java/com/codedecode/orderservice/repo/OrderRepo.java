package com.codedecode.orderservice.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.codedecode.orderservice.entity.Order;

@Repository
public interface OrderRepo extends MongoRepository<Order, Integer> {

}
