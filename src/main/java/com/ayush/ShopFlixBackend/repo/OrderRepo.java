package com.ayush.ShopFlixBackend.repo;

import com.ayush.ShopFlixBackend.entity.Order;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepo extends JpaRepository<Order,Long> {

    @EntityGraph(attributePaths = {"user", "shippingAddress", "items"})
    List<Order> findByUser_Id(Long userId);

    long countByUser_Id(Long userId);

}
