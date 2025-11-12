package com.saleshistory.repository;

import com.saleshistory.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;


public interface SalesRepository extends JpaRepository<Sale,Integer> {

    @Query("SELECT s FROM Sale s WHERE s.times.timeId = :date")
    List<Sale> findByDate(@Param("date") Date date);


    @Query("SELECT c FROM Sale c WHERE MONTH(c.times.timeId) = :givenMonth")
    public List<Sale> findAllSalesByQuarter(@Param("givenMonth") int month);

    @Query("SELECT p.productCategory, SUM(c.saleQuantitySold) " + "FROM Sale c JOIN c.product p "
            + "GROUP BY p.productCategory")
    public List<Object[]> findSalesQuantitySoldByCategory();

    @Query("SELECT p.productCategory, SUM(c.saleQuantitySold) FROM Sale c JOIN c.product p "
            + "WHERE YEAR(c.times.timeId) = :year GROUP BY p.productCategory")
    List<Object[]> findSalesQuantitySoldByCategoryYearWise(@Param("year") int year);

    @Query("SELECT p.productCategory, sum(c.saleAmountSold) FROM Sale c JOIN c.product p GROUP BY p.productCategory")
    public List<Object[]> findAmountSoldForSalesByCategories();

    @Query("SELECT p.productCategory, SUM(c.saleAmountSold) FROM Sale c JOIN c.product p WHERE YEAR(c.times.timeId) = :year "
            + "GROUP BY YEAR(c.times.timeId), p.productCategory ORDER BY YEAR(c.times.timeId)")
    public List<Object[]> findAmountSoldForSalesByCategoriesYearWise(@Param("year") int year);

}
