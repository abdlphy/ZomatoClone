package com.example.Zomato.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name="menu_items")
public class MenuItem {

    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    @Column(precision=10, scale=2)
    private BigDecimal price;
    private Boolean isAvailable = true;

    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;

    public MenuItem(){}
    public MenuItem(UUID id,String name,BigDecimal price,Restaurant restaurant,Boolean isAvailable){
        this.id = id;
        this.name = name;
        this.price = price;
        this.restaurant = restaurant;
        this.isAvailable = isAvailable;

    }

    //Getters & Setters
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public Boolean getIsAvailable() {
        return isAvailable;
    }
    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    public Restaurant getRestaurant() {
        return restaurant;
    }
    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }


}
