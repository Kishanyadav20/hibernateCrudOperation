package com.jspider.hibernate_crud_operation_Embededble.dto;

import java.io.Serializable;
import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Products implements Serializable {
	
	@Id
	private int id;
	private String name;
	private String color;
	private double price;
	
	@CreationTimestamp
	private LocalDate mfd;
	private LocalDate expd;
	

}
