package com.tejait.order_service;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name="order_b15")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int productId;
    private String productName;
    private int amount;
    private String orderStatus;
    private int qty;
}
