package com.satyam.weather_app.di;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import io.vertx.core.Vertx;
import io.vertx.mysqlclient.MySQLPool;

import com.satyam.weather_app.config.MySQLConfig;

//this is the module which tell the dagger how to create the objects
@Module
public class WeatherModule {

  private final Vertx vertx;
  // here passing the vertx as it is created by main class and cannot be created by the dagger
  public WeatherModule(Vertx vertx) {
    this.vertx = vertx;
  }

  // here the provider is used as when someone ask for the vertx then it gives this instance
  @Provides
  @Singleton
  Vertx provideVertx() {
    return vertx;
  }
//  here when mysqlpool is needed dagger first gets vertx and then it call this method and reutnr mysqlpool
  @Provides
  @Singleton
  MySQLPool provideMySQLPool(Vertx vertx) {
    return MySQLConfig.getClient(vertx);
  }
}
