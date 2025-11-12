package com.saleshistory.repository;

import com.saleshistory.entity.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {



    List<Product> findByProductCategory(String productCategory);
    List<Product> findByProductStatus(String productStatus);

    //@Query("SELECT p FROM Product p WHERE p.prodSubcategory ILIKE :subcategory")
    @Query("SELECT p FROM Product p WHERE LOWER(p.productSubCategory) LIKE LOWER(CONCAT('%', :subcategory, '%'))")
    List<Product> findBySubcategory(String subcategory);

    List<Product> findByProductSubCategory(String productSubCategory);
    List<Product> findBySupplierId(int supplierId);

    @Query("SELECT p FROM Product p WHERE p.productName IN (SELECT p2.productName FROM Product p2 GROUP BY p2.productName HAVING COUNT(p2.productName) > 1) ORDER BY p.productName")
    public List<Product> findDuplicateProductsByProductName();

    public List<Product> findAll(Sort sort);

    @Query("SELECT p FROM Product p WHERE p.productStatus =:status")
    public List<Product> findByProductStatusValue(String status);

    @Query("SELECT c.channelDescription, p, cu FROM Sale s JOIN s.channel c JOIN s.product p JOIN s.customer cu WHERE c.channelDescription = :channel")
    public List<Object[]> findProductsByChannelWiseSold(String channel);

}
