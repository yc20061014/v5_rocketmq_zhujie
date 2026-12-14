package com.example.demo.pojo.entity;

import com.example.demo.pojo.en_um.OrderStatus;
import lombok.Data;

@Data
public class Order {
    private int id;
    private OrderStatus status;
}
