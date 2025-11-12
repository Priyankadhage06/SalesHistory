package com.saleshistory.serviceDao;

import com.saleshistory.entity.Sale;

import java.util.Date;
import java.util.List;

public interface SalesServiceDao {
    public List<Sale> getAll();
    public List<Sale> getSalesByQuarter(int month);
    public List<Sale> getSalesByDate(Date date);

    public List<Object[]> getSalesByCategory();
    public List<Object[]> getSalesByCategoryYearWise(int year);
    public List<Object[]> getAmountSoldForSalesByCategories();
    public List<Object[]> getAmountSoldForSalesByCategoriesYearWise(int year);
}
