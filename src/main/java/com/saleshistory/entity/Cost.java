package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name="costs")
public class Cost{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "cost_id")
    private int costId;

    @NotNull
    @Column(name="unit_cost", precision = 10, scale = 2)
    private BigDecimal unitCost;

    @NotNull
    @Column(name="unit_price", precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference(value = "product-costs")
    @JoinColumn(name="prod_id")
    private Product product;



    @ManyToOne
    @JsonManagedReference
    @NotNull
    @JoinColumn(name="channel_id")
    private Channel channel;

    @ManyToOne
    @JsonManagedReference
    @NotNull
    @JoinColumn(name="promo_id")
    private Promotions promotions;

    @ManyToOne
    @JsonManagedReference
    @Temporal(TemporalType.DATE)
    @NotNull
    @JoinColumn(name="time_id")
    private Times time;

    public Cost() {
    }

    public Cost(int costId, BigDecimal unitCost, BigDecimal unitPrice, Product product, Channel channel, Promotions promotions, Times time) {
        this.costId = costId;
        this.unitCost = unitCost;
        this.unitPrice = unitPrice;
        this.product = product;
        this.channel = channel;
        this.promotions = promotions;
        this.time = time;
    }

    public int getCostId() {
        return costId;
    }

    public void setCostId(int costId) {
        this.costId = costId;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(BigDecimal unitCost) {
        this.unitCost = unitCost;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public Promotions getPromotions() {
        return promotions;
    }

    public void setPromotions(Promotions promotions) {
        this.promotions = promotions;
    }

    public Times getTime() {
        return time;
    }

    public void setTime(Times time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "Cost{" +
                "costId=" + costId +
                ", unitCost=" + unitCost +
                ", unitPrice=" + unitPrice +
                ", product=" + product +
                ", channel=" + channel +
                ", promotions=" + promotions +
                ", time=" + time +
                '}';
    }
}
