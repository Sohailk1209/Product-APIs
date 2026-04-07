package com.sohail.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sohail.entity.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product , String>
{
	List<Product> findByNameLike(String string);

	List<Product> findAllByOrderByProductAddedDateAsc();

	List<Product> findByUserId(String userId);
	
}
