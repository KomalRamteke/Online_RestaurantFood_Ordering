package com.restaurant.model;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.ValueGenerationType;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.restaurant.dto.RestaurantDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private long id;
	
	private String name;
	private String email;
	private String password;
	
	private User_Role role;
	
	@JsonIgnore
	@OneToMany(cascade=CascadeType.ALL,mappedBy="customer")
	private List<Order> orders=new ArrayList<>();
	@ElementCollection
	private List<RestaurantDto> favorites=new ArrayList<>();
	@OneToMany(cascade=CascadeType.ALL,orphanRemoval=true)
	private List<Address>address=new ArrayList<>();
	//private boolean status;
}
