package org.example.jdbcapi.controller;

import org.example.jdbcapi.model.OrderUpdate;
import org.example.jdbcapi.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<?> getOrder(){


        return ResponseEntity.ok(orderService.GetOrders());
    }

    @PostMapping
    public ResponseEntity<?> saveOrder(@RequestBody OrderUpdate orderUpdate){


        return ResponseEntity.ok(orderService.saveOrder(orderUpdate.getSource(), orderUpdate.getId()));
    }
}
