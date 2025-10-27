package com.jspider.hibernate_crud_operation.dto;


import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {
	
	@Id
	private int id;
	private String name;
	private String color;
	private Double price;
	private LocalDate mfg;
	private LocalDate exp;

}
