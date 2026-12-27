package com.medicore.dto.response;

import java.math.BigDecimal;

/**
 * DTO for medicine response.
 */
public class MedicineResponse {

    private Long id;
    private String medicineCode;
    private String name;
    private String category;
    private String expiryDate;
    private BigDecimal price;
    private Integer quantity;

    // Constructors
    public MedicineResponse() {
    }

    public MedicineResponse(Long id, String medicineCode, String name, String category,
                            String expiryDate, BigDecimal price, Integer quantity) {
        this.id = id;
        this.medicineCode = medicineCode;
        this.name = name;
        this.category = category;
        this.expiryDate = expiryDate;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicineCode() {
        return medicineCode;
    }

    public void setMedicineCode(String medicineCode) {
        this.medicineCode = medicineCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}