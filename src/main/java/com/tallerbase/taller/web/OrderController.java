package com.tallerbase.taller.web;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tallerbase.taller.customer.domain.CustomerId;
import com.tallerbase.taller.order.application.dto.CreateOrderRequest;
import com.tallerbase.taller.order.application.dto.OrderResponse;
import com.tallerbase.taller.order.domain.Order;
import com.tallerbase.taller.order.domain.OrderId;
import com.tallerbase.taller.order.domain.OrderRepository;
import com.tallerbase.taller.order.domain.OrderItem;
import com.tallerbase.taller.product.domain.ProductId;
import com.tallerbase.taller.product.domain.Money;

import java.math.BigDecimal;

@RestController
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @PostMapping("/addorder")
    public String addOrder(@RequestBody CreateOrderRequest request) {
        try {
            CustomerId customerId = CustomerId.of(request.getCustomerId());
            Order order = Order.create(customerId);
            
            for (CreateOrderRequest.OrderItemRequest itemReq : request.getItems()) {
                ProductId productId = ProductId.of(itemReq.getProductId());
                Money price = Money.usd(BigDecimal.valueOf(10.0));
                OrderItem item = new OrderItem(productId, itemReq.getProductName(), price, itemReq.getQuantity());
                order.addItem(item);
            }
            
            order.confirm();
            orderRepository.save(order);
            return "Order saved successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    @GetMapping("/allorders")
    public List<OrderResponse> allOrders() {
        return orderRepository.findAll().stream()
                .map(OrderResponse::from)
                .collect(Collectors.toList());
    }

    @GetMapping("/findorder/{id}")
    public OrderResponse findOrder(@PathVariable String id) {
        Order order = orderRepository.findById(OrderId.of(id))
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return OrderResponse.from(order);
    }

    @DeleteMapping("/deleteorder/{id}")
    public String deleteOrder(@PathVariable String id) {
        orderRepository.delete(OrderId.of(id));
        return "Order deleted successfully!";
    }
}