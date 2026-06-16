package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.dto.ProductResponseDTO;
import java.util.List;

public interface ProductService {
    List<ProductResponseDTO> getAllProducts();
    ProductResponseDTO getProductById(Long id);
}