package com.example.Branch.Management.model;

public class Branch {

    private String branchName;
    private String branchCode;
    private String branchShortName;
    private String locality;
    private String city;
    private String state;
    private String contactPerson;
    private Long contactPersonPhone;
    private String panNo;
    private String gstin;
    private Boolean status;

    // No-arg constructor
    public Branch() {}

    // All-arg constructor
    public Branch(String branchName, String branchCode, String branchShortName,
                  String locality, String city, String state,
                  String contactPerson, Long contactPersonPhone,
                  String panNo, String gstin, Boolean status) {
        this.branchName = branchName;
        this.branchCode = branchCode;
        this.branchShortName = branchShortName;
        this.locality = locality;
        this.city = city;
        this.state = state;
        this.contactPerson = contactPerson;
        this.contactPersonPhone = contactPersonPhone;
        this.panNo = panNo;
        this.gstin = gstin;
        this.status = status;
    }

    // Getters and Setters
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

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public Long getContactPersonPhone() {
        return contactPersonPhone;
    }

    public void setContactPersonPhone(Long contactPersonPhone) {
        this.contactPersonPhone = contactPersonPhone;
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

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
