package com.saleshistory.serviceImpl;

import com.saleshistory.entity.Country;
import com.saleshistory.repository.CountryRepository;
import com.saleshistory.serviceDao.CountryServiceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CountryServiceImpl implements CountryServiceDao {

    @Autowired
    private CountryRepository countryRepository;
    
    @Override
    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    @Override
    public Country saveCountry(Country country) {
        countryRepository.save(country);
        return country;
    }

    @Override
    public Country updateCountry(Country country) {
        Country c = countryRepository.findById(country.getCountryId()).orElse(null);
        if (countryRepository.existsById(country.getCountryId())) {
            c.setCountryName(country.getCountryName());
            c.setCountryRegion(country.getCountryRegion());
            c.setCountryISOCode(country.getCountryISOCode());
            c.setCountryRegionId(country.getCountryRegionId());
            c.setCountrySubRegionId(country.getCountrySubRegionId());
            c.setCountryTotal(country.getCountryTotal());
            c.setCountryTotalId(country.getCountryTotalId());
            c.setCountrySubRegion(country.getCountrySubRegion());
            return countryRepository.save(c);
        }
        return null;
    }

    @Override
    public void deleteCountry(Integer id) {
        countryRepository.deleteById(id);
    }

    @Override
    public List<Map<String, Object>> getCustomerCountByCountry() {
        return countryRepository.getCustomerCountCountryWise();
    }

    @Override
    public List<Object[]> getCustomerCountByRegion(String region) {
        return countryRepository.getCustomerCountRegionWise(region);
    }

    @Override
    public Optional<Country> getById(Integer id) {
        return countryRepository.findById(id);
    }

}
