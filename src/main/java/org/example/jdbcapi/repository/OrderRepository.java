package org.example.jdbcapi.repository;

import org.example.jdbcapi.entity.OrderDTO;
import org.example.jdbcapi.services.OrderService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.util.List;

@Component
public class OrderRepository {

    private final JdbcTemplate jdbcTemplate;


    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<OrderDTO> GetOrders(){

        return this.jdbcTemplate.query("SELECT TOP (1000) * FROM [dbo].[Order]",  (rs, rowNum) -> {

            OrderDTO orderDTO = new OrderDTO();
            orderDTO.setId(rs.getInt("Id"));
            orderDTO.setOrderId(rs.getString("OrderId"));
            orderDTO.setSource(rs.getString("Source"));
            orderDTO.setCreatedDate(rs.getString("CreatedDate"));
            return orderDTO;
        });
    }

    public int saveOrder(String source, int id){

        String sql = "update [dbo].[Order] Set Source = ? where Id = ?";
        return this.jdbcTemplate.update(sql, source, id);

    }


}
