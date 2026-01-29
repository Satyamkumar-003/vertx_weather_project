package com.satyam.weather_app.client;

import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.ext.web.client.WebClient;
import io.vertx.core.json.JsonObject;
import io.vertx.core.logging.Logger;
import io.vertx.core.logging.LoggerFactory;
import javax.inject.Inject;
import javax.inject.Singleton;

import com.satyam.weather_app.config.OpenWeatherConfig;
@Singleton
public class OpenWeatherClient implements OpenWeatherClientInterface {

  private static final Logger LOGGER =
    LoggerFactory.getLogger(OpenWeatherClient.class);

  private final WebClient webClient;

  @Inject
  public OpenWeatherClient(Vertx vertx) {
    this.webClient = WebClient.create(vertx);
    LOGGER.info("OpenWeatherClient initialized");
  }

  // Fetch weather by city name
  @Override
  public Future<JsonObject> fetchByCity(String city) {

    LOGGER.info("Calling OpenWeather API by city: " + city);

    Promise<JsonObject> promise = Promise.promise();

    String url = "/data/2.5/weather?q=" + city +
      "&appid=" + OpenWeatherConfig.API_KEY +
      "&units=metric";

    LOGGER.debug("OpenWeather URL: " + url);

    webClient
      .get(OpenWeatherConfig.PORT, OpenWeatherConfig.HOST, url)
      .ssl(true)
      .send(ar -> {

        if (ar.failed()) {
          LOGGER.error("OpenWeather API call failed for city: " + city, ar.cause());
          promise.fail(ar.cause());
          return;
        }

        JsonObject response = ar.result().bodyAsJsonObject();
        LOGGER.debug("OpenWeather response received for city: " + city);
        promise.complete(response);
      });

    return promise.future();
  }

  // Fetch weather by latitude & longitude
  @Override
  public Future<JsonObject> fetchByLatLng(Double lat, Double lng) {

    LOGGER.info("Calling OpenWeather API by lat=" + lat + ", lng=" + lng);

    Promise<JsonObject> promise = Promise.promise();

    String url = "/data/2.5/weather?lat=" + lat +
      "&lon=" + lng +
      "&appid=" + OpenWeatherConfig.API_KEY +
      "&units=metric";

    LOGGER.debug("OpenWeather URL: " + url);

    webClient
      .get(OpenWeatherConfig.PORT, OpenWeatherConfig.HOST, url)
      .ssl(true)
      .send(ar -> {

        if (ar.failed()) {
          LOGGER.error("OpenWeather API call failed for lat/lng", ar.cause());
          promise.fail(ar.cause());
          return;
        }

        JsonObject response = ar.result().bodyAsJsonObject();
        LOGGER.debug("OpenWeather response received for lat/lng");
        promise.complete(response);
      });

    return promise.future();
  }

  // Fetch weather by zipcode
  @Override
  public Future<JsonObject> fetchByZipcode(String zipcode) {

    LOGGER.info("Calling OpenWeather API by zipcode: " + zipcode);

    Promise<JsonObject> promise = Promise.promise();

    String url = "/data/2.5/weather?zip=" + zipcode +
      "&appid=" + OpenWeatherConfig.API_KEY +
      "&units=metric";

    LOGGER.debug("OpenWeather URL: " + url);

    webClient
      .get(OpenWeatherConfig.PORT, OpenWeatherConfig.HOST, url)
      .ssl(true)
      .send(ar -> {

        if (ar.failed()) {
          LOGGER.error("OpenWeather API call failed for zipcode: " + zipcode, ar.cause());
          promise.fail(ar.cause());
          return;
        }

        JsonObject response = ar.result().bodyAsJsonObject();
        LOGGER.debug("OpenWeather response received for zipcode: " + zipcode);
        promise.complete(response);
      });

    return promise.future();
  }
}
