package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.dto.OrderRequest;
import com.ecommerce.orderservice.dto.OrderResponse;

import java.util.List;

public interface OrderService {

    String healthCheck();

    List<OrderResponse> getAllOrders();

    OrderResponse getOrderById(Long id);

    OrderResponse getOrderByCode(String orderCode);

    OrderResponse createOrder(OrderRequest request);

    OrderResponse updateOrderStatus(Long id, String status);

    void deleteOrder(Long id);
}
