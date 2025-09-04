package com.seyi.weather_forecast.weather.entity;

import com.seyi.weather_forecast.region.entity.RegionEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "weather_reports")
public class WeatherEntity {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id", nullable = false)
    private RegionEntity region;

    @Column(name = "latitude", nullable = false)
    private Integer latitude;

    @Column(name = "longitude", nullable = false)
    private Integer longitude;

    @Column(name = "dt")
    private Integer dt;

    @Column(name = "visibility")
    private Integer visibility;

    @Column(name = "wind_speed")
    private BigDecimal windSpeed;

    @Column(name = "degrees")
    private BigDecimal degrees;

    @Column(name = "gust")
    private Long gust;

    @Column(name = "time_zone", nullable = false)
    private Integer timeZone;

    @Column(name = "cod", nullable = false)
    private Integer cod;

}
