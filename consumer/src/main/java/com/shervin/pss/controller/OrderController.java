package com.shervin.pss.controller;

import com.shervin.pss.payload.Order;
import com.shervin.pss.service.OrderService;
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
    public ResponseEntity<String> createOrder(@RequestBody Order order) {
        orderService.saveOrder(order);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Order successfully saved");
    }
}
