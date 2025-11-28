package com.nit.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.nit.entities.Product;

@RepositoryRestResource(path = "products")
@CrossOrigin("http://localhost:4200")
public interface ProductRepo extends JpaRepository<Product, Long> {

//	@Query("SELECT p FROM Product p WHERE " +
//		       "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
 //		       "LOWER(p.category.categoryName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
//		List<Product> searchProducts(@Param("keyword") String keyword);

	
    @RestResource(path = "findByCategoryId", rel = "findByCategoryId")
    Page<Product> findByCategoryId(@Param("id") Long id, Pageable pageable);

    @RestResource(path = "findByNameContaining", rel = "findByNameContaining")
    Page<Product> findByNameContaining(@Param("name") String name, Pageable pageable);
}
