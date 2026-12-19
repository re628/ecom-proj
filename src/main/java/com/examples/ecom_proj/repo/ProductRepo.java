package com.examples.ecom_proj.repo;

import com.examples.ecom_proj.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;


@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {



}
