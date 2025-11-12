package com.saleshistory.controller;

import com.saleshistory.entity.Country;
import com.saleshistory.exception.NotFoundException;
import com.saleshistory.serviceImpl.CountryServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/countries")
public class CountryController {

    @Autowired
    private CountryServiceImpl countryService;

    @GetMapping("")
    public List<Country> getAllCountries() {
        if(countryService.getAllCountries().isEmpty()){
            throw new NotFoundException("No Country found");
        }else {
            return  countryService.getAllCountries();
        }
    }

    @GetMapping("/count")
    public ResponseEntity<List<Map<String, Object>>> getCountCustomerCount() {
        List<Map<String, Object>> list = countryService.getCustomerCountByCountry();
        if (list.isEmpty()) {
            throw new NotFoundException("No country data found");
        }
        return new ResponseEntity<List<Map<String, Object>>>(list, HttpStatus.OK);
    }

    @GetMapping("/{region}/customers")
    public ResponseEntity<List<Object[]>> getCountCustomerRegion(@PathVariable("region") String region) {
        List<Object[]> list = countryService.getCustomerCountByRegion(region);
        if (list.isEmpty()) {
            throw new NotFoundException("No customers found in " + region + " region ");
        }
        return new ResponseEntity<List<Object[]>>(list, HttpStatus.OK);
    }

    @PostMapping("")
    public ResponseEntity<String> addCountry(@RequestBody Country country) {
        if (countryService.getById(country.getCountryId()).isPresent()) {
            return new ResponseEntity<>("Country with ID " + country.getCountryId() + " already exists.", HttpStatus.CONFLICT);
        }else {
            Country c = countryService.saveCountry(country);
            return new ResponseEntity<String>("Country Created successfully", HttpStatus.OK);
        }
    }

    @PutMapping("")
    public ResponseEntity<String> updateCountry(@RequestBody Country country) {
        if (countryService.getById(country.getCountryId()).isEmpty()) {
            return new ResponseEntity<>("Country with ID " + country.getCountryId() + " does not exists.",HttpStatus.NOT_FOUND);
        }else {
            countryService.updateCountry(country);
            return new ResponseEntity<>("Record updated successfully", HttpStatus.OK);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteCountry(@PathVariable("id") Integer id) {
        if(countryService.getById(id).isEmpty()){
            return new ResponseEntity<>("Country with ID " + id + " does not exists.",HttpStatus.NOT_FOUND);
        }else {
            countryService.deleteCountry(id);
            return new ResponseEntity<>("Record deleted succesfully", HttpStatus.OK);
        }
    }

}