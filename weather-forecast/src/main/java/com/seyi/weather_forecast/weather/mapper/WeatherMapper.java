package com.seyi.weather_forecast.weather.mapper;

import com.seyi.weather_forecast.weather.entity.WeatherEntity;
import com.seyi.weather_forecast.weather.model.Weather;
import com.seyi.weather_forecast.weather.dto.WeatherResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedSourcePolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        componentModel = "spring")
public interface WeatherMapper {
    WeatherResponse fromWeatherModel(Weather weather);

    @Mapping(source = "region", target = "region.name")
//    @Mapping(source = "id", target = "region.regionGeoId")
    @Mapping(source = "wind.gust", target = "gust")
    @Mapping(source = "wind.degrees", target = "degrees")
    @Mapping(source = "wind.speed", target = "windSpeed")
    @Mapping(source = "coordinate.longitude", target = "longitude")
    @Mapping(source = "coordinate.latitude", target = "latitude")
        WeatherEntity toWeatherEntity(Weather weather);

    @Mapping(source = "region.name", target = "region")
    WeatherResponse fromWeatherEntityToResponse(WeatherEntity weatherEntity);
}
