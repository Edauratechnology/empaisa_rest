package com.flexipaisa.security.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.flexipaisa.security.model.Order;
import com.flexipaisa.security.model.OrderStatus;

@Repository
public interface OrderJpaRepository extends JpaRepository<Order, Long> {
	
	List<Order> findByRefrenceId(String refrenceId);
	@Query("select o from Order o where o.orderStatus = :orderStatus")
	List<Order> findByOrder(@Param("orderStatus") OrderStatus orderStatus);
}
