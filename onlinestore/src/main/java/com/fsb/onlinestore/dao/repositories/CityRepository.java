package com.fsb.onlinestore.dao.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.fsb.onlinestore.dao.entities.City;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {
}