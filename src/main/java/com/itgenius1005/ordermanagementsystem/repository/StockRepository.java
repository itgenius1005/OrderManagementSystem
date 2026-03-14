package com.itgenius1005.ordermanagementsystem.repository;

import com.itgenius1005.ordermanagementsystem.domain.Stock;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Stock s join fetch s.product p where p.id = :productId")
    Optional<Stock> findByProductIdForUpdate(@Param("productId") Long productId);

    @Query("select s from Stock s join fetch s.product p where p.id = :productId")
    Optional<Stock> findByProductId(@Param("productId") Long productId);
}
