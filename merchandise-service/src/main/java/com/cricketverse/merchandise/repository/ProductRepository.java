package com.cricketverse.merchandise.repository;

import com.cricketverse.merchandise.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    Page<Product> findByActiveTrueOrderByCreatedAtDesc(Pageable pageable);
    Page<Product> findByTeamIdAndActiveTrue(String teamId, Pageable pageable);
    Page<Product> findByCategoryAndActiveTrue(Product.Category category, Pageable pageable);
    List<Product> findByFeaturedTrueAndActiveTrue();

    @Query("SELECT p FROM Product p WHERE p.active = true AND " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :q, '%')) OR " +
           "LOWER(p.teamName) LIKE LOWER(CONCAT('%', :q, '%')))")
    Page<Product> searchProducts(String q, Pageable pageable);
}
