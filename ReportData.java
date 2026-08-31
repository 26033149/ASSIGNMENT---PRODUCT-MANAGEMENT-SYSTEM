/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication14;

/**
 *
 * @author mutshidzi makhaga.
 * 26033149
 */

    public class ReportData {

    private String productCode;
    private String productName;
    private String category;
    private String warranty;
    private double price;
    private int stockLevel;
    private String supplier;

    public ReportData(String productCode, String productName, String category,
            String warranty, double price, int stockLevel, String supplier) {

        this.productCode = productCode;
        this.productName = productName;
        this.category = category;
        this.warranty = warranty;
        this.price = price;
        this.stockLevel = stockLevel;
        this.supplier = supplier;

    }

    public String getProductCode() {
        return productCode;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public String getWarranty() {
        return warranty;
    }

    public double getPrice() {
        return price;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public String getSupplier() {
        return supplier;
    }
public void setProductCode(String productCode) {
    this.productCode = productCode;
    }
    public void setProductName(String productName) {
        this.productName = productName; 
    }
    public void setCategory(String category) { 
        this.category = category;
    }
    public void setWarranty(String warranty) { 
        this.warranty = warranty;
    }
    public void setPrice(double price) {
        this.price = price; 
    }
    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel; 
    }
    public void setSupplier(String supplier) {
        this.supplier = supplier; 
    }
}

