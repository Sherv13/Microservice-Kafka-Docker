package com.shervin.pss.service;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

import com.shervin.pss.entity.OrderEntity;
import com.shervin.pss.entity.OrderItemEntity;
import com.shervin.pss.payload.Order;
import com.shervin.pss.repository.OrderRepository;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    @Transactional
    public void saveOrder(Order order) {

        OrderEntity orderEntity = OrderEntity.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .totalAmount(order.getTotalAmount()) // BigDecimal → BigDecimal
                .orderTimestamp(order.getOrderTimestamp())
                .build();

        var items = order.getItems().stream()
                .map(item -> OrderItemEntity.builder()
                        .productId(item.getProductId())
                        .itemName(item.getItemName())
                        .quantity(item.getQuantity())
                        .unitPrice(item.getUnitPrice()) // BigDecimal → BigDecimal
                        .uom(item.getUom())
                        .order(orderEntity)
                        .build())
                .collect(Collectors.toList());

        orderEntity.setItems(items);
        orderRepository.save(orderEntity);
    }
}
