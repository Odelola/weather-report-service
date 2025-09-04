package com.seyi.weather_forecast.region.repository;

import com.seyi.weather_forecast.region.entity.RegionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegionRepository extends JpaRepository<RegionEntity, Long> {
    Optional<RegionEntity> findByName(String name);

    Optional<RegionEntity> findById(Long id);
    Optional<RegionEntity> findByRegionGeoId(Long geoId);
}
