package com.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="CUSTOMER")
public class Student {

	@Id
	private Integer id;
	
	private String name;
	
}
