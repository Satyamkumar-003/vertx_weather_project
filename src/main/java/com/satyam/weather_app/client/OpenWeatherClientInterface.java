package com.satyam.weather_app.client;

import io.vertx.core.Future;
import io.vertx.core.json.JsonObject;

public interface OpenWeatherClientInterface {
  // Fetch weather by city name
  // return a future that will contain the json object
  Future<JsonObject> fetchByCity(String city);

  // Fetch weather by latitude & longitude
  Future<JsonObject> fetchByLatLng(Double lat, Double lng);

  //  Fetch weather by zipcode
  Future<JsonObject> fetchByZipcode(String zipcode);
}
