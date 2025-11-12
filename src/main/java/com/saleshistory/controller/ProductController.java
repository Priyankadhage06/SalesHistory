package com.saleshistory.controller;

import com.saleshistory.entity.Product;
import com.saleshistory.exception.NotFoundException;
import com.saleshistory.serviceImpl.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/products")
public class ProductController {

    @Autowired
    private ProductServiceImpl productService;

     @GetMapping(value = "")
    public List<Product> getAllProducts() {
        return productService.getAll();
    }

    @GetMapping("/category/{category}")
    @ResponseBody
    public List<Product> getProductsByCategory(@PathVariable String category) {
        if (productService.getProductsByCategory(category).isEmpty()) {
            throw new NotFoundException("No Products Matching category"+category);
        }
        else {
            return productService.getProductsByCategory(category);
        }
    }

    @GetMapping("/status/{status}")
    @ResponseBody
    public List<Product> getProductsByStatus(@PathVariable("status") String Status) {
        if (productService.getProductsByStatus(Status).isEmpty()) {
            throw new NotFoundException("No Products Matching Status "+Status);
        }
        else {
            return productService.getProductsByStatus(Status);
        }
    }

    @GetMapping("/subcategory/{subcategory}")
    @ResponseBody
    public List<Product> getProductsBySubCategory(@PathVariable("subcategory") String category) {
        if (productService.getProductsBySubCategory(category).isEmpty()) {
            throw new NotFoundException("Could not find the given Sub-Category "+category);
        }
        else {
            return productService.getProductsBySubCategory(category);
        }
    }


    @GetMapping(value = "/duplicates")
    public List<Product> getDuplicatesByProductName() {
        if (productService.getDuplicateProductsByProductName().size() > 0) {
            return productService.getDuplicateProductsByProductName();
        }
        else {
            throw new NotFoundException("Product not find any duplicate values");
        }
    }

    @GetMapping(value = "/sort")
    public ResponseEntity<List<Product>> getProductsOrderByFieldName(@RequestParam("field") String field) {
         Sort sort = Sort.by(field);
        return new ResponseEntity<>(productService.getProductsOrderByField(sort),HttpStatus.OK);
    }

    @GetMapping(value = "/status")
    public ResponseEntity<List<Product>> getProductsByStatusValue(@RequestParam("status") String status) {
        if (productService.getProductsByStatusValue(status).size() > 0) {
            return new ResponseEntity<>(productService.getProductsByStatusValue(status),HttpStatus.OK);
        }
        else {
            throw new NotFoundException("Give the correct status condition");
        }
    }

    @PostMapping("")
    public ResponseEntity<String> addproduct(@RequestBody Product product) {
        if(productService.getById(product.getProductId()).isPresent()){
            return new ResponseEntity<>("Country with ID " + product.getProductId() + " already exists.",HttpStatus.ALREADY_REPORTED);
        }else {
            productService.saveProduct(product);
            return new ResponseEntity<>("Product created", HttpStatus.OK);
        }
    }

    @PutMapping("")
    public ResponseEntity<String> updateProduct(@RequestBody Product product) {
         if(productService.getById(product.getProductId()).isEmpty()){
             return new ResponseEntity<>("Country with ID " + product.getProductId() + " does not exists.",HttpStatus.NOT_FOUND);
         }else {
             productService.UpdateProduct(product);
             return new ResponseEntity<>("Product updated", HttpStatus.OK);
         }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> DeleteProduct(@PathVariable(value = "id") Integer id) {
         if(productService.getById(id).isEmpty()){
             return new ResponseEntity<>("Product with ID " + id + " does not exists.",HttpStatus.NOT_FOUND);
         }else {
             productService.deleteProduct(id);
             return new ResponseEntity<>("Product deleted",HttpStatus.OK);
         }
    }

    @GetMapping(value = "/field")
    public ResponseEntity<List<Object[]>> getProductByChannelWiseSold(@RequestParam("channel") String channel) {
        List<Object[]> list = productService.getProductsByChannelWiseSold(channel);
        if (list.size() == 0) {
            throw new NotFoundException("products not found with the given channel");
        }
        return new ResponseEntity<List<Object[]>>(list, HttpStatus.OK);
    }


}
