package com.jspider.hibernate_crud_operation.controller;

import java.time.LocalDate;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.dto.Product;

public class InsertProductController {
	public static void main(String[] args) {
		ProductDao dao= new ProductDao();
		Product product = new Product();
		
		product.setId(456);
		product.setName("marker");
		product.setColor("black");
		product.setPrice(45.0);
		product.setMfg(LocalDate.parse("2025-05-05"));
		product.setExp(LocalDate.parse("2025-12-12"));
		
		dao.saveProductDao(product);
		
	}

}
