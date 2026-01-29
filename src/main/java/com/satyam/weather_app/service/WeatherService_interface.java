package com.satyam.weather_app.service;

import com.satyam.weather_app.model.WeatherData;
import io.vertx.core.Future;

public interface WeatherService_interface {

  // Fetch weather by city, save to DB, return data
  Future<WeatherData> fetchAndSaveByCity(String city);

  // Fetch weather by latitude & longitude, save to DB, return data
  Future<WeatherData> fetchAndSaveByLatLng(Double lat, Double lng);

  // Fetch weather by zipcode, save to DB, return data
  Future<WeatherData> fetchAndSaveByZipcode(String zipcode);
}
