package com.vishvajit.producer;

import java.time.Instant;
import java.util.List;

public class Order {

    private String order_id;
    private String restaurant_id;
    private String customer_name;
    private List<String> items;
    private Instant order_time;
    private String order_status;

    public Order() {
    }

    public Order(String order_id, String restaurant_id, String customer_name, List<String> items, Instant order_time, String order_status) {
        this.order_id = order_id;
        this.restaurant_id = restaurant_id;
        this.customer_name = customer_name;
        this.items = items;
        this.order_time = order_time;
        this.order_status = order_status;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getRestaurant_id() {
        return restaurant_id;
    }

    public void setRestaurant_id(String restaurant_id) {
        this.restaurant_id = restaurant_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public List<String> getItems() {
        return items;
    }

    public void setItems(List<String> items) {
        this.items = items;
    }

    public Instant getOrder_time() {
        return order_time;
    }

    public void setOrder_time(Instant order_time) {
        this.order_time = order_time;
    }

    public String getOrder_status() {
        return order_status;
    }

    public void setOrder_status(String order_status) {
        this.order_status = order_status;
    }
}
