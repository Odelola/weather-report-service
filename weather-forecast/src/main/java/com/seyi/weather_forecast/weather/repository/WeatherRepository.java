package com.seyi.weather_forecast.weather.repository;

import com.seyi.weather_forecast.weather.entity.WeatherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherEntity, Long> {

    @Query(value = "SELECT * FROM weather_reports wr " +
            "WHERE wr.region.id = :regionId " +
            "AND wr.reportTime >= :startTime" +
            "ORDER BY wr.reportTime DESC", nativeQuery = true)
    List<WeatherEntity> findByRegionIdAndReportTimeFrom(@Param("regionId") Long regionId,
                                                           @Param("startTime") LocalDateTime startTime);

    @Query(value = "SELECT * FROM weather_reports wr " +
            "JOIN FETCH wr.region r " +
            "WHERE r.name IN :regionName " +
            "ORDER BY r.name, wr.reportTime DESC", nativeQuery = true)
    WeatherEntity findByRegionName(@Param("regionName") String regionName);
}
