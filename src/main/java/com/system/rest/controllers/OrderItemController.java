package com.system.rest.controllers;

import com.system.rest.entities.dto.OrderItem;
import com.system.rest.entities.dto.OrderItemDto;
import com.system.rest.services.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orderitems")
public class OrderItemController {
    @Autowired
    private OrderItemService orderItemService;
    @GetMapping("/forOrder")
    public ResponseEntity getAllForOrder(@RequestParam Long id){
        return ResponseEntity.ok(orderItemService.getItemsByOrderId(id));
    }
    @PostMapping("/deleteAll")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS')")
    public void deleteAllForOrder(@RequestParam Long id){
        List<OrderItem> orderItems = orderItemService.getAllForDeleting(id);
        for (int i = 0; i < orderItems.size(); i++) {
            orderItemService.delete(orderItems.get(i));
        }
    }
    @PostMapping("delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS')")
    public void delete(@RequestBody OrderItem orderItem){
        orderItemService.delete(orderItem);
    }
    @PostMapping("/update")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS')")
    public OrderItemDto update(@RequestBody OrderItem orderItem){
        return orderItemService.updateItem(orderItem);
    }
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS')")
    public ResponseEntity create(@RequestBody OrderItem orderItem){return ResponseEntity.ok(orderItemService.createItem(orderItem));}
}
