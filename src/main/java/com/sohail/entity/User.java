package com.sohail.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class User 
{
	private String name;
	private String password;
	
	@Id
	private String email;
	
	@Column(columnDefinition = "longblob" , nullable = true)
	private byte[] profilePhoto;
	
	private LocalDateTime dateOfCreation;
	
}
