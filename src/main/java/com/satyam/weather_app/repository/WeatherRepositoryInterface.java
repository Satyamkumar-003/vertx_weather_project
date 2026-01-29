package com.satyam.weather_app.repository;

import com.satyam.weather_app.model.WeatherData;
import io.vertx.core.Future;

public interface WeatherRepositoryInterface {
  // Insert weather data into MySQL (Vert.x 4.2.1 - LEGACY WORKING STYLE)
  // this is the saveweather method which is used in the services to store the data in the db
  // and here we are storing the data
  // weatherdata data as object
  Future<Void> saveWeather(WeatherData data);

  // 🔹 Search weather data by city name
  // we are using it in the mainverticle class for finding the data
  Future<WeatherData> findByCity(String cityName);

  // 🔹 Search weather data by zipcode
  Future<WeatherData> findByZipcode(String zipcode);

  // 🔹 Search weather data by exact latitude and longitude
  Future<WeatherData> findByLatLng(Double latitude, Double longitude);

  // 🔹 Update weather data by city name
  Future<Void> updateWeatherByCity(WeatherData data);

  // Escape single quotes to avoid SQL breaking
  String escape(String value);
}
