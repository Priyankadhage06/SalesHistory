package com.saleshistory.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {

	@Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cust_id")
	private int customerId;

	@NotNull
	@Column(name = "cust_first_name", length = 20)
	private String customerFirstName;

	@NotNull
	@Column(name = "cust_last_name", length = 40)
	private String customerLastName;

	@NotNull
	@Column(name = "cust_gender", length = 1)
	private Character customerGender;

	@NotNull
	@Column(name = "cust_year_of_birth")
	private int customerYearOfBirth;

	@Column(name = "cust_marital_status", length = 20)
	private String customerMaritalStatus;

	@NotNull
	@Column(name = "cust_street_address", length = 40)
	private String customerStreetAddress;

	@NotNull
	@Column(name = "cust_postal_code", length = 10)
	private String customerPostalCode;

	@NotNull
	@Column(name = "cust_city", length = 30)
	private String customerCity;

	@NotNull
	@Column(name = "cust_city_id")
	private int customerCityId;

	@NotNull
	@Column(name = "cust_state_province", length = 40)
	private String customerStateProvince;

	@NotNull
	@Column(name = "cust_state_province_id")
	private int customerStateProvinceId;

	@ManyToOne
	@JoinColumn(name = "country_id")
	@JsonManagedReference
	private Country country;

	@NotNull
	@Column(name = "cust_main_phone_INT", length = 25)
	private String customerMainPhoneINT;
	@Column(name = "cust_income_level", length = 30)
	private String customerIncomeLevel;
	@Column(name = "cust_credit_limit")
	private int customerCreditLimit;
	@Column(name = "cust_email", length = 50)
	private String customerEmail;

	@NotNull
	@Column(name = "cust_total", length = 14)
	private String customerTotal;

	@NotNull
	@Column(name = "cust_total_id")
	private int customerTotalId;
	@Column(name = "cust_src_id")
	private Integer customerSourceId;
	@Column(name = "cust_eff_from")
	private Date customerEffectiveFrom;
	@Column(name = "cust_eff_to")
	private Date customerEffectiveTo;
	@Column(name = "cust_valid", length = 1)
	private String customerIsValid;

	@OneToMany(mappedBy = "customer", fetch = FetchType.LAZY)
	@JsonBackReference
	private List<Sale> sales;

	public Customer() {
	}

	public Customer(int customerId, String customerFirstName, String customerLastName, Character customerGender,
			int customerYearOfBirth, String customerMaritalStatus, String customerStreetAddress,
			String customerPostalCode, String customerCity, int customerCityId, String customerStateProvince,
			int customerStateProvinceId, Country country, String customerMainPhoneINT, String customerIncomeLevel,
			int customerCreditLimit, String customerEmail, String customerTotal, int customerTotalId,
			Integer customerSourceId, Date customerEffectiveFrom, Date customerEffectiveTo, String customerIsValid,
			List<Sale> sales) {
		this.customerId = customerId;
		this.customerFirstName = customerFirstName;
		this.customerLastName = customerLastName;
		this.customerGender = customerGender;
		this.customerYearOfBirth = customerYearOfBirth;
		this.customerMaritalStatus = customerMaritalStatus;
		this.customerStreetAddress = customerStreetAddress;
		this.customerPostalCode = customerPostalCode;
		this.customerCity = customerCity;
		this.customerCityId = customerCityId;
		this.customerStateProvince = customerStateProvince;
		this.customerStateProvinceId = customerStateProvinceId;
		this.country = country;
		this.customerMainPhoneINT = customerMainPhoneINT;
		this.customerIncomeLevel = customerIncomeLevel;
		this.customerCreditLimit = customerCreditLimit;
		this.customerEmail = customerEmail;
		this.customerTotal = customerTotal;
		this.customerTotalId = customerTotalId;
		this.customerSourceId = customerSourceId;
		this.customerEffectiveFrom = customerEffectiveFrom;
		this.customerEffectiveTo = customerEffectiveTo;
		this.customerIsValid = customerIsValid;
		this.sales = sales;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerFirstName() {
		return customerFirstName;
	}

	public void setCustomerFirstName(String customerFirstName) {
		this.customerFirstName = customerFirstName;
	}

	public String getCustomerLastName() {
		return customerLastName;
	}

	public void setCustomerLastName(String customerLastName) {
		this.customerLastName = customerLastName;
	}

	public Character getCustomerGender() {
		return customerGender;
	}

	public void setCustomerGender(Character customerGender) {
		this.customerGender = customerGender;
	}

	public int getCustomerYearOfBirth() {
		return customerYearOfBirth;
	}

	public void setCustomerYearOfBirth(int customerYearOfBirth) {
		this.customerYearOfBirth = customerYearOfBirth;
	}

	public String getCustomerMaritalStatus() {
		return customerMaritalStatus;
	}

	public void setCustomerMaritalStatus(String customerMaritalStatus) {
		this.customerMaritalStatus = customerMaritalStatus;
	}

	public String getCustomerStreetAddress() {
		return customerStreetAddress;
	}

	public void setCustomerStreetAddress(String customerStreetAddress) {
		this.customerStreetAddress = customerStreetAddress;
	}

	public String getCustomerPostalCode() {
		return customerPostalCode;
	}

	public void setCustomerPostalCode(String customerPostalCode) {
		this.customerPostalCode = customerPostalCode;
	}

	public String getCustomerCity() {
		return customerCity;
	}

	public void setCustomerCity(String customerCity) {
		this.customerCity = customerCity;
	}

	public int getCustomerCityId() {
		return customerCityId;
	}

	public void setCustomerCityId(int customerCityId) {
		this.customerCityId = customerCityId;
	}

	public String getCustomerStateProvince() {
		return customerStateProvince;
	}

	public void setCustomerStateProvince(String customerStateProvince) {
		this.customerStateProvince = customerStateProvince;
	}

	public int getCustomerStateProvinceId() {
		return customerStateProvinceId;
	}

	public void setCustomerStateProvinceId(int customerStateProvinceId) {
		this.customerStateProvinceId = customerStateProvinceId;
	}

	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	public String getCustomerMainPhoneINT() {
		return customerMainPhoneINT;
	}

	public void setCustomerMainPhoneINT(String customerMainPhoneINT) {
		this.customerMainPhoneINT = customerMainPhoneINT;
	}

	public String getCustomerIncomeLevel() {
		return customerIncomeLevel;
	}

	public void setCustomerIncomeLevel(String customerIncomeLevel) {
		this.customerIncomeLevel = customerIncomeLevel;
	}

	public int getCustomerCreditLimit() {
		return customerCreditLimit;
	}

	public void setCustomerCreditLimit(int customerCreditLimit) {
		this.customerCreditLimit = customerCreditLimit;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getCustomerTotal() {
		return customerTotal;
	}

	public void setCustomerTotal(String customerTotal) {
		this.customerTotal = customerTotal;
	}

	public int getCustomerTotalId() {
		return customerTotalId;
	}

	public void setCustomerTotalId(int customerTotalId) {
		this.customerTotalId = customerTotalId;
	}

	public Integer getCustomerSourceId() {
		return customerSourceId;
	}

	public void setCustomerSourceId(Integer customerSourceId) {
		this.customerSourceId = customerSourceId;
	}

	public Date getCustomerEffectiveFrom() {
		return customerEffectiveFrom;
	}

	public void setCustomerEffectiveFrom(Date customerEffectiveFrom) {
		this.customerEffectiveFrom = customerEffectiveFrom;
	}

	public Date getCustomerEffectiveTo() {
		return customerEffectiveTo;
	}

	public void setCustomerEffectiveTo(Date customerEffectiveTo) {
		this.customerEffectiveTo = customerEffectiveTo;
	}

	public String getCustomerIsValid() {
		return customerIsValid;
	}

	public void setCustomerIsValid(String customerIsValid) {
		this.customerIsValid = customerIsValid;
	}

	public List<Sale> getSales() {
		return sales;
	}

	public void setSales(List<Sale> sales) {
		this.sales = sales;
	}

	@Override
	public String toString() {
		return "Customer{" + "customerId=" + customerId + ", customerFirstName='" + customerFirstName + '\''
				+ ", customerLastName='" + customerLastName + '\'' + ", customerGender=" + customerGender
				+ ", customerYearOfBirth=" + customerYearOfBirth + ", customerMaritalStatus='" + customerMaritalStatus
				+ '\'' + ", customerStreetAddress='" + customerStreetAddress + '\'' + ", customerPostalCode='"
				+ customerPostalCode + '\'' + ", customerCity='" + customerCity + '\'' + ", customerCityId="
				+ customerCityId + ", customerStateProvince='" + customerStateProvince + '\''
				+ ", customerStateProvinceId=" + customerStateProvinceId + ", country=" + country
				+ ", customerMainPhoneINT='" + customerMainPhoneINT + '\'' + ", customerIncomeLevel='"
				+ customerIncomeLevel + '\'' + ", customerCreditLimit=" + customerCreditLimit + ", customerEmail='"
				+ customerEmail + '\'' + ", customerTotal='" + customerTotal + '\'' + ", customerTotalId="
				+ customerTotalId + ", customerSourceId=" + customerSourceId + ", customerEffectiveFrom="
				+ customerEffectiveFrom + ", customerEffectiveTo=" + customerEffectiveTo + ", customerIsValid='"
				+ customerIsValid + '\'' + ", sales=" + sales + '}';
	}
}
