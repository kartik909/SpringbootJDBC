package org.example.jdbcapi.services;

import org.example.jdbcapi.entity.OrderDTO;
import org.example.jdbcapi.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {


    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderDTO> GetOrders(){

        return orderRepository.GetOrders();
    }

    public int saveOrder(String source, int id){

        return orderRepository.saveOrder(source, id);
    }
}
