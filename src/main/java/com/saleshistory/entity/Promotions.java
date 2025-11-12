package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "promotions")
public class Promotions {

    @Id
    @Column(name = "promo_id")
    private int promotionID;

    @NotNull
    @Column(name = "promo_name", length = 30)
    private String promotionName;

    @NotNull
    @Column(name = "promo_subcategory", length = 30)
    private String promotionSubCategory;

    @NotNull
    @Column(name = "promo_subcategory_id")
    private int promotionSubCategoryId;

    @NotNull
    @Column(name = "promo_category", length = 30)
    private String promotionsCategory;

    @NotNull
    @Column(name = "promo_category_id")
    private int promotionCategoryId;

    @NotNull
    @Column(name = "promo_cost", precision = 10,scale = 2)
    private BigDecimal promotionCost;

    @NotNull
    @Column(name = "promo_begin_date")
    private Date promotionBeginDate;

    @NotNull
    @Column(name = "promo_end_date")
    private Date promotionEndDate;

    @NotNull
    @Column(name = "promo_total", length = 15)
    private String promotionTotal;

    @NotNull
    @Column(name = "promo_total_id")
    private int promotionTotalID;


    @JsonBackReference
    @OneToMany(mappedBy = "promotions",fetch =FetchType.EAGER)
    private List<Cost> costs;

    @JsonBackReference
    @OneToMany(mappedBy = "promotions", fetch = FetchType.EAGER)
    private List<Sale> sales;

    public Promotions() {
    }

    public Promotions(int promotionID, String promotionName, String promotionSubCategory, int promotionSubCategoryId, String promotionsCategory, int promotionCategoryId, BigDecimal promotionCost, Date promotionBeginDate, Date promotionEndDate, String promotionTotal, int promotionTotalID, List<Cost> costs, List<Sale> sales) {
        this.promotionID = promotionID;
        this.promotionName = promotionName;
        this.promotionSubCategory = promotionSubCategory;
        this.promotionSubCategoryId = promotionSubCategoryId;
        this.promotionsCategory = promotionsCategory;
        this.promotionCategoryId = promotionCategoryId;
        this.promotionCost = promotionCost;
        this.promotionBeginDate = promotionBeginDate;
        this.promotionEndDate = promotionEndDate;
        this.promotionTotal = promotionTotal;
        this.promotionTotalID = promotionTotalID;
        this.costs = costs;
        this.sales = sales;
    }

    public int getPromotionID() {
        return promotionID;
    }

    public void setPromotionID(int promotionID) {
        this.promotionID = promotionID;
    }

    public String getPromotionName() {
        return promotionName;
    }

    public void setPromotionName(String promotionName) {
        this.promotionName = promotionName;
    }

    public String getPromotionSubCategory() {
        return promotionSubCategory;
    }

    public void setPromotionSubCategory(String promotionSubCategory) {
        this.promotionSubCategory = promotionSubCategory;
    }

    public int getPromotionSubCategoryId() {
        return promotionSubCategoryId;
    }

    public void setPromotionSubCategoryId(int promotionSubCategoryId) {
        this.promotionSubCategoryId = promotionSubCategoryId;
    }

    public String getPromotionsCategory() {
        return promotionsCategory;
    }

    public void setPromotionsCategory(String promotionsCategory) {
        this.promotionsCategory = promotionsCategory;
    }

    public int getPromotionCategoryId() {
        return promotionCategoryId;
    }

    public void setPromotionCategoryId(int promotionCategoryId) {
        this.promotionCategoryId = promotionCategoryId;
    }

    public BigDecimal getPromotionCost() {
        return promotionCost;
    }

    public void setPromotionCost(BigDecimal promotionCost) {
        this.promotionCost = promotionCost;
    }

    public Date getPromotionBeginDate() {
        return promotionBeginDate;
    }

    public void setPromotionBeginDate(Date promotionBeginDate) {
        this.promotionBeginDate = promotionBeginDate;
    }

    public Date getPromotionEndDate() {
        return promotionEndDate;
    }

    public void setPromotionEndDate(Date promotionEndDate) {
        this.promotionEndDate = promotionEndDate;
    }

    public String getPromotionTotal() {
        return promotionTotal;
    }

    public void setPromotionTotal(String promotionTotal) {
        this.promotionTotal = promotionTotal;
    }

    public int getPromotionTotalID() {
        return promotionTotalID;
    }

    public void setPromotionTotalID(int promotionTotalID) {
        this.promotionTotalID = promotionTotalID;
    }

    public List<Cost> getCosts() {
        return costs;
    }

    public void setCosts(List<Cost> costs) {
        this.costs = costs;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public void setSales(List<Sale> sales) {
        this.sales = sales;
    }

    @Override
    public String toString() {
        return "Promotions{" +
                "promotionID=" + promotionID +
                ", promotionName='" + promotionName + '\'' +
                ", promotionSubCategory='" + promotionSubCategory + '\'' +
                ", promotionSubCategoryId=" + promotionSubCategoryId +
                ", promotionsCategory='" + promotionsCategory + '\'' +
                ", promotionCategoryId=" + promotionCategoryId +
                ", promotionCost=" + promotionCost +
                ", promotionBeginDate=" + promotionBeginDate +
                ", promotionEndDate=" + promotionEndDate +
                ", promotionTotal='" + promotionTotal + '\'' +
                ", promotionTotalID=" + promotionTotalID +
                ", costs=" + costs +
                ", sales=" + sales +
                '}';
    }
}
