package com.shervin.pss.controller;

import com.shervin.pss.payload.Order;
import com.shervin.pss.service.OrderService;
import com.shervin.pss.entity.OrderEntity;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Order order) {

        OrderEntity savedOrder = orderService.saveOrder(order);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                java.util.Map.of(
                        "orderId", savedOrder.getId(),
                        "message", "Order successfully saved"
                )
        );
    }
}
