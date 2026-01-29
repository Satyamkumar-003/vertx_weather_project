package com.satyam.weather_app.handlers;

import com.satyam.weather_app.model.WeatherData;
import com.satyam.weather_app.repository.WeatherRepository;
import com.satyam.weather_app.repository.WeatherRepositoryInterface;
import com.satyam.weather_app.service.WeatherService;

import javax.inject.Singleton;

import javax.inject.Inject;

import com.satyam.weather_app.service.WeatherService_interface;
import io.vertx.core.json.Json;
import io.vertx.ext.web.RoutingContext;

@Singleton
public class WeatherHandler {

  private final WeatherService_interface weatherService;
  private final WeatherRepositoryInterface repository;

  @Inject
  public WeatherHandler(WeatherService_interface weatherService, WeatherRepositoryInterface repository) {
    this.weatherService = weatherService;
    this.repository = repository;
  }

  //  Health check
  public void health(RoutingContext ctx) {
    ctx.response()
      .putHeader("content-type", "text/plain")
      .end("Weather service is running");
  }

  //  Save weather manually (POST /weather)
  public void saveWeather(RoutingContext ctx) {

    if (ctx.getBodyAsJson() == null) {
      ctx.response()
        .setStatusCode(400)
        .end("Invalid or missing JSON body");
      return;
    }

    WeatherData data = ctx.getBodyAsJson().mapTo(WeatherData.class);

    repository.saveWeather(data)
      .onSuccess(v -> {
        ctx.response()
          .putHeader("content-type", "application/json")
          .end("{\"status\":\"saved\"}");
      })
      .onFailure(err -> {
        err.printStackTrace();
        ctx.response()
          .setStatusCode(500)
          .end("Failed to save weather data");
      });
  }

  // Fetch weather from OpenWeather → save/update DB → return
  public void fetchWeather(RoutingContext ctx) {

    String city = ctx.request().getParam("city");
    String zipcode = ctx.request().getParam("zipcode");
    String latStr = ctx.request().getParam("lat");
    String lngStr = ctx.request().getParam("lng");

    //  Fetch by city
    if (city != null && !city.isEmpty()) {

      weatherService.fetchAndSaveByCity(city)
        .onSuccess(data -> {
          ctx.response()
            .putHeader("content-type", "application/json")
            .end(Json.encodePrettily(data));
        })
        .onFailure(err -> {
          err.printStackTrace();
          ctx.response()
            .setStatusCode(500)
            .end("Failed to fetch weather data from OpenWeather");
        });

      return;
    }

    // 🔹 Fetch by zipcode
    if (zipcode != null && !zipcode.isEmpty()) {

      weatherService.fetchAndSaveByZipcode(zipcode)
        .onSuccess(data -> {
          ctx.response()
            .putHeader("content-type", "application/json")
            .end(Json.encodePrettily(data));
        })
        .onFailure(err -> {
          err.printStackTrace();
          ctx.response()
            .setStatusCode(500)
            .end("Failed to fetch weather data from OpenWeather");
        });

      return;
    }

    // 🔹 Fetch by latitude & longitude
    if (latStr != null && lngStr != null) {

      try {
        Double lat = Double.parseDouble(latStr);
        Double lng = Double.parseDouble(lngStr);

        weatherService.fetchAndSaveByLatLng(lat, lng)
          .onSuccess(data -> {
            ctx.response()
              .putHeader("content-type", "application/json")
              .end(Json.encodePrettily(data));
          })
          .onFailure(err -> {
            err.printStackTrace();
            ctx.response()
              .setStatusCode(500)
              .end("Failed to fetch weather data from OpenWeather");
          });

      } catch (NumberFormatException e) {
        ctx.response()
          .setStatusCode(400)
          .end("Invalid latitude or longitude format");
      }

      return;
    }

    ctx.response()
      .setStatusCode(400)
      .end("Please provide city OR zipcode OR lat & lng as query parameters");
  }

  // 🔹 Update weather manually (PUT /weather)
  public void updateWeather(RoutingContext ctx) {

    if (ctx.getBodyAsJson() == null) {
      ctx.response()
        .setStatusCode(400)
        .end("Invalid or missing JSON body");
      return;
    }

    WeatherData data = ctx.getBodyAsJson().mapTo(WeatherData.class);

    if (data.getCityName() == null || data.getCityName().isEmpty()) {
      ctx.response()
        .setStatusCode(400)
        .end("cityName is required to update weather data");
      return;
    }

    repository.updateWeatherByCity(data)
      .onSuccess(v -> {
        ctx.response()
          .putHeader("content-type", "application/json")
          .end("{\"status\":\"updated\"}");
      })
      .onFailure(err -> {
        err.printStackTrace();
        ctx.response()
          .setStatusCode(500)
          .end("Failed to update weather data");
      });
  }

  // 🔹 Search weather data (GET /weather/search)
  public void searchWeather(RoutingContext ctx) {

    String city = ctx.request().getParam("city");
    String zipcode = ctx.request().getParam("zipcode");
    String latStr = ctx.request().getParam("lat");
    String lngStr = ctx.request().getParam("lng");

    // 🔹 Search by city
    if (city != null && !city.isEmpty()) {

      repository.findByCity(city)
        .onSuccess(data -> {

          if (data == null) {
            ctx.response()
              .setStatusCode(404)
              .end("No weather data found for city: " + city);
            return;
          }

          ctx.response()
            .putHeader("content-type", "application/json")
            .end(Json.encodePrettily(data));
        })
        .onFailure(err -> {
          err.printStackTrace();
          ctx.response()
            .setStatusCode(500)
            .end("Failed to fetch weather data");
        });

      return;
    }

    // 🔹 Search by zipcode
    if (zipcode != null && !zipcode.isEmpty()) {

      repository.findByZipcode(zipcode)
        .onSuccess(data -> {

          if (data == null) {
            ctx.response()
              .setStatusCode(404)
              .end("No weather data found for zipcode: " + zipcode);
            return;
          }

          ctx.response()
            .putHeader("content-type", "application/json")
            .end(Json.encodePrettily(data));
        })
        .onFailure(err -> {
          err.printStackTrace();
          ctx.response()
            .setStatusCode(500)
            .end("Failed to fetch weather data");
        });

      return;
    }

    // 🔹 Search by lat & lng
    if (latStr != null && lngStr != null) {

      try {
        Double lat = Double.parseDouble(latStr);
        Double lng = Double.parseDouble(lngStr);

        repository.findByLatLng(lat, lng)
          .onSuccess(data -> {

            if (data == null) {
              ctx.response()
                .setStatusCode(404)
                .end("No weather data found for given latitude and longitude");
              return;
            }

            ctx.response()
              .putHeader("content-type", "application/json")
              .end(Json.encodePrettily(data));
          })
          .onFailure(err -> {
            err.printStackTrace();
            ctx.response()
              .setStatusCode(500)
              .end("Failed to fetch weather data");
          });

      } catch (NumberFormatException e) {
        ctx.response()
          .setStatusCode(400)
          .end("Invalid latitude or longitude format");
      }

      return;
    }

    ctx.response()
      .setStatusCode(400)
      .end("Please provide city OR zipcode OR lat & lng as query parameters");
  }
}
