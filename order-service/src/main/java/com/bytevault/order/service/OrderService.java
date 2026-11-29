
package com.bytevault.order.service;

import com.bytevault.order.entity.Order;
import com.bytevault.order.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public OrderService(
            OrderRepository orderRepository,
            ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order createOrder(Order order) {
        var product = productClient.getProduct(order.getProductId());

        if (product == null || product.getPrice() == null) {
            throw new IllegalArgumentException("Product not found");
        }

        order.setId(null);
        order.setAmount(product.getPrice());
        order.setStatus("PENDING");

        return orderRepository.save(order);
    }

    // Cancel Order
    public Order cancelOrder(Long id) {
        Order order = getOrder(id);

        if (!"PENDING".equals(order.getStatus())) {
            throw new IllegalStateException(
                "Only PENDING orders can be cancelled"
            );
        }

        order.setStatus("CANCELLED");
        return orderRepository.save(order);
    }

    // Update Order Status
    public Order updateOrderStatus(Long id, String status) {
        Order order = getOrder(id);

        List<String> allowedStatuses = List.of(
            "PENDING",
            "PROCESSING",
            "COMPLETED",
            "CANCELLED",
            "REFUNDED"
        );

        String newStatus = status.toUpperCase();

        if (!allowedStatuses.contains(newStatus)) {
            throw new IllegalArgumentException("Invalid order status");
        }

        order.setStatus(newStatus);
        return orderRepository.save(order);
    }

    private Order getOrder(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Order not found")
            );
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new IllegalArgumentException("Order not found");
        }

        orderRepository.deleteById(id);
    }
}
