package com.shervin.pss.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shervin.pss.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Integer> {
}
