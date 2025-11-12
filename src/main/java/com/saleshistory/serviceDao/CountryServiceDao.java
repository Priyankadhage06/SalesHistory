package com.saleshistory.serviceDao;

import com.saleshistory.entity.Country;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface CountryServiceDao {

    public List<Country> getAllCountries();

    public Country saveCountry(Country country);
    public Country updateCountry(Country country);
    public void deleteCountry(Integer id);
    public List<Map<String, Object>> getCustomerCountByCountry();
    public List<Object[]> getCustomerCountByRegion(String region);

    public Optional<Country> getById(Integer id);


}
