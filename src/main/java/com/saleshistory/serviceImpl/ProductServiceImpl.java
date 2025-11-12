package com.saleshistory.serviceImpl;

import com.saleshistory.entity.Product;
import com.saleshistory.repository.ProductRepository;
import com.saleshistory.serviceDao.ProductServiceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductServiceDao {

    @Autowired
    private ProductRepository productRepository;
    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product UpdateProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public String deleteProduct(Integer id) {
        productRepository.deleteById(id);
        return "Product deleted Successfully";
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByProductCategory(category);
    }

    @Override
    public List<Product> getProductsByStatus(String status) {
        return productRepository.findByProductStatus(status);
    }

    @Override
    public List<Product> getProductsBySubCategory(String category) {
        return productRepository.findByProductSubCategory(category.toString());
    }

    @Override
    public List<Product> getDuplicateProductsByProductName() {
        return productRepository.findDuplicateProductsByProductName();
    }

    @Override
    public List<Product> getProductsByStatusValue(String status) {
        return productRepository.findByProductStatusValue(status);
    }

    @Override
    public List<Object[]> getProductsByChannelWiseSold(String channel) {
        return productRepository.findProductsByChannelWiseSold(channel);
    }

    @Override
    public List<Product> getProductsOrderByField(Sort sort) {
        return productRepository.findAll(sort);
    }

    @Override
    public Optional<Product> getById(Integer id) {
        return productRepository.findById(id);
    }


}
