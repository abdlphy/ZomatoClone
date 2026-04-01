package com.example.Zomato.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name="restaurants")
public class Restaurant {
    @Id
    private UUID id;
    @Column(nullable = false)
    private String name;
    private String description;
    private String cuisineType;
    @Column(precision = 2, scale = 1)
    private BigDecimal rating;
    private Boolean isActive;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @OneToOne(mappedBy = "restaurant",cascade = CascadeType.ALL)
    private Address address;

    public Restaurant(){}

    public Restaurant (UUID id,String name,String description,String cuisineType,
                       BigDecimal rating,Boolean isActive,LocalDateTime createdAt,LocalDateTime updatedAt,Address address){
        this.id = id;
        this.name = name;
        this.description = description;
        this.cuisineType = cuisineType;
        this.rating = rating;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.address = address;
    }

    //Getters & Setters
    public UUID getId(){
        return id;
    }
    public void setId(UUID id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public String getCuisineType(){
        return cuisineType;
    }
    public void setCuisineType(String cuisineType){
        this.cuisineType = cuisineType;
    }
    public BigDecimal getRating(){
        return rating;
    }
    public void setRating(BigDecimal rating){
        this.rating = rating;
    }
    public Boolean getIsActive(){
        return isActive;
    }
    public void setIsActive(Boolean isActive){
        this.isActive = isActive;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }
    public LocalDateTime getUpdatedAt(){
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt){
        this.updatedAt = updatedAt;

    }
    public Address getAddress() {
        return address;

    }
    public void setAddress(Address address) {
        this.address = address;
    }



}
