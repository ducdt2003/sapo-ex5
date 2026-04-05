package com.example.sapo_ex5.repository;

import com.example.sapo_ex5.entity.Product;
import com.example.sapo_ex5.entity.ProductId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, ProductId> {

}