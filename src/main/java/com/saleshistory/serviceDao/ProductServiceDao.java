package com.saleshistory.serviceDao;

import com.saleshistory.entity.Product;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductServiceDao {

    public List<Product> getAll();
    public Product saveProduct(Product product);
    public Product UpdateProduct(Product product);
    public String deleteProduct(Integer id);
    public List<Product> getProductsByCategory(String category);
    public List<Product> getProductsByStatus(String status);
    public List<Product> getProductsBySubCategory(String category);
    public List<Product> getDuplicateProductsByProductName();
    public List<Product> getProductsByStatusValue(String status);
    public List<Object[]> getProductsByChannelWiseSold(String channel);
    public List<Product> getProductsOrderByField(Sort sort);

    public Optional<Product> getById(Integer id);

}
