package com.restaurant.dto;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class RestaurantDto {

	private String title;
	@Column(length=1000)
	private List<String> images;
	private String description;
	private long id;
	

}
