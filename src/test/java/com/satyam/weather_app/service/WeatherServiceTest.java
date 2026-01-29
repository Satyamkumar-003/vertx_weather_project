package com.satyam.weather_app.service;

import com.satyam.weather_app.client.OpenWeatherClientInterface;
import com.satyam.weather_app.model.WeatherData;
import com.satyam.weather_app.repository.WeatherRepositoryInterface;

import io.vertx.core.Future;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

  @Mock
  OpenWeatherClientInterface openWeatherClient;

  @Mock
  WeatherRepositoryInterface repository;

  @InjectMocks
  WeatherService weatherService;

  @Test
  void fetchAndSaveByCity_success() {

    // ---------- GIVEN ----------
    JsonObject apiResponse = new JsonObject()
      .put("name", "Delhi")
      .put("coord", new JsonObject()
        .put("lat", 28.6)
        .put("lon", 77.2))
      .put("main", new JsonObject()
        .put("temp", 30.0)
        .put("humidity", 60))
      .put("weather", new JsonArray()
        .add(new JsonObject()
          .put("description", "clear sky")));

    when(openWeatherClient.fetchByCity("Delhi"))
      .thenReturn(Future.succeededFuture(apiResponse));

    when(repository.saveWeather(any()))
      .thenReturn(Future.succeededFuture());

    // ---------- WHEN ----------
    Future<WeatherData> result =
      weatherService.fetchAndSaveByCity("Delhi");

    // ---------- THEN ----------
    result.onComplete(ar -> {
      assertTrue(ar.succeeded());

      WeatherData data = ar.result();
      assertEquals("Delhi", data.getCityName());
      assertEquals(30.0, data.getTemperature());
      assertEquals(60, data.getHumidity());

      verify(openWeatherClient).fetchByCity("Delhi");
      verify(repository).saveWeather(any());
    });
  }
}
