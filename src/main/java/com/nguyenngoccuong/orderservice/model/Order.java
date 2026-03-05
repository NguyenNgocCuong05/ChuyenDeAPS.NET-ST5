package com.nguyenngoccuong.orderservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders") // 'Order' là từ khóa trong SQL, nên đổi thành 'orders'
public class Order {
    @Id
    private String id;
    
    private String productId;
    
    private int quantity;
}