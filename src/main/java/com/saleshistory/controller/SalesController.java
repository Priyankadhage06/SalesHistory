package com.saleshistory.controller;

import com.saleshistory.entity.Sale;
import com.saleshistory.exception.NotFoundException;
import com.saleshistory.serviceImpl.SalesServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
@RestController
@RequestMapping("/api/v1/sales")
public class SalesController {

    @Autowired
    private SalesServiceImpl salesService;

    @GetMapping
    public List<Sale> getAll(){
        return salesService.getAll();
    }

    @GetMapping("/quarter")
    public List<Sale> gatAllSalesByMonth(@RequestParam ("month")int month){
        if(salesService.getSalesByQuarter(month).isEmpty()){
            throw new NotFoundException("There are no sales in " +month+ " quarter");
        }else {
            return salesService.getSalesByQuarter(month);
        }
    }

    @GetMapping("/date")
    public ResponseEntity<List<Sale>> getSalesByDate(@RequestParam("date") String dateString){
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date date = dateFormat.parse(dateString);

            List<Sale> list = salesService.getSalesByDate(date);
            if (list.isEmpty()) {
                throw new NotFoundException("There are no sales on " + dateString);
            } else {
                return new ResponseEntity<>(list, HttpStatus.OK);
            }
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format. Please provide the date in yyyy-MM-dd format.");
        }
    }


    @GetMapping("/qtys/categorywise")
    public ResponseEntity<List<Object[]>>getSalesByCategory(){
        List<Object[]>list=salesService.getSalesByCategory();
        if(list.isEmpty()) {
            throw new NotFoundException("There are no sales by category");
        }
        else {
            return new ResponseEntity<List<Object[]>>(list,HttpStatus.OK);
        }
    }



    @GetMapping("/qtys/categorywise/year/{year}")
    public ResponseEntity<List<Object[]>> getCountOfQuantitiesByCategoryForYear(@PathVariable("year") int year){
        List<Object[]>list=salesService.getSalesByCategoryYearWise(year);
        if(list.isEmpty()) {
            throw new NotFoundException("There are no sales on "+year);
        }
        else {
            return new ResponseEntity<List<Object[]>>(list,HttpStatus.OK);
        }
    }


    @GetMapping("/sold/categorywise")
    public ResponseEntity<List<Object[]>> getAmountSoldForSalesByCategories(){
        List<Object[]>list=salesService.getAmountSoldForSalesByCategories();
        if(list.isEmpty()) {
            throw new NotFoundException("There are no amount sold by this categories");
        }
        else {
            return new ResponseEntity<List<Object[]>>(list,HttpStatus.OK);

        }
    }


    @GetMapping("/sold/categorywise/year/{year}")
    public ResponseEntity<List<Object[]>>  getAmountSoldForSalesByCategoriesYearWise(@PathVariable("year") int year){
        List<Object[]>list=salesService.getAmountSoldForSalesByCategoriesYearWise(year);
        if(list.isEmpty()) {
            throw new NotFoundException("There is no amount sold by this categories in year"+year);
        }
        else {
            return new ResponseEntity<List<Object[]>>(list,HttpStatus.OK);
        }

    }

}
