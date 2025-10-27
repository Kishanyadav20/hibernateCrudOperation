package com.jspider.hibernate_crud_operation.controller;

import java.util.List;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.dto.Product;

public class GetProductByColor {
public static void main(String[] args) {
List<Product> product = new ProductDao().getProductByColorDao("black");
if(!product.isEmpty()) {
	for(Product products:product) {
		System.out.println(products);
	}
}else {
	System.out.println("product not found with this color");
}
}
}
