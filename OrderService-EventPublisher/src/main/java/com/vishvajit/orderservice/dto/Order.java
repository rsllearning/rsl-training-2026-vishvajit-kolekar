package com.vishvajit.orderservice.dto;

import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
public class Order {
    private String order_id;
    private String restaurant_id;
    private String customer_name;
    private String item;
    private Instant order_time;
    private String order_status;
    private String category;
}
