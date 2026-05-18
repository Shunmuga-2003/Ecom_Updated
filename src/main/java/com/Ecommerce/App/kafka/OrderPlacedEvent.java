package com.Ecommerce.App.kafka;

import com.Ecommerce.App.dto.OrderItemRequestDTO;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderPlacedEvent {
    private Long       orderId;
    private Long       userId;
    private String     phone;
    private BigDecimal totalAmount;
    private List<OrderItemRequestDTO> items;
}
