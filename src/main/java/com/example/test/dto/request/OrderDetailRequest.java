package com.example.test.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderDetailRequest {

    private Long product;
    private int quantity;
    private int totalPrice;
    private int unitPrice;
}
