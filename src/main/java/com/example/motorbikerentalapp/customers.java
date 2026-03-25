package com.example.motorbikerentalapp;

public class customers {
    private String customerId;
    private String customerName;
    private String customerAddress;
    private String customerId_cccd;
    private String customerPhone;
    private String customerBank_account;
    private String customerBank_name;
    private String customerCccd_t;
    private String customerCccd_s;
    private String customerEmail;

    public customers(String customerId, String customerName, String customerAddress, String customerId_cccd, String customerPhone, String customerBank_account, String customerBank_name, String customerCccd_t, String customerCccd_s, String customerEmail) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.customerId_cccd = customerId_cccd;
        this.customerPhone = customerPhone;
        this.customerBank_account = customerBank_account;
        this.customerBank_name = customerBank_name;
        this.customerCccd_t = customerCccd_t;
        this.customerCccd_s = customerCccd_s;
        this.customerEmail = customerEmail;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public String getCustomerId_cccd() {
        return customerId_cccd;
    }

    public void setCustomerId_cccd(String customerId_cccd) {
        this.customerId_cccd = customerId_cccd;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerBank_account() {
        return customerBank_account;
    }

    public void setCustomerBank_account(String customerBank_account) {
        this.customerBank_account = customerBank_account;
    }

    public String getCustomerBank_name() {
        return customerBank_name;
    }

    public void setCustomerBank_name(String customerBank_name) {
        this.customerBank_name = customerBank_name;
    }

    public String getCustomerCccd_t() {
        return customerCccd_t;
    }

    public void setCustomerCccd_t(String customerCccd_t) {
        this.customerCccd_t = customerCccd_t;
    }

    public String getCustomerCccd_s() {
        return customerCccd_s;
    }

    public void setCustomerCccd_s(String customerCccd_s) {
        this.customerCccd_s = customerCccd_s;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }


}
