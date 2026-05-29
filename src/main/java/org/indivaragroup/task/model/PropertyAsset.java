package org.indivaragroup.task.model;

import org.indivaragroup.task.util.PropertyFormatter;

import static org.indivaragroup.task.util.PropertyFormatter.formatRupiah;
import static org.indivaragroup.task.util.PropertyFormatter.statusProperty;

public class PropertyAsset {

    private String id;
    private String propertyName;
    private String propertyType;
    private String location;
    private double price;
    private int landArea;
    private int buildingArea;
    private boolean sold;
    private int yearBuilt;

    public PropertyAsset(String id) {
        this.id = id;
    }

    public PropertyAsset(String id, String propertyName, String propertyType, String location, double price, int landArea, int buildingArea, boolean sold, int yearBuilt) {
        this.id = id;
        this.propertyName = propertyName;
        this.propertyType = propertyType;
        this.location = location;
        this.price = price;
        this.landArea = landArea;
        this.buildingArea = buildingArea;
        this.sold = sold;
        this.yearBuilt = yearBuilt;
    }

    public PropertyAsset() {

    }

    public void print() {
        StringBuilder outputFormat = new StringBuilder();
        outputFormat.append("[").append(this.id).append("] ")
                    .append(this.getPropertyName()).append(" | ")
                    .append(this.getPropertyType()).append(" | ")
                    .append(this.getLocation()).append(" | ")
                    .append(formatRupiah(this.getPrice())).append(" | ")
                    .append(this.getLandArea()).append("m² | ")
                    .append(statusProperty(this.isSold()));

        System.out.println(outputFormat.toString());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getLandArea() {
        return landArea;
    }

    public void setLandArea(int landArea) {
        this.landArea = landArea;
    }

    public int getBuildingArea() {
        return buildingArea;
    }

    public void setBuildingArea(int buildingArea) {
        this.buildingArea = buildingArea;
    }

    public boolean isSold() {
        return sold;
    }

    public void setSold(boolean sold) {
        this.sold = sold;
    }

    public int getYearBuilt() {
        return yearBuilt;
    }

    public void setYearBuilt(int yearBuilt) {
        this.yearBuilt = yearBuilt;
    }
}