package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "products")
public class Product{

    @Id
    //@GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="prod_id")
    private int productId;

    @NotNull
    @Column(name="prod_name", length = 50)
    private String productName;

    @NotNull
    @Column(name="prod_desc",length = 4000)
    private String productDescription;

    @NotNull
    @Column(name="prod_subcategory",length = 50)
    private String productSubCategory;

    @NotNull
    @Column(name="prod_subcategory_id")
    private int productSubCategoryId;

    @NotNull
    @Column(name="prod_subcategory_desc", length = 2000)
    private String productSubCategoryDescription;

    @NotNull
    @Column(name="prod_category", length = 50)
    private String productCategory;

    @NotNull
    @Column(name="prod_category_id")
    private int productCategoryId;

    @NotNull
    @Column(name="prod_category_desc", length = 2000)
    private String productCategoryDescription;

    @NotNull
    @Column(name="prod_weight_class")
    private int productWeight;
    @Column(name="prod_unit_of_measure", length = 20)
    private String productUnitOfMeasure;

    @NotNull
    @Column(name="prod_pack_size", length = 30)
    private String productPackSize;

   // @NotNull
    @Column(name="supplier_id")
    private int supplierId;

    @NotNull
    @Column(name="prod_status", length = 20)
    private String productStatus;

    @NotNull
    @Column(name="prod_list_price", precision = 8, scale = 2)
    private BigDecimal productListPrice;

    @NotNull
    @Column(name="prod_min_price", precision = 8, scale = 2)
    private BigDecimal productMinPrice;

    @NotNull
    @Column(name="prod_total", length = 13)
    private String productTotal;

    @NotNull
    @Column(name="prod_total_id")
    private int productTotalId;
    @Column(name="prod_src_id")
    private Integer productSrcId;
    @Column(name="prod_eff_from")
    private Date productEffectiveFrom;
    @Column(name="prod_eff_to")
    private Date productEffectiveTo;

    @NotNull
    @Column(name="prod_valid", length = 1)
    private String productValid;


    @JsonIgnore
    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    private List<Sale> sales;

    @JsonIgnore
    @OneToMany(mappedBy="product" , fetch = FetchType.LAZY)
    private List<Cost> costs;


    public Product() {
    }

