package com.shervin.pss.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shervin.pss.entity.OrderItemEntity;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Long> {

    List<OrderItemEntity> findByOrderId(Long orderId);

    List<OrderItemEntity> findByProductId(int productId);
}
