package com.example.Zomato.service;

import com.example.Zomato.model.Restaurant;

import java.util.List;
import java.util.UUID;

public interface RestaurantService {
    Restaurant createRestaurant(Restaurant restaurant);
    Restaurant getRestaurantById(UUID id);
    List<Restaurant> getAllRestaurants();
    Restaurant updateRestaurant(UUID id,Restaurant restaurant);
    void deleteRestaurant(UUID id);

}
