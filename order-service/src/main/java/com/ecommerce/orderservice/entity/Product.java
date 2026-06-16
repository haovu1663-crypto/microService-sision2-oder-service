package com.ecommerce.orderservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false)
    private BigDecimal importPrice;   // nhạy cảm - KHÔNG trả ra ngoài

    @Column(nullable = false)
    private BigDecimal sellPrice;

    @Column(nullable = false)
    private Integer stockQuantity;    // nhạy cảm - KHÔNG trả ra ngoài
}