package com.fsb.onlinestore.business.services;

import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import com.fsb.onlinestore.dao.entities.City;

public interface CityService {
    // Retrieves a city by ID
    City getCity(Long id);
    
    // Adds a new city
    City addCity(City city) throws DataIntegrityViolationException;
    
    // Updates an existing city
    City updateCity(Long id, City city) throws DataIntegrityViolationException;
    
    // Deletes a city by ID
    void deleteCity(Long id);
    
    // Retrieves all cities
    List<City> getAllCities();
}