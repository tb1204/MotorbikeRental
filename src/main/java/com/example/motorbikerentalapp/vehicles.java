package com.example.motorbikerentalapp;

import java.time.LocalDate;

public class vehicles {
    private String vehicleId;
    private String vehicleType;
    private String vehicleName;
    private String vehicleLisence;
    private String vehicleFeature;
    private String vehicleStatus;
    private String vehiclePrice;
    private String vehicleImage;

    public vehicles(String vehicleId, String vehicleType, String vehicleName, String vehicleLisence, String vehicleFeature, String vehicleStatus, String vehiclePrice, String vehicleImage) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.vehicleName = vehicleName;
        this.vehicleLisence = vehicleLisence;
        this.vehicleFeature = vehicleFeature;
        this.vehicleStatus = vehicleStatus;
        this.vehiclePrice = vehiclePrice;
        this.vehicleImage = vehicleImage;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public String getVehicleLisence() {
        return vehicleLisence;
    }

    public void setVehicleLisence(String vehicleLisence) {
        this.vehicleLisence = vehicleLisence;
    }

    public String getVehicleFeature() {
        return vehicleFeature;
    }

    public void setVehicleFeature(String vehicleFeature) {
        this.vehicleFeature = vehicleFeature;
    }

    public String getVehicleStatus() {
        return vehicleStatus;
    }

    public void setVehicleStatus(String vehicleStatus) {
        this.vehicleStatus = vehicleStatus;
    }

    public String getVehiclePrice() {
        return vehiclePrice;
    }

    public void setVehiclePrice(String vehiclePrice) {
        this.vehiclePrice = vehiclePrice;
    }

    public String getVehicleImage() {
        return vehicleImage;
    }

    public void setVehicleImage(String vehicleImage) {
        this.vehicleImage = vehicleImage;
    }

}