    public Product(int productId, String productName, String productDescription, String productSubCategory, int productSubCategoryId, String productSubCategoryDescription, String productCategory, int productCategoryId, String productCategoryDescription, int productWeight, String productUnitOfMeasure, String productPackSize, int supplierId, String productStatus, BigDecimal productListPrice, BigDecimal productMinPrice, String productTotal, int productTotalId, int productSrcId, Date productEffectiveFrom, Date productEffectiveTo, String productValid, List<Sale> sales, List<Cost> costs) {
        this.productId = productId;
        this.productName = productName;
        this.productDescription = productDescription;
        this.productSubCategory = productSubCategory;
        this.productSubCategoryId = productSubCategoryId;
        this.productSubCategoryDescription = productSubCategoryDescription;
        this.productCategory = productCategory;
        this.productCategoryId = productCategoryId;
        this.productCategoryDescription = productCategoryDescription;
        this.productWeight = productWeight;
        this.productUnitOfMeasure = productUnitOfMeasure;
        this.productPackSize = productPackSize;
        this.supplierId = supplierId;
        this.productStatus = productStatus;
        this.productListPrice = productListPrice;
        this.productMinPrice = productMinPrice;
        this.productTotal = productTotal;
        this.productTotalId = productTotalId;
        this.productSrcId = productSrcId;
        this.productEffectiveFrom = productEffectiveFrom;
        this.productEffectiveTo = productEffectiveTo;
        this.productValid = productValid;
        this.sales = sales;
        this.costs = costs;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public String getProductSubCategory() {
        return productSubCategory;
    }

    public void setProductSubCategory(String productSubCategory) {
        this.productSubCategory = productSubCategory;
    }

    public int getProductSubCategoryId() {
        return productSubCategoryId;
    }

    public void setProductSubCategoryId(int productSubCategoryId) {
        this.productSubCategoryId = productSubCategoryId;
    }

    public String getProductSubCategoryDescription() {
        return productSubCategoryDescription;
    }

    public void setProductSubCategoryDescription(String productSubCategoryDescription) {
        this.productSubCategoryDescription = productSubCategoryDescription;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductCategoryId() {
        return productCategoryId;
    }

    public void setProductCategoryId(int productCategoryId) {
        this.productCategoryId = productCategoryId;
    }

    public String getProductCategoryDescription() {
        return productCategoryDescription;
    }

    public void setProductCategoryDescription(String productCategoryDescription) {
        this.productCategoryDescription = productCategoryDescription;
    }

    public int getProductWeight() {
        return productWeight;
    }

    public void setProductWeight(int productWeight) {
        this.productWeight = productWeight;
    }

    public String getProductUnitOfMeasure() {
        return productUnitOfMeasure;
    }

    public void setProductUnitOfMeasure(String productUnitOfMeasure) {
        this.productUnitOfMeasure = productUnitOfMeasure;
    }

    public String getProductPackSize() {
        return productPackSize;
    }

    public void setProductPackSize(String productPackSize) {
        this.productPackSize = productPackSize;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public String getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(String productStatus) {
        this.productStatus = productStatus;
    }

    public BigDecimal getProductListPrice() {
        return productListPrice;
    }

    public void setProductListPrice(BigDecimal productListPrice) {
        this.productListPrice = productListPrice;
    }

    public BigDecimal getProductMinPrice() {
        return productMinPrice;
    }

    public void setProductMinPrice(BigDecimal productMinPrice) {
        this.productMinPrice = productMinPrice;
    }

    public String getProductTotal() {
        return productTotal;
    }

    public void setProductTotal(String productTotal) {
        this.productTotal = productTotal;
    }

    public int getProductTotalId() {
        return productTotalId;
    }

    public void setProductTotalId(int productTotalId) {
        this.productTotalId = productTotalId;
    }

    public Integer getProductSrcId() {
        return productSrcId;
    }

    public void setProductSrcId(Integer productSrcId) {
        this.productSrcId = productSrcId;
    }

    public Date getProductEffectiveFrom() {
        return productEffectiveFrom;
    }

    public void setProductEffectiveFrom(Date productEffectiveFrom) {
        this.productEffectiveFrom = productEffectiveFrom;
    }

    public Date getProductEffectiveTo() {
        return productEffectiveTo;
    }

    public void setProductEffectiveTo(Date productEffectiveTo) {
        this.productEffectiveTo = productEffectiveTo;
    }

    public String getProductValid() {
        return productValid;
    }

    public void setProductValid(String productValid) {
        this.productValid = productValid;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public void setSales(List<Sale> sales) {
        this.sales = sales;
    }

    public List<Cost> getCosts() {
        return costs;
    }

    public void setCosts(List<Cost> costs) {
        this.costs = costs;
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productDescription='" + productDescription + '\'' +
                ", productSubCategory='" + productSubCategory + '\'' +
                ", productSubCategoryId=" + productSubCategoryId +
                ", productSubCategoryDescription='" + productSubCategoryDescription + '\'' +
                ", productCategory='" + productCategory + '\'' +
                ", productCategoryId=" + productCategoryId +
                ", productCategoryDescription='" + productCategoryDescription + '\'' +
                ", productWeight=" + productWeight +
                ", productUnitOfMeasure='" + productUnitOfMeasure + '\'' +
                ", productPackSize='" + productPackSize + '\'' +
                ", supplierId=" + supplierId +
                ", productStatus='" + productStatus + '\'' +
                ", productListPrice=" + productListPrice +
                ", productMinPrice=" + productMinPrice +
                ", productTotal='" + productTotal + '\'' +
                ", productTotalId=" + productTotalId +
                ", productSrcId=" + productSrcId +
                ", productEffectiveFrom=" + productEffectiveFrom +
                ", productEffectiveTo=" + productEffectiveTo +
                ", productValid='" + productValid + '\'' +
                ", sales=" + sales +
                ", costs=" + costs +
                '}';
    }



 }
