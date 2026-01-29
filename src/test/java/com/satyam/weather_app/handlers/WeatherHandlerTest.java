package com.satyam.weather_app.handlers;

import com.satyam.weather_app.model.WeatherData;
import com.satyam.weather_app.repository.WeatherRepositoryInterface;
import com.satyam.weather_app.service.WeatherService_interface;

import io.vertx.core.Future;
import io.vertx.ext.web.RoutingContext;
import io.vertx.core.http.HttpServerResponse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WeatherHandlerTest {

  @Mock
  WeatherService_interface weatherService;

  @Mock
  WeatherRepositoryInterface repository;

  @Mock
  RoutingContext ctx;

  @Mock
  HttpServerResponse response;

  @InjectMocks
  WeatherHandler handler;

  // ✅ Test health endpoint
  @Test
  void health_shouldReturnOk() {

    when(ctx.response()).thenReturn(response);
    when(response.putHeader(anyString(), anyString()))
      .thenReturn(response);


    handler.health(ctx);

    verify(response).putHeader("content-type", "text/plain");
    verify(response).end("Weather service is running");
  }

  // ✅ Test search by city success
  @Test
  void searchWeather_byCity_success() {

    WeatherData data = new WeatherData();
    data.setCityName("Delhi");
    data.setTemperature(30.0);

    when(ctx.request()).thenReturn(mock(io.vertx.core.http.HttpServerRequest.class));
    when(ctx.request().getParam("city")).thenReturn("Delhi");
    when(ctx.request().getParam("zipcode")).thenReturn(null);
    when(ctx.request().getParam("lat")).thenReturn(null);
    when(ctx.request().getParam("lng")).thenReturn(null);

    when(repository.findByCity("Delhi"))
      .thenReturn(Future.succeededFuture(data));

    when(ctx.response()).thenReturn(response);
    when(response.putHeader(anyString(), anyString()))
      .thenReturn(response);


    handler.searchWeather(ctx);

    verify(repository).findByCity("Delhi");
    verify(response).putHeader(eq("content-type"), eq("application/json"));
    verify(response).end(anyString());
  }

  // ✅ Test search by city not found
  @Test
  void searchWeather_cityNotFound_shouldReturn404() {

    var request = mock(io.vertx.core.http.HttpServerRequest.class);

    when(ctx.request()).thenReturn(request);
    when(request.getParam("city")).thenReturn("Unknown");
    when(request.getParam("zipcode")).thenReturn(null);
    when(request.getParam("lat")).thenReturn(null);
    when(request.getParam("lng")).thenReturn(null);

    when(repository.findByCity("Unknown"))
      .thenReturn(Future.succeededFuture(null));

    when(ctx.response()).thenReturn(response);
    when(response.setStatusCode(anyInt())).thenReturn(response);

    handler.searchWeather(ctx);

    verify(response).setStatusCode(404);
    verify(response).end(contains("No weather data"));
  }


}
