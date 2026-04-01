package com.example.Zomato.service.implementation;

import com.example.Zomato.model.Restaurant;
import com.example.Zomato.repository.RestaurantRepository;
import com.example.Zomato.service.RestaurantService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class RestaurantServiceImpl implements RestaurantService {
    private final RestaurantRepository  restaurantRepository;
    public RestaurantServiceImpl(RestaurantRepository restaurantRepository){
        this.restaurantRepository = restaurantRepository;
    }
    @Override
    public Restaurant createRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }
    @Override
    public Restaurant getRestaurantById(UUID id){
        return restaurantRepository.findById(id).orElseThrow(() -> new RuntimeException("Restaurant Not Found"));
    }

    @Override
    public List<Restaurant> getAllRestaurants(){
        List<Restaurant> list = new ArrayList<>();
        restaurantRepository.findAll().forEach(list::add);
        return list;
    }

    @Override
    public Restaurant updateRestaurant(UUID id, Restaurant restaurant) {
        Restaurant existing = getRestaurantById(id);
        existing.setName(restaurant.getName());
        existing.setDescription(restaurant.getDescription())
        ;
        return restaurantRepository.save(existing);

    }
    @Override
    public void deleteRestaurant(UUID id) {
        restaurantRepository.deleteById(id);
    }
}
