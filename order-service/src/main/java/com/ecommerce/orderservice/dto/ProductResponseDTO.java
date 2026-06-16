package com.ecommerce.orderservice.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductResponseDTO {

    private Long id;
    private String name;
    private BigDecimal sellPrice;   // chỉ 3 trường này được public
}