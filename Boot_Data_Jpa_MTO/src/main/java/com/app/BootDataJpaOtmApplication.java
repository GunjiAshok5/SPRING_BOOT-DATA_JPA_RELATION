package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.app.entity.Product;
import com.app.entity.Student;
import com.app.repo.ProductRepo;
import com.app.repo.StudentRepo;

@SpringBootApplication
public class BootDataJpaOtmApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(BootDataJpaOtmApplication.class, args);
		 ProductRepo productRepo = run.getBean(ProductRepo.class);
		 StudentRepo studentRepo = run.getBean(StudentRepo.class);
	
		 
		 Student student=new Student();
		 student.setId(101);
		 student.setName("Gunji Ashok");
		 
		 Product product=new Product();
		 product.setId(3);
		 product.setName("Kaju Biryani");
		 product.setPrice(900.00);
		 product.setCustomer(student);
		 
		 studentRepo.save(student);
		 
		 productRepo.save(product);
		
		 
	}

}
