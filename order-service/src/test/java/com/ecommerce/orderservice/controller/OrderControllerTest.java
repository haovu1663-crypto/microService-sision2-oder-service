package com.ecommerce.orderservice.controller;

import com.ecommerce.orderservice.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Test
    void healthCheck_ShouldReturnOrderServiceIsUp() throws Exception {
        when(orderService.healthCheck()).thenReturn("Order Service is Up");

        mockMvc.perform(get("/api/v1/orders/health-check"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order Service is Up"));
    }
}
