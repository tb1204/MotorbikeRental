package com.example.motorbikerentalapp;

import java.time.LocalDate;

public class receipts {
    private String receiptId_pt;
    private LocalDate receiptDate1;
    private String receiptId_kh;
    private String receiptId_xe;
    private String receiptPrice_xe;
    private String receiptType_xe;
    private String receiptNote;
    private String receiptPrepay;
    private String receiptMethod;
    private LocalDate receiptDate2;
    private LocalDate receiptDate3;

    public receipts(String receiptId_pt, LocalDate receiptDate1, String receiptId_kh, String receiptId_xe, String receiptPrice_xe, String receiptType_xe, String receiptNote, String receiptPrepay, String receiptMethod, LocalDate receiptDate2, LocalDate receiptDate3) {
        this.receiptId_pt = receiptId_pt;
        this.receiptDate1 = receiptDate1;
        this.receiptId_kh = receiptId_kh;
        this.receiptId_xe = receiptId_xe;
        this.receiptPrice_xe = receiptPrice_xe;
        this.receiptType_xe = receiptType_xe;
        this.receiptNote = receiptNote;
        this.receiptPrepay = receiptPrepay;
        this.receiptMethod = receiptMethod;
        this.receiptDate2 = receiptDate2;
        this.receiptDate3 = receiptDate3;
    }

    public String getReceiptId_pt() {
        return receiptId_pt;
    }

    public void setReceiptId_pt(String receiptId_pt) {
        this.receiptId_pt = receiptId_pt;
    }

    public LocalDate getReceiptDate1() {
        return receiptDate1;
    }

    public void setReceiptDate1(LocalDate receiptDate1) {
        this.receiptDate1 = receiptDate1;
    }

    public String getReceiptId_kh() {
        return receiptId_kh;
    }

    public void setReceiptId_kh(String receiptId_kh) {
        this.receiptId_kh = receiptId_kh;
    }

    public String getReceiptId_xe() {
        return receiptId_xe;
    }

    public void setReceiptId_xe(String receiptId_xe) {
        this.receiptId_xe = receiptId_xe;
    }

    public String getReceiptPrice_xe() {
        return receiptPrice_xe;
    }

    public void setReceiptPrice_xe(String receiptPrice_xe) {
        this.receiptPrice_xe = receiptPrice_xe;
    }

    public String getReceiptType_xe() {
        return receiptType_xe;
    }

    public void setReceiptType_xe(String receiptType_xe) {
        this.receiptType_xe = receiptType_xe;
    }

    public String getReceiptNote() {
        return receiptNote;
    }

    public void setReceiptNote(String receiptNote) {
        this.receiptNote = receiptNote;
    }

    public String getReceiptPrepay() {
        return receiptPrepay;
    }

    public void setReceiptPrepay(String receiptPrepay) {
        this.receiptPrepay = receiptPrepay;
    }

    public String getReceiptMethod() {
        return receiptMethod;
    }

    public void setReceiptMethod(String receiptMethod) {
        this.receiptMethod = receiptMethod;
    }

    public LocalDate getReceiptDate2() {
        return receiptDate2;
    }

    public void setReceiptDate2(LocalDate receiptDate2) {
        this.receiptDate2 = receiptDate2;
    }

    public LocalDate getReceiptDate3() {
        return receiptDate3;
    }

    public void setReceiptDate3(LocalDate receiptDate3) {
        this.receiptDate3 = receiptDate3;
    }

}
