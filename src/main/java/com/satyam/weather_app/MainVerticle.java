package com.satyam.weather_app;

import com.satyam.weather_app.client.OpenWeatherClient;
import com.satyam.weather_app.config.AppConfig;
import com.satyam.weather_app.config.MySQLConfig;
import com.satyam.weather_app.handlers.WeatherHandler;
import com.satyam.weather_app.repository.WeatherRepository;
import com.satyam.weather_app.routes.WeatherRoutes;
import com.satyam.weather_app.service.WeatherService;

import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.ext.web.Router;
import io.vertx.mysqlclient.MySQLPool;
// for loging
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//dagger imports
import com.satyam.weather_app.di.WeatherComponent;
import com.satyam.weather_app.di.WeatherModule;
import com.satyam.weather_app.di.DaggerWeatherComponent;


public class MainVerticle extends AbstractVerticle {
  // for logging
  private static final Logger log=LoggerFactory.getLogger(MainVerticle.class);

  @Override
  public void start(Promise<Void> startPromise) {


    // Create router
    Router router = Router.router(vertx);

    // intialising the dagger here
    WeatherComponent component =
      DaggerWeatherComponent.builder()
        .weatherModule(new WeatherModule(vertx))
        .build();

    WeatherHandler handler = component.weatherHandler();

    WeatherRoutes routes = new WeatherRoutes(handler);
    routes.register(router);

    // 🔹 Start HTTP server
    vertx.createHttpServer()
      .requestHandler(router)
      .listen(AppConfig.HTTP_PORT)
      .onComplete(http -> {
        if (http.succeeded()) {
          startPromise.complete();
          log.info("HTTP server started on port " + AppConfig.HTTP_PORT);
        } else {
          log.error("failed to start the https server ",http.cause());
          startPromise.fail(http.cause());
        }
      });
  }
}
