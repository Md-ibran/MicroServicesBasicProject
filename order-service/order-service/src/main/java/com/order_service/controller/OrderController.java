package com.order_service.controller;

import com.order_service.dto.OrderResponse;
import com.order_service.dto.UserDto;
import com.order_service.entity.Order;
import com.order_service.exception.UserNotFoundException;
import com.order_service.feign.UserClient;
import com.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserClient userClient;

    @PostMapping
    public OrderResponse createOrder(@RequestBody Order order) {

        // Feign call
        UserDto user = userClient.getUserById(order.getUserId());

        if (user == null) {
            throw new UserNotFoundException("User not found with id " + order.getUserId());
        }

        Order savedOrder = orderRepository.save(order);

        OrderResponse response = new OrderResponse();
        response.setOrderId(savedOrder.getId());
        response.setProduct(savedOrder.getProduct());
        response.setPrice(savedOrder.getPrice());
        response.setUser(user);

        return response;
    }
}


