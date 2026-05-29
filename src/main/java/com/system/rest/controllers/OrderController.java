package com.system.rest.controllers;

import com.system.rest.entities.Order;
import com.system.rest.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @GetMapping("/allOrders")
    public ResponseEntity getAllOrdersWithDetails(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }
    @GetMapping("/order")
    public ResponseEntity getOrder(@RequestParam Long id) throws Throwable {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }
    @PostMapping("/delete")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public void delete(@RequestBody Order order){
        orderService.delete(order);
    }
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS')")
    public Order create(@RequestBody Order order){
        return orderService.create(order);
    }
    @PostMapping("/update")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'WAITRESS', 'COOK')")
    public ResponseEntity update(@RequestBody Order order){
        return ResponseEntity.ok(orderService.update(order));
    }
}
