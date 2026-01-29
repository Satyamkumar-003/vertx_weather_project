package com.satyam.weather_app.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.mysqlclient.MySQLPool;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class WeatherRepository_Factory implements Factory<WeatherRepository> {
  private final Provider<MySQLPool> clientProvider;

  public WeatherRepository_Factory(Provider<MySQLPool> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public WeatherRepository get() {
    return newInstance(clientProvider.get());
  }

  public static WeatherRepository_Factory create(Provider<MySQLPool> clientProvider) {
    return new WeatherRepository_Factory(clientProvider);
  }

  public static WeatherRepository newInstance(MySQLPool client) {
    return new WeatherRepository(client);
  }
}
