package com.telusko.Springecom1.repo;

import com.telusko.Springecom1.model.Order;
import com.telusko.Springecom1.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order,Integer> {

    Optional<Order> findByOrderId(String orderId);
}
