package com.satyam.weather_app.routes;

import com.satyam.weather_app.handlers.WeatherHandler;

import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;

public class WeatherRoutes {

  private final WeatherHandler handler;

  public WeatherRoutes(WeatherHandler handler) {
    this.handler = handler;
  }

  public void register(Router router) {

    // Enable body parsing
    router.route().handler(BodyHandler.create());

    //  Health check
    router.get("/health").handler(handler::health);

    //  Save weather manually
    router.post("/weather").handler(handler::saveWeather);

    //  Fetch from OpenWeather → save → return
    router.get("/weather/fetch").handler(handler::fetchWeather);

    //  Update weather manually
    router.put("/weather").handler(handler::updateWeather);

    //  Search weather from DB only
    router.get("/weather/search").handler(handler::searchWeather);
  }
}
