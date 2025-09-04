//package com.seyi.weather_forecast;
//
//import com.seyi.weather_forecast.region.repository.RegionRepository;
//import com.seyi.weather_forecast.weather.mapper.WeatherMapper;
//import com.seyi.weather_forecast.weather.service.WeatherService;
//import com.seyi.weather_forecast.weather.service.WebhookService;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mockito;
//
//@ExtendWith(Mockito.class)
//public class WeatherServiceTest {
//
//    @Mock
//    private WeatherService weatherService;
//
//    @Mock
//    private WeatherMapper weatherMapper;
//
//    @Mock
//    private RegionRepository regionRepository;
//
//    @Mock
//    private WebhookService webhookService;
//
//    @Mock
//    private UserRepository userRepository;
//
//
//    @Test
//    void getWeatherForRegions_ShouldReturnWeatherList() throws Exception {
//        // Given
//        List<Weather> weatherList = Arrays.asList(weather);
//        List<WeatherResponse> responseList = Arrays.asList(weatherResponse);
//
//        when(weatherService.getWeatherForRegions()).thenReturn(weatherList);
//        when(weatherMapper.fromWeatherModel(any(Weather.class))).thenReturn(weatherResponse);
//
//        // When & Then
//        mockMvc.perform(get("/api/v1/weather")
//                        .header("x-api-key", "test-api-key"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$").isArray())
//                .andExpect(jsonPath("$.length()").value(1));
//
//        verify(weatherService).getWeatherForRegions();
//        verify(weatherMapper).fromWeatherModel(weather);
//    }
//}
