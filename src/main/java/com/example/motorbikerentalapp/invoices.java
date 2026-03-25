package com.example.motorbikerentalapp;

import java.time.LocalDate;

public class invoices {
    private String invoiceId_Hd;
    private LocalDate invoiceDate;
    private String invoiceId_Pt;
    private String invoiceId_Kh;
    private String invoiceId_Nv;
    private String invoiceMethod;
    private String invoicePrepay;
    private String invoiceAdd_Fee;
    private String invoiceReason;
    private String invoiceTotal_Price;

    public invoices(String invoiceId_Hd, LocalDate invoiceDate, String invoiceId_Pt, String invoiceId_Kh, String invoiceId_Nv, String invoiceMethod, String invoicePrepay, String invoiceAdd_Fee, String invoiceReason, String invoiceTotal_Price) {
        this.invoiceId_Hd = invoiceId_Hd;
        this.invoiceDate = invoiceDate;
        this.invoiceId_Pt = invoiceId_Pt;
        this.invoiceId_Kh = invoiceId_Kh;
        this.invoiceId_Nv = invoiceId_Nv;
        this.invoiceMethod = invoiceMethod;
        this.invoicePrepay = invoicePrepay;
        this.invoiceAdd_Fee = invoiceAdd_Fee;
        this.invoiceReason = invoiceReason;
        this.invoiceTotal_Price = invoiceTotal_Price;
    }

    public String getInvoiceId_Hd() {
        return invoiceId_Hd;
    }

    public void setInvoiceId_Hd(String invoiceId_Hd) {
        this.invoiceId_Hd = invoiceId_Hd;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDate invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public String getInvoiceId_Pt() {
        return invoiceId_Pt;
    }

    public void setInvoiceId_Pt(String invoiceId_Pt) {
        this.invoiceId_Pt = invoiceId_Pt;
    }

    public String getInvoiceId_Kh() {
        return invoiceId_Kh;
    }

    public void setInvoiceId_Kh(String invoiceId_Kh) {
        this.invoiceId_Kh = invoiceId_Kh;
    }

    public String getInvoiceId_Nv() {
        return invoiceId_Nv;
    }

    public void setInvoiceId_Nv(String invoiceId_Nv) {
        this.invoiceId_Nv = invoiceId_Nv;
    }

    public String getInvoiceMethod() {
        return invoiceMethod;
    }

    public void setInvoiceMethod(String invoiceMethod) {
        this.invoiceMethod = invoiceMethod;
    }

    public String getInvoicePrepay() {
        return invoicePrepay;
    }

    public void setInvoicePrepay(String invoicePrepay) {
        this.invoicePrepay = invoicePrepay;
    }

    public String getInvoiceAdd_Fee() {
        return invoiceAdd_Fee;
    }

    public void setInvoiceAdd_Fee(String invoiceAdd_Fee) {
        this.invoiceAdd_Fee = invoiceAdd_Fee;
    }

    public String getInvoiceReason() {
        return invoiceReason;
    }

    public void setInvoiceReason(String invoiceReason) {
        this.invoiceReason = invoiceReason;
    }

    public String getInvoiceTotal_Price() {
        return invoiceTotal_Price;
    }

    public void setInvoiceTotal_Price(String invoiceTotal_Price) {
        this.invoiceTotal_Price = invoiceTotal_Price;
    }

}
