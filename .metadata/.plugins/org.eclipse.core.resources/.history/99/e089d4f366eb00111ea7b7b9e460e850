
package com.bytevault.order.service;

import com.bytevault.order.entity.Order;
import com.bytevault.order.repository.OrderRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductClient productClient;

    @InjectMocks
    private OrderService orderService;

    @Test
    void cancelPendingOrderSuccessfully() {

        Order order = new Order();
        order.setId(3L);
        order.setUserId(1L);
        order.setProductId(3L);
        order.setStatus("PENDING");

        when(orderRepository.findById(3L))
                .thenReturn(Optional.of(order));

        when(orderRepository.save(any(Order.class)))
                .thenReturn(order);

        Order result = orderService.cancelOrder(3L);

        assertEquals("CANCELLED", result.getStatus());

        verify(orderRepository).findById(3L);
        verify(orderRepository).save(order);
    }

    @Test
    void cancelCompletedOrderThrowsException() {

        Order order = new Order();
        order.setId(4L);
        order.setStatus("COMPLETED");

        when(orderRepository.findById(4L))
                .thenReturn(Optional.of(order));

        assertThrows(
                IllegalStateException.class,
                () -> orderService.cancelOrder(4L)
        );

        verify(orderRepository, never()).save(any(Order.class));
    }

    @Test
    void cancelNonExistingOrderThrowsException() {

        when(orderRepository.findById(99L))
                .thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> orderService.cancelOrder(99L)
        );

        assertEquals("Order not found", exception.getMessage());

        verify(orderRepository, never()).save(any(Order.class));
    }
}
