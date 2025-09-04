package com.seyi.weather_forecast.region.service;

import com.seyi.weather_forecast.region.mapper.RegionMapper;
import com.seyi.weather_forecast.region.model.Region;
import com.seyi.weather_forecast.region.model.RegionStatus;
import com.seyi.weather_forecast.region.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class RegionService {

    private final RegionRepository regionRepository;
    private final RegionMapper regionMapper;

    public List<Region> getAllRegions(RegionStatus status) {

        return regionRepository.findAll().stream().map(regionMapper::fromRegionEntity).collect(Collectors.toList());
    }
}
