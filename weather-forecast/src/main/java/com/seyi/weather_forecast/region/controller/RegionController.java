package com.seyi.weather_forecast.region.controller;

import com.seyi.weather_forecast.region.dto.RegionDto;
import com.seyi.weather_forecast.region.mapper.RegionMapper;
import com.seyi.weather_forecast.region.model.RegionStatus;
import com.seyi.weather_forecast.region.service.RegionService;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("api/v1/regions")
public class RegionController {
    private final RegionService regionService;
    private final RegionMapper regionMapper;

    @GetMapping
    public ResponseEntity<List<RegionDto>> getWeatherForRegions(@RequestParam(required = false) String status ){

        var regionStatus = StringUtils.isBlank(status) ? RegionStatus.ACTIVE : RegionStatus.fromValue(status);


        var allRegions = regionService.getAllRegions(regionStatus);

        return ResponseEntity.ok(allRegions.stream().map(regionMapper::toResponse).collect(Collectors.toList()));

    }

}
