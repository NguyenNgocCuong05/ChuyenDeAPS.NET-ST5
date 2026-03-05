package com.nguyenngoccuong.orderservice.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.nguyenngoccuong.orderservice.model.Order;

public interface OrderRepository extends JpaRepository<Order, String> {
    
}
