package com.seyi.weather_forecast.region.mapper;

import com.seyi.weather_forecast.region.dto.RegionDto;
import com.seyi.weather_forecast.region.entity.RegionEntity;
import com.seyi.weather_forecast.region.model.Region;
import com.seyi.weather_forecast.weather.model.Weather;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(unmappedSourcePolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        componentModel = "spring")

public interface RegionMapper {
    RegionDto toResponse(Region region);
    Region fromRegionEntity(RegionEntity regionEntity);
    RegionDto fromRegionEntityToResponse(RegionEntity regionEntity);
}
