package com.satyam.weather_app.service;

import com.satyam.weather_app.client.OpenWeatherClient;
import com.satyam.weather_app.client.OpenWeatherClientInterface;
import com.satyam.weather_app.model.WeatherData;
import com.satyam.weather_app.repository.WeatherRepository;

import com.satyam.weather_app.repository.WeatherRepositoryInterface;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonObject;
//for logging
import io.vertx.core.logging.Logger;
import io.vertx.core.logging.LoggerFactory;

import javax.inject.Inject;
import javax.inject.Singleton;


@Singleton
public class WeatherService implements WeatherService_interface {

  //these are the references that point to the object created in another class
  private final OpenWeatherClientInterface openWeatherClient;

  private final WeatherRepositoryInterface repository;

  private static final Logger LOGGER = LoggerFactory.getLogger(WeatherService.class);

  @Inject
  public WeatherService(OpenWeatherClientInterface openWeatherClient, WeatherRepositoryInterface repository) {
    this.openWeatherClient = openWeatherClient;
    this.repository = repository;

    LOGGER.info("WeatherService initialized");
  }
  // services are basically for building the logic
  // in this code we are fetching the data from the openweatherclient
//   and then saving the data in db by repository.saveweather()
  // 🔹 Fetch by city → save to DB → return WeatherData
  public Future<WeatherData> fetchAndSaveByCity(String city) {

    LOGGER.info("Fetching weather for city: " + city);

    Promise<WeatherData> promise = Promise.promise();

    openWeatherClient.fetchByCity(city)
      .onSuccess(json -> {

        LOGGER.debug("Received weather response from OpenWeather for city: " + city);
        try {
          WeatherData data = parseWeather(json);

          // Save into DB
          repository.saveWeather(data)
            .onSuccess(v -> {
              LOGGER.info("successful to save weather data to DB", v);
              promise.complete(data);
            })
            .onFailure(err -> {
              LOGGER.error("Failed to save weather data to DB", err);
              promise.fail(err);
            });

        } catch (Exception e) {
          promise.fail(e);
        }
      })
      .onFailure(err -> promise.fail(err));

    return promise.future();
  }

  // 🔹 Fetch by lat/lng → save → return
  public Future<WeatherData> fetchAndSaveByLatLng(Double lat, Double lng) {

    LOGGER.info("Fetching weather for lat=" + lat + ", lng=" + lng);

    Promise<WeatherData> promise = Promise.promise();

    openWeatherClient.fetchByLatLng(lat, lng)
      .onSuccess(json -> {
        LOGGER.debug("Received weather response from OpenWeather for city: " + lat + " and "+lng);
        try {
          WeatherData data = parseWeather(json);

          repository.saveWeather(data)
            .onSuccess(v -> {
              LOGGER.info("Successful to save weather data to DB", v);
              promise.complete(data);
            })
            .onFailure(err -> {
              LOGGER.error("Failed to save weather data to DB", err);
              promise.fail(err);
            });

        } catch (Exception e) {
          promise.fail(e);
        }
      })
      .onFailure(err -> promise.fail(err));

    return promise.future();
  }

  // 🔹 Fetch by zipcode → save → return
  public Future<WeatherData> fetchAndSaveByZipcode(String zipcode) {

    LOGGER.info("Fetching weather for zipcode: " + zipcode);

    Promise<WeatherData> promise = Promise.promise();

    openWeatherClient.fetchByZipcode(zipcode)
      .onSuccess(json -> {
        LOGGER.debug("Received weather response from OpenWeather for city: " + zipcode);
        try {
          WeatherData data = parseWeather(json);

          repository.saveWeather(data)
            .onSuccess(v -> {
              LOGGER.info("Successful to save weather data to DB", v);
              promise.complete(data);
            })
            .onFailure(err -> {
              LOGGER.error("Failed to save weather data to DB", err);
              promise.fail(err);
            });

        } catch (Exception e) {
          promise.fail(e);
        }
      })
      .onFailure(err -> promise.fail(err));

    return promise.future();
  }
 // we are converting because when we call the repository method above we pass the data and in repository the data is saved in db
  //weather data is the model (stucture) to store that in that format.
  // 🔹 Convert OpenWeather JSON → WeatherData model
  private WeatherData parseWeather(JsonObject json) {

    WeatherData data = new WeatherData();

    LOGGER.info("Parsed weather data for city: " + data.getCityName());

    // City
    data.setCityName(json.getString("name"));

    // Coordinates
    JsonObject coord = json.getJsonObject("coord");
    data.setLatitude(coord.getDouble("lat"));
    data.setLongitude(coord.getDouble("lon"));

    // Weather main
    JsonObject main = json.getJsonObject("main");
    data.setTemperature(main.getDouble("temp"));
    data.setHumidity(main.getInteger("humidity"));

    // Weather description
    JsonObject weatherObj = json.getJsonArray("weather").getJsonObject(0);
    data.setDescription(weatherObj.getString("description"));

    // Zipcode is not always returned — keep null
    data.setZipcode(null);

    return data;
  }
}
