package com.itgenius1005.ordermanagementsystem.repository;

import com.itgenius1005.ordermanagementsystem.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
