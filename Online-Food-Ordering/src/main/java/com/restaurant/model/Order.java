package com.restaurant.model;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "orders")
public class Order {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long id;
	@ManyToOne
	private User customer;
	@ManyToOne
	@JsonIgnore
	private Restaurant restaurant;
	
	private long totalAmount;
	
	 private String orderStatus;
	 private Date createdAt;
	 
	 @ManyToOne
	 private Address deliveryAddress;
	 
	 @OneToMany
	 private List<OrderItem> items;
	 
	 private int totalItem;
	 private int totalPrice;
//	 privae Payment payment;

}
