package com.example.Zomato.controller;

import com.example.Zomato.model.Restaurant;
import com.example.Zomato.service.RestaurantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/restaurants")

public class RestaurantController {
   private final RestaurantService restaurantService;
   public RestaurantController(RestaurantService restaurantService){
       this.restaurantService = restaurantService;
   }

   //Create
    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody Restaurant restaurant){
       Restaurant saved =  restaurantService.createRestaurant(restaurant);
       return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    //Get by Id
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurant(@PathVariable UUID id){
       Restaurant restaurant = restaurantService.getRestaurantById(id);
       return ResponseEntity.ok(restaurant);
    }

    //Get All
    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants(){
       List<Restaurant> restaurants = restaurantService.getAllRestaurants();
       return ResponseEntity.ok(restaurants);
    }

    //Update
    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(@PathVariable UUID id,@RequestBody Restaurant restaurant){
       Restaurant updated = restaurantService.updateRestaurant(id, restaurant);
       return ResponseEntity.ok(updated);
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Restaurant> deleteRestaurant(@PathVariable UUID id){
       restaurantService.deleteRestaurant(id);
       return ResponseEntity.ok().build();
    }


}
