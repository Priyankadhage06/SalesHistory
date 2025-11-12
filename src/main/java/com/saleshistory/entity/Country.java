package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;


@Entity
@Table(name="countries")
public class Country{


    @Id
    //@GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="country_id")
    private int countryId;


    @NotNull
    @Column(name="country_iso_code", length = 2)
    private Character countryISOCode;

    @NotNull
    @Column(name="country_name", length = 40)
    private String countryName;

    @NotNull
    @Column(name="country_subregion", length = 30)
    private String countrySubRegion;

    @NotNull
    @Column(name="country_subregion_id")
    private int countrySubRegionId;

    @NotNull
    @Column(name="country_region", length = 40)
    private String countryRegion;

    @NotNull
    @Column(name="country_region_id")
    private int countryRegionId;

    @NotNull
    @Column(name="country_total", length = 11)
    private String countryTotal;

    @NotNull
    @Column(name="country_total_id")
    private int countryTotalId;

    @OneToMany
            //(mappedBy = "country",fetch=FetchType.LAZY)
    @JsonBackReference
    private List<Customer> customers;

    public Country() {
    }

    public Country(int countryId, Character countryISOCode, String countryName, String countrySubRegion, int countrySubRegionId, String countryRegion, int countryRegionId, String countryTotal, int countryTotalId, List<Customer> customers) {
        this.countryId = countryId;
        this.countryISOCode = countryISOCode;
        this.countryName = countryName;
        this.countrySubRegion = countrySubRegion;
        this.countrySubRegionId = countrySubRegionId;
        this.countryRegion = countryRegion;
        this.countryRegionId = countryRegionId;
        this.countryTotal = countryTotal;
        this.countryTotalId = countryTotalId;
        this.customers = customers;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public Character getCountryISOCode() {
        return countryISOCode;
    }

    public void setCountryISOCode(Character countryISOCode) {
        this.countryISOCode = countryISOCode;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getCountrySubRegion() {
        return countrySubRegion;
    }

    public void setCountrySubRegion(String countrySubRegion) {
        this.countrySubRegion = countrySubRegion;
    }

    public int getCountrySubRegionId() {
        return countrySubRegionId;
    }

    public void setCountrySubRegionId(int countrySubRegionId) {
        this.countrySubRegionId = countrySubRegionId;
    }

    public String getCountryRegion() {
        return countryRegion;
    }

    public void setCountryRegion(String countryRegion) {
        this.countryRegion = countryRegion;
    }

    public int getCountryRegionId() {
        return countryRegionId;
    }

    public void setCountryRegionId(int countryRegionId) {
        this.countryRegionId = countryRegionId;
    }

    public String getCountryTotal() {
        return countryTotal;
    }

    public void setCountryTotal(String countryTotal) {
        this.countryTotal = countryTotal;
    }

    public int getCountryTotalId() {
        return countryTotalId;
    }

    public void setCountryTotalId(int countryTotalId) {
        this.countryTotalId = countryTotalId;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(List<Customer> customers) {
        this.customers = customers;
    }

    @Override
    public String toString() {
        return "Country{" +
                "countryId=" + countryId +
                ", countryISOCode='" + countryISOCode + '\'' +
                ", countryName='" + countryName + '\'' +
                ", countrySubRegion='" + countrySubRegion + '\'' +
                ", countrySubRegionId=" + countrySubRegionId +
                ", countryRegion='" + countryRegion + '\'' +
                ", countryRegionId=" + countryRegionId +
                ", countryTotal='" + countryTotal + '\'' +
                ", countryTotalId=" + countryTotalId +
                ", customers=" + customers +
                '}';
    }
}
