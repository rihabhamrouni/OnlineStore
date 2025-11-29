package com.fsb.onlinestore.business.servicesImpl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import com.fsb.onlinestore.business.services.CityService;
import com.fsb.onlinestore.dao.entities.City;
import com.fsb.onlinestore.dao.repositories.CityRepository;

@Service
public class CityServiceImpl implements CityService {

    @Autowired
    private CityRepository cityRepository;

    @Override
    public City getCity(Long id) {
        return cityRepository.findById(id).orElse(null);
    }

    @Override
    public City addCity(City city) throws DataIntegrityViolationException {
        return cityRepository.save(city);
    }

    @Override
    public City updateCity(Long id, City city) throws DataIntegrityViolationException {
        if (cityRepository.existsById(id)) {
            city.setId(id);
            return cityRepository.save(city);
        }
        return null;
    }

    @Override
    public void deleteCity(Long id) {
        cityRepository.deleteById(id);
    }

    @Override
    public List<City> getAllCities() {
        return cityRepository.findAll();
    }
}