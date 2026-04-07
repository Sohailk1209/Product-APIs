package com.sohail.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
public class Product 
{
	@Id
	private String name;
	
	private String Price;
	
	private String userId;
	
	@Column(columnDefinition = "longblob" , nullable = true)
	private byte[] productImage;
	
	@Column(columnDefinition = "longblob" , nullable = true)
	private byte[] productDetails;
	
	private LocalDate productAddedDate;
}
