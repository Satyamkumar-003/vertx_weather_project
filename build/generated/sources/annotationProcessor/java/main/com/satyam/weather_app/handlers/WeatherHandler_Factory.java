package com.satyam.weather_app.handlers;

import com.satyam.weather_app.repository.WeatherRepositoryInterface;
import com.satyam.weather_app.service.WeatherService_interface;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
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
public final class WeatherHandler_Factory implements Factory<WeatherHandler> {
  private final Provider<WeatherService_interface> weatherServiceProvider;

  private final Provider<WeatherRepositoryInterface> repositoryProvider;

  public WeatherHandler_Factory(Provider<WeatherService_interface> weatherServiceProvider,
      Provider<WeatherRepositoryInterface> repositoryProvider) {
    this.weatherServiceProvider = weatherServiceProvider;
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public WeatherHandler get() {
    return newInstance(weatherServiceProvider.get(), repositoryProvider.get());
  }

  public static WeatherHandler_Factory create(
      Provider<WeatherService_interface> weatherServiceProvider,
      Provider<WeatherRepositoryInterface> repositoryProvider) {
    return new WeatherHandler_Factory(weatherServiceProvider, repositoryProvider);
  }

  public static WeatherHandler newInstance(WeatherService_interface weatherService,
      WeatherRepositoryInterface repository) {
    return new WeatherHandler(weatherService, repository);
  }
}
