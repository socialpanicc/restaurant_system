package com.system.rest.services;

import com.system.rest.entities.dto.OrderItem;
import com.system.rest.entities.dto.OrderItemDto;
import com.system.rest.repositories.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.OrderUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderItemService {
    @Autowired
    private OrderItemRepository orderItemRepository;
    public List<OrderItemDto> getItemsByOrderId(Long orderId) {
        return orderItemRepository.findByOrderId(orderId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    // Получить одну позицию по ID
    public OrderItemDto getItemById(Long id) {
        OrderItem item = orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Позиция заказа не найдена"));
        return convertToDto(item);
    }

    // Конвертация в DTO
    private OrderItemDto convertToDto(OrderItem item) {
        return new OrderItemDto(
                item.getId(),
                item.getDish().getDescription(),    // предполагаю, что в OrderItem есть это поле
                item.getOrderId(),
                item.getQuantity(),
                item.getNotes(),
                item.getDish().getPrice()
        );
    }

    // Создать новую позицию
    public OrderItem createItem(OrderItem item) {
        return orderItemRepository.save(item);
    }

    // Обновить позицию
    public OrderItemDto updateItem(OrderItem item) {
        OrderItem existing = orderItemRepository.findById(item.getId())
                .orElseThrow(() -> new RuntimeException("Позиция не найдена"));

        existing.setQuantity(item.getQuantity());
        existing.setNotes(item.getNotes());
        existing.setDish(item.getDish()); // если нужно обновлять

        OrderItem updated = orderItemRepository.save(existing);
        return convertToDto(updated);
    }

    // Удалить позицию
    public void delete(OrderItem orderItem) {
        orderItemRepository.delete(orderItem);
    }

    // Удалить все позиции заказа
    public void deleteAllByOrderId(Long orderId) {
        List<OrderItem> items = orderItemRepository.findByOrderId(orderId);
        orderItemRepository.deleteAll(items);
    }
    public List<OrderItem> getAllForDeleting(Long id){
        return orderItemRepository.findByOrderId(id);
    }

}
