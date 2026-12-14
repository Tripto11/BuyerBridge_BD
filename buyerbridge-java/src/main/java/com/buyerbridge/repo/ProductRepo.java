package com.buyerbridge.repo;
import com.buyerbridge.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ProductRepo extends JpaRepository<Product,Long>{List<Product> findByCategory(String c); List<Product> findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCase(String a,String b);}
