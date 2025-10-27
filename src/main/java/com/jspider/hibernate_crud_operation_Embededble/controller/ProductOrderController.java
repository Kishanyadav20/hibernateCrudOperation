package com.jspider.hibernate_crud_operation_Embededble.controller;


import com.jspider.hibernate_crud_operation_Embededble.dto.ProductOrder;
import com.jspider.hibernate_crud_operation_Embededble.dto.ProductOrderCompositeKey;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ProductOrderController {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		ProductOrderCompositeKey compositeKey = new ProductOrderCompositeKey();
		compositeKey.setOrderId(324722);
		compositeKey.setProductId(45);
		
		ProductOrder productOrder = new ProductOrder();
		
		productOrder.setCompositekey(compositeKey);
		productOrder.setFinalprice(600);
		productOrder.setAddress("201301-noida -sector-15");
		
		et.begin();
		
		em.persist(productOrder);
		
		et.commit();
	}
}
