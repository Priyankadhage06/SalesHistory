package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name="sales")
public class Sale{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @NotNull
    @Column(name="sale_id")
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonManagedReference
    @JoinColumn(name="prod_id")
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonManagedReference
    @JoinColumn(name="cust_id")
    private Customer customer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JsonManagedReference
    @JoinColumn(name="time_id")
    private Times times;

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


    @NotNull
    @Column(name="quantity_sold")
    private int saleQuantitySold;

    @NotNull
    @Column(name="amount_sold" ,precision = 10, scale = 2)
    private BigDecimal saleAmountSold;

    public Sale() {
    }

    public Sale(Product product, Customer customer, Times times, Channel channel, Promotions promotions, int id, int saleQuantitySold, BigDecimal saleAmountSold) {
        this.product = product;
        this.customer = customer;
        this.times = times;
        this.channel = channel;
        this.promotions = promotions;
        this.id = id;
        this.saleQuantitySold = saleQuantitySold;
        this.saleAmountSold = saleAmountSold;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Times getTimes() {
        return times;
    }

    public void setTimes(Times times) {
        this.times = times;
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSaleQuantitySold() {
        return saleQuantitySold;
    }

    public void setSaleQuantitySold(int saleQuantitySold) {
        this.saleQuantitySold = saleQuantitySold;
    }

    public BigDecimal getSaleAmountSold() {
        return saleAmountSold;
    }

    public void setSaleAmountSold(BigDecimal saleAmountSold) {
        this.saleAmountSold = saleAmountSold;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "product=" + product +
                ", customer=" + customer +
                ", times=" + times +
                ", channel=" + channel +
                ", promotions=" + promotions +
                ", id=" + id +
                ", saleQuantitySold=" + saleQuantitySold +
                ", saleAmountSold=" + saleAmountSold +
                '}';
    }
}
