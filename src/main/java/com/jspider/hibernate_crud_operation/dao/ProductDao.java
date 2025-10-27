package com.jspider.hibernate_crud_operation.dao;

import java.util.List;

import com.jspider.hibernate_crud_operation.dto.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class ProductDao {
	
	EntityManagerFactory entityManagerFactory =Persistence.createEntityManagerFactory("jpa");
	EntityManager entityManager =  entityManagerFactory.createEntityManager();
	EntityTransaction entityTranscation =  entityManager.getTransaction();
	
	public Product saveProductDao(Product product) {
		
		try {
			if(!entityTranscation.isActive()) {
				entityTranscation.begin();
			}
		
		entityManager.persist(product);
		
		entityTranscation.commit();
		
		return product;
	}catch(Exception e) {
		e.printStackTrace();
		return null;
		}
	}
		
		public Product findProductByIdDao(int id) {
			Product product = entityManager.find(Product.class, id);
			return product != null ? product :null;
		
	}
		
		public boolean deleteProductByIdDao(int id) {
			Product product =findProductByIdDao(id);
			
			if(product != null) {
				entityTranscation.begin();
				
				//product.setColor(color);
				
				entityManager.merge(product);
				entityTranscation.commit();
				return true;
			}
			return false; 
		}
		
		public List<Product> getAllProductData(){
		Query query=	entityManager.createQuery("from product");
			return query.getResultList();
		}
		
		public List<Product> getProductByColorDao(String color){
			Query query=	entityManager.createQuery("select p from Product p where p.color =?1");
			query.setParameter(1, color);
			return query.getResultList();	
}
		
		public boolean deleteProductByColorDao(String color) {
			try {
				Query query =  entityManager.createQuery("delete Product p where p.color =?1");
				
				query.setParameter(1, color);
				int q=query.executeUpdate();
				
				return q!=0?true:false;
				
			} catch (Exception e) {
				e.printStackTrace();
				return false;
			}
		}
}


