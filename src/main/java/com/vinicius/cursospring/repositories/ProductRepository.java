package com.vinicius.cursospring.repositories;

import com.vinicius.cursospring.entities.Product;
import com.vinicius.cursospring.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
