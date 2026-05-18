package com.Ecommerce.App.kafka;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentDoneEvent {
    private Long   orderId;
    private String status;
    private String transactionId;
}