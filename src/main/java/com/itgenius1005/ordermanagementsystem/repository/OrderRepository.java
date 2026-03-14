package com.itgenius1005.ordermanagementsystem.repository;

import com.itgenius1005.ordermanagementsystem.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
