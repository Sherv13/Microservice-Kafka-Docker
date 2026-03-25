package com.shervin.pss.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

import com.shervin.pss.entity.OrderEntity;
import com.shervin.pss.entity.OrderItemEntity;
import com.shervin.pss.payload.Order;
import com.shervin.pss.repository.OrderItemRepository;
import com.shervin.pss.repository.OrderRepository;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    @Transactional
    public OrderEntity saveOrder(Order order) {
        OrderEntity orderEntity = OrderEntity.builder()
                .customerName(order.getCustomerName())
                .totalAmount(order.getTotalAmount())
                .orderTimestamp(order.getOrderTimestamp())
                .build();

        OrderEntity savedOrder = orderRepository.save(orderEntity);

        List<OrderItemEntity> items = order.getItems().stream()
                .map(item -> OrderItemEntity.builder()
                        .productId(item.getProductId())
                        .itemName(item.getItemName())
                        .quantity(item.getQuantity())
                        .unitPrice(item.getUnitPrice())
                        .uom(item.getUom())
                        .order(savedOrder)
                        .build())
                .collect(Collectors.toList());

        orderItemRepository.saveAll(items);

        savedOrder.setItems(items);

        return savedOrder;
    }
}
