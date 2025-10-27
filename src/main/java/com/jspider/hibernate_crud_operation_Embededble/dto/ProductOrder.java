package com.jspider.hibernate_crud_operation_Embededble.dto;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class ProductOrder {
	
	@EmbeddedId
	private ProductOrderCompositeKey compositekey;
	private double finalprice;
	private String address;

}
