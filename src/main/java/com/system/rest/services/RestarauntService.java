package com.system.rest.services;

import com.system.rest.entities.Restaurant;
import com.system.rest.repositories.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestarauntService {
    @Autowired
    private RestaurantRepository restaurantRepository;
    public List<Restaurant> getAll(){
        return restaurantRepository.findAll();
    }
}
