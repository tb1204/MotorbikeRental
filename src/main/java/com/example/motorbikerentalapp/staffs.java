package com.example.motorbikerentalapp;

import java.time.LocalDate;

public class staffs {
    private String staffId;
    private String staffName;
    private LocalDate staffDate;
    private String staffGender;
    private String staff_cccdt;
    private String staff_cccds;

    public staffs(String staffId, String staffName, LocalDate staffDate, String staffGender, String staff_cccdt, String staff_cccds) {
        this.staffId = staffId;
        this.staffName = staffName;
        this.staffDate = staffDate;
        this.staffGender = staffGender;
        this.staff_cccdt = staff_cccdt;
        this.staff_cccds = staff_cccds;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public LocalDate getStaffDate() {
        return staffDate;
    }

    public void setStaffDate(LocalDate staffDate) {
        this.staffDate = staffDate;
    }

    public String getStaffGender() {
        return staffGender;
    }

    public void setStaffGender(String staffGender) {
        this.staffGender = staffGender;
    }

    public String getStaff_cccdt() {
        return staff_cccdt;
    }

    public void setStaff_cccdt(String staff_cccdt) {
        this.staff_cccdt = staff_cccdt;
    }

    public String getStaff_cccds() {
        return staff_cccds;
    }

    public void setStaff_cccds(String staff_cccds) {
        this.staff_cccds = staff_cccds;
    }





}
