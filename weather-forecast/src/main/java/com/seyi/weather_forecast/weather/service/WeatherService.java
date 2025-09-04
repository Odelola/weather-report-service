package com.seyi.weather_forecast.weather.service;

import com.seyi.weather_forecast.common.webclient.WebClientService;
import com.seyi.weather_forecast.region.entity.RegionEntity;
import com.seyi.weather_forecast.region.model.Region;
import com.seyi.weather_forecast.region.model.RegionStatus;
import com.seyi.weather_forecast.region.repository.RegionRepository;
import com.seyi.weather_forecast.region.service.RegionService;
import com.seyi.weather_forecast.weather.dto.WeatherResponse;
import com.seyi.weather_forecast.weather.entity.WeatherEntity;
import com.seyi.weather_forecast.weather.mapper.WeatherMapper;
import com.seyi.weather_forecast.weather.model.Weather;
import com.seyi.weather_forecast.weather.repository.WeatherRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class WeatherService {
    private final WebClientService webClientService;
    private final RegionService regionService;
    private final WeatherRepository weatherRepository;
    private final WeatherMapper weatherMapper;
    private final RegionRepository regionRepository;

    public List<Weather> getWeatherForRegions() {

        List allWeatherRegionReports = new ArrayList<Weather>();
        try {
            var allRegions = regionService.getAllRegions(RegionStatus.ACTIVE);

            for (Region region : allRegions) {
                var weatherRegionReport = webClientService.getWeatherData(region.getRegionGeoId());
                if (weatherRegionReport != null) {
                    allWeatherRegionReports.add(weatherRegionReport);
                }
            }


            log.info("Successfully fetched weather reports for {} regions", allWeatherRegionReports.size());

        } catch (Exception e) {
            log.error("Failed to get weather report", e);
        }
        return allWeatherRegionReports;
    }

    public WeatherResponse getWeatherByRegionName(RegionEntity region) {

        Weather weather = null;

        try {

            weather = webClientService.getWeatherData(region.getRegionGeoId());
        } catch (Exception e) {
            log.error("Failed to get weather report", e);
        }

        return weatherMapper.fromWeatherModel(weather);
        // For database querying

//        log.info("Finding weather by region name: {}", regionName);
//        return weatherMapper.fromWeatherEntityToResponse(weatherRepository.findByRegionName(regionName));
    }

    public List<WeatherResponse> getWeatherByTimeRange(RegionEntity region, Timestamp startTimeTimeStamp) {

        Weather weather = null;
        try {

            weather = webClientService.getWeatherDataByTimeStamp(
                    region.getLatitude(), region.getLongitude(),
                    startTimeTimeStamp);
        } catch (Exception e) {
            log.error("Failed to get weather report", e);
        }

        return List.of(weather).stream().map(weatherMapper::fromWeatherModel).collect(Collectors.toList());
        // For database querying
        //        return weatherRepository.findByRegionIdAndReportTimeFrom(regionId, startTime)
//                .stream().map(weatherMapper::fromWeatherEntityToResponse)
//                .collect(Collectors.toList());

    }

    @Transactional
    public void updateAllWeatherReports() {
        var weatherReports = this.getWeatherForRegions();

        List<WeatherEntity> weatherEntityList = new ArrayList<>();
        for (Weather weather : weatherReports) {
            var weatherEntity = weatherMapper.toWeatherEntity(weather);

            var existingRegion = regionRepository.findByRegionGeoId(weather.getId());
            if (existingRegion != null) {
                weatherEntity.setRegion(existingRegion.get());
                weatherEntityList.add(weatherEntity);
            }

            if (!weatherEntityList.isEmpty()) {
                weatherRepository.saveAll(weatherEntityList);
            }
        }
    }
}