package com.shervin.pss.payload;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Item {
    private int productId;
    private String itemName;
    private int quantity;
    private BigDecimal unitPrice;
    private String uom;
}
