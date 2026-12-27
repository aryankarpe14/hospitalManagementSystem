package com.medicore.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO for creating a new medicine.
 * Validation rules based on original models/Medicine.java field constraints.
 */
public class MedicineRequest {

    @NotBlank(message = "Medicine code is required")
    @Size(max = 50, message = "Medicine code must be at most 50 characters")
    private String medicineCode;

    @NotBlank(message = "Medicine name is required")
    @Size(max = 100, message = "Medicine name must be at most 100 characters")
    private String name;

    @Size(max = 50, message = "Category must be at most 50 characters")
    private String category;

    @Size(max = 20, message = "Expiry date must be at most 20 characters")
    private String expiryDate;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Price must have at most 10 digits and 2 decimal places")
    private BigDecimal price;

    @NotNull(message = "Quantity is required")
    @Min(value = 0, message = "Quantity must be non-negative")
    private Integer quantity;

    // Constructors
    public MedicineRequest() {
    }

    public MedicineRequest(String medicineCode, String name, String category, String expiryDate, BigDecimal price, Integer quantity) {
        this.medicineCode = medicineCode;
        this.name = name;
        this.category = category;
        this.expiryDate = expiryDate;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters and Setters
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