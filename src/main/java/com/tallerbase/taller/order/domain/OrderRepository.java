package com.tallerbase.taller.order.domain;

import com.tallerbase.taller.customer.domain.CustomerId;
import java.util.Optional;
import java.util.List;

public interface OrderRepository {
    Order save(Order order);

    Optional<Order> findById(OrderId id);

    List<Order> findByCustomerId(CustomerId customerId);

    List<Order> findAll();

    void delete(OrderId id);

}
