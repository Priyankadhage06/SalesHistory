package com.saleshistory.serviceImpl;

import com.saleshistory.entity.Sale;
import com.saleshistory.repository.SalesRepository;
import com.saleshistory.serviceDao.SalesServiceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;


@Service
public class SalesServiceImpl implements SalesServiceDao {

    @Autowired
    private SalesRepository salesRepository;

    @Override
    public List<Sale> getAll() {
        return salesRepository.findAll();
    }

    @Override
    public List<Sale> getSalesByQuarter(int month) {
        return salesRepository.findAllSalesByQuarter(month);
    }

    @Override
    public List<Sale> getSalesByDate(Date date) {
        return salesRepository.findByDate(date);
    }


    @Override
    public List<Object[]> getSalesByCategory() {
        return salesRepository.findSalesQuantitySoldByCategory();
    }

    @Override
    public List<Object[]> getSalesByCategoryYearWise(int year) {
        return salesRepository.findSalesQuantitySoldByCategoryYearWise(year);
    }

    @Override
    public List<Object[]> getAmountSoldForSalesByCategories() {
        return salesRepository.findAmountSoldForSalesByCategories();
    }

    @Override
    public List<Object[]> getAmountSoldForSalesByCategoriesYearWise(int year) {
        return salesRepository.findAmountSoldForSalesByCategoriesYearWise(year);
    }

}
