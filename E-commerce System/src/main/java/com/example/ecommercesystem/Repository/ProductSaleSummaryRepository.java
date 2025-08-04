package com.example.ecommercesystem.Repository;

import com.example.ecommercesystem.Model.ProductSaleSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductSaleSummaryRepository extends JpaRepository<ProductSaleSummary,Integer> {
    Optional<ProductSaleSummary> findByProductId(Integer productId);
}
