package com.ss15_01.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tên khách hàng
    @Column(nullable = false)
    private String customerName;

    // Trạng thái đơn hàng
    @Column(nullable = false)
    private String status;

    // Tổng tiền đơn hàng
    @Column(nullable = false)
    private Double totalPrice;
}
