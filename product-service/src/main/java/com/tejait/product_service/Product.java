package com.tejait.product_service;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Table(name="Products_b15")
@Entity
public class Product {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int price;
}
