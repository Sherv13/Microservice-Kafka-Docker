package com.shervin.pss.payload;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class Order {
    private int id;
    private String customerName;
    private List<Item> items;
    private BigDecimal totalAmount;
    private long orderTimestamp;
}
