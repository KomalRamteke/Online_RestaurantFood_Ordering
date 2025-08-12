package com.restaurant.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restaurant.model.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart,Long> {

}
