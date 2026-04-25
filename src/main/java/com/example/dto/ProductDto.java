package com.example.dto;

public class ProductDto {
    public String id;
    public String name;
    public String description;
    public double price;
    public String reference;

    public ProductDto() {}

    public ProductDto(String id, String name, String description, double price, String reference) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.reference = reference;
    }
}

