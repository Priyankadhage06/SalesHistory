package com.saleshistory.repository;

import com.saleshistory.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface CountryRepository extends JpaRepository<Country,Integer> {

    @Query("select c.country.countryName AS country, count(c) as customerCount from Customer c group by c.country.countryName")
    List<Map<String, Object>> getCustomerCountCountryWise();


    @Query("SELECT c.country.countryRegion AS country, COUNT(c) AS customerCount FROM Customer c WHERE c.country.countryRegion = :region GROUP BY c.country.countryRegion")
    List<Object[]> getCustomerCountRegionWise(String region);


}
