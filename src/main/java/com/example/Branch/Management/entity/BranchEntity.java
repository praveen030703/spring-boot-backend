package com.example.Branch.Management.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "branch")
public class BranchEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String branchName;
    private String branchCode;
    private String branchShortName;
    private String doorno;
    private String street;
    private String pincode;
    private String locality;
    private String city;
    private String state;
    private String panNo;
    private String gstin;
    private String branchType;
    private String vehicleType;
    private Long branchContact;
    private Long branchAlternateContact;
    private Long branchWhatsapp;
    private String branchEmail;
    private String inchargeName;
    private Long inchargeContact;
    private Long inchargeAlternateContact;
    private Long inchargeWhatsapp;
    private String inchargeEmail;
    private String contactPersonName;
    private Long contactPersonphone;
    private Long contactPersonAlternatePhone;
    private Long contactPersonWhatsapp;
    private String contactPersonEmail;
    private Double openingBalance;
    @Temporal(TemporalType.DATE)
    private Date openingDate;
    private Double minAmount;
    private Double maxAmount;
    private Double monthlyMaxAmount;
    private Double maxUnallocatedAmount;
    @Temporal(TemporalType.DATE)
    private Date advanceEffectiveDate;
    private String accountNo;
    private String accountHolderName;
    private String ifscCode;
    private String bankName;
    private String bankBranchName;
    private Boolean status;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	public String getBranchShortName() {
		return branchShortName;
	}
	public void setBranchShortName(String branchShortName) {
		this.branchShortName = branchShortName;
	}
	public String getDoorno() {
		return doorno;
	}
	public void setDoorno(String doorno) {
		this.doorno = doorno;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public String getLocality() {
		return locality;
	}
	public void setLocality(String locality) {
		this.locality = locality;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPanNo() {
		return panNo;
	}
	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}
	public String getGstin() {
		return gstin;
	}
	public void setGstin(String gstin) {
		this.gstin = gstin;
	}
	public String getBranchType() {
		return branchType;
	}
	public void setBranchType(String branchType) {
		this.branchType = branchType;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public Long getBranchContact() {
		return branchContact;
	}
	public void setBranchContact(Long branchContact) {
		this.branchContact = branchContact;
	}
	public Long getBranchAlternateContact() {
		return branchAlternateContact;
	}
	public void setBranchAlternateContact(Long branchAlternateContact) {
		this.branchAlternateContact = branchAlternateContact;
	}
	public Long getBranchWhatsapp() {
		return branchWhatsapp;
	}
	public void setBranchWhatsapp(Long branchWhatsapp) {
		this.branchWhatsapp = branchWhatsapp;
	}
	public String getBranchEmail() {
		return branchEmail;
	}
	public void setBranchEmail(String branchEmail) {
		this.branchEmail = branchEmail;
	}
	public String getInchargeName() {
		return inchargeName;
	}
	public void setInchargeName(String inchargeName) {
		this.inchargeName = inchargeName;
	}
	public Long getInchargeContact() {
		return inchargeContact;
	}
	public void setInchargeContact(Long inchargeContact) {
		this.inchargeContact = inchargeContact;
	}
	public Long getInchargeAlternateContact() {
		return inchargeAlternateContact;
	}
	public void setInchargeAlternateContact(Long inchargeAlternateContact) {
		this.inchargeAlternateContact = inchargeAlternateContact;
	}
	public Long getInchargeWhatsapp() {
		return inchargeWhatsapp;
	}
	public void setInchargeWhatsapp(Long inchargeWhatsapp) {
		this.inchargeWhatsapp = inchargeWhatsapp;
	}
	public String getInchargeEmail() {
		return inchargeEmail;
	}
	public void setInchargeEmail(String inchargeEmail) {
		this.inchargeEmail = inchargeEmail;
	}
	public String getContactPersonName() {
		return contactPersonName;
	}
	public void setContactPersonName(String contactPersonName) {
		this.contactPersonName = contactPersonName;
	}
	public Long getContactPersonphone() {
		return contactPersonphone;
	}
	public void setContactPersonphone(Long contactPersonphone) {
		this.contactPersonphone = contactPersonphone;
	}
	public Long getContactPersonAlternatePhone() {
		return contactPersonAlternatePhone;
	}
	public void setContactPersonAlternatePhone(Long contactPersonAlternatePhone) {
		this.contactPersonAlternatePhone = contactPersonAlternatePhone;
	}
	public Long getContactPersonWhatsapp() {
		return contactPersonWhatsapp;
	}
	public void setContactPersonWhatsapp(Long contactPersonWhatsapp) {
		this.contactPersonWhatsapp = contactPersonWhatsapp;
	}
	public String getContactPersonEmail() {
		return contactPersonEmail;
	}
	public void setContactPersonEmail(String contactPersonEmail) {
		this.contactPersonEmail = contactPersonEmail;
	}
	public Double getOpeningBalance() {
		return openingBalance;
	}
	public void setOpeningBalance(Double openingBalance) {
		this.openingBalance = openingBalance;
	}
	public Date getOpeningDate() {
		return openingDate;
	}
	public void setOpeningDate(Date openingDate) {
		this.openingDate = openingDate;
	}
	public Double getMinAmount() {
		return minAmount;
	}
	public void setMinAmount(Double minAmount) {
		this.minAmount = minAmount;
	}
	public Double getMaxAmount() {
		return maxAmount;
	}
	public void setMaxAmount(Double maxAmount) {
		this.maxAmount = maxAmount;
	}
	public Double getMonthlyMaxAmount() {
		return monthlyMaxAmount;
	}
	public void setMonthlyMaxAmount(Double monthlyMaxAmount) {
		this.monthlyMaxAmount = monthlyMaxAmount;
	}
	public Double getMaxUnallocatedAmount() {
		return maxUnallocatedAmount;
	}
	public void setMaxUnallocatedAmount(Double maxUnallocatedAmount) {
		this.maxUnallocatedAmount = maxUnallocatedAmount;
	}
	public Date getAdvanceEffectiveDate() {
		return advanceEffectiveDate;
	}
	public void setAdvanceEffectiveDate(Date advanceEffectiveDate) {
		this.advanceEffectiveDate = advanceEffectiveDate;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getBankBranchName() {
		return bankBranchName;
	}
	public void setBankBranchName(String bankBranchName) {
		this.bankBranchName = bankBranchName;
	}
	public Boolean getStatus() {
		return status;
	}
	public void setStatus(Boolean status) {
		this.status = status;
	}
	public BranchEntity(Long id, String branchName, String branchCode, String branchShortName, String doorno,
			String street, String pincode, String locality, String city, String state, String panNo, String gstin,
			String branchType, String vehicleType, Long branchContact, Long branchAlternateContact, Long branchWhatsapp,
			String branchEmail, String inchargeName, Long inchargeContact, Long inchargeAlternateContact,
			Long inchargeWhatsapp, String inchargeEmail, String contactPersonName, Long contactPersonphone,
			Long contactPersonAlternatePhone, Long contactPersonWhatsapp, String contactPersonEmail,
			Double openingBalance, Date openingDate, Double minAmount, Double maxAmount, Double monthlyMaxAmount,
			Double maxUnallocatedAmount, Date advanceEffectiveDate, String accountNo, String accountHolderName,
			String ifscCode, String bankName, String bankBranchName, Boolean status) {
		super();
		this.id = id;
		this.branchName = branchName;
		this.branchCode = branchCode;
		this.branchShortName = branchShortName;
		this.doorno = doorno;
		this.street = street;
		this.pincode = pincode;
		this.locality = locality;
		this.city = city;
		this.state = state;
		this.panNo = panNo;
		this.gstin = gstin;
		this.branchType = branchType;
		this.vehicleType = vehicleType;
		this.branchContact = branchContact;
		this.branchAlternateContact = branchAlternateContact;
		this.branchWhatsapp = branchWhatsapp;
		this.branchEmail = branchEmail;
		this.inchargeName = inchargeName;
		this.inchargeContact = inchargeContact;
		this.inchargeAlternateContact = inchargeAlternateContact;
		this.inchargeWhatsapp = inchargeWhatsapp;
		this.inchargeEmail = inchargeEmail;
		this.contactPersonName = contactPersonName;
		this.contactPersonphone = contactPersonphone;
		this.contactPersonAlternatePhone = contactPersonAlternatePhone;
		this.contactPersonWhatsapp = contactPersonWhatsapp;
		this.contactPersonEmail = contactPersonEmail;
		this.openingBalance = openingBalance;
		this.openingDate = openingDate;
		this.minAmount = minAmount;
		this.maxAmount = maxAmount;
		this.monthlyMaxAmount = monthlyMaxAmount;
		this.maxUnallocatedAmount = maxUnallocatedAmount;
		this.advanceEffectiveDate = advanceEffectiveDate;
		this.accountNo = accountNo;
		this.accountHolderName = accountHolderName;
		this.ifscCode = ifscCode;
		this.bankName = bankName;
		this.bankBranchName = bankBranchName;
		this.status = status;
	}
	public BranchEntity() {
		super();
	}

    

    // Getters and Setters (optional, needed if you use JSON serialization/deserialization or Lombok)
    // You can use Lombok's @Getter and @Setter annotations to reduce boilerplate
}
