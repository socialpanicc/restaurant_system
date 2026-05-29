package com.system.rest.services;

import com.system.rest.entities.Order;
import com.system.rest.entities.dto.OrderDto;
import com.system.rest.entities.dto.OrderItem;
import com.system.rest.repositories.OrderItemRepository;
import com.system.rest.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public OrderDto getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Заказ не найден"));
        return convertToDto(order);
    }

    private OrderDto convertToDto(Order order) {
        OrderDto dto = new OrderDto(
                order.getId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getTableNumber(),
                order.getRequests(),
                order.getCreatedAt(),
                order.getUser() != null ? order.getUser().getUserName() : null,
                order.getUser() != null ? order.getUser().getRole() : null,
                order.getRestaraunt() != null ? order.getRestaraunt().getName() : null ,
                order.getRestarauntId()// ← должно быть getName()
        );

        return dto;
    }
    public void delete(Order order){
        List<OrderItem> orderItems = orderItemRepository.findByOrderId(order.getId());
        orderRepository.delete(order);
    }
    public Order create(Order order){
        return orderRepository.save(order);
    }
    public Order update(Order order){
        Order currentOrder = orderRepository.findById(order.getId()).orElseThrow(()->new RuntimeException("Заказ не найден"));
        order.setId(currentOrder.getId());
        return orderRepository.save(order);
    }
}
