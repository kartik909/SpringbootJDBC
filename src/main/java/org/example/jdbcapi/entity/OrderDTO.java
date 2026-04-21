package org.example.jdbcapi.entity;

import lombok.Data;

@Data
public class OrderDTO {

    private int Id;
    private String OrderId;
    private String Source;
    private String CreatedDate;

}
