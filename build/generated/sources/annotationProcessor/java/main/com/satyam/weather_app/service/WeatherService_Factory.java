package com.satyam.weather_app.service;

import com.satyam.weather_app.client.OpenWeatherClientInterface;
import com.satyam.weather_app.repository.WeatherRepositoryInterface;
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
public final class WeatherService_Factory implements Factory<WeatherService> {
  private final Provider<OpenWeatherClientInterface> openWeatherClientProvider;

  private final Provider<WeatherRepositoryInterface> repositoryProvider;

  public WeatherService_Factory(Provider<OpenWeatherClientInterface> openWeatherClientProvider,
      Provider<WeatherRepositoryInterface> repositoryProvider) {
    this.openWeatherClientProvider = openWeatherClientProvider;
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public WeatherService get() {
    return newInstance(openWeatherClientProvider.get(), repositoryProvider.get());
  }

  public static WeatherService_Factory create(
      Provider<OpenWeatherClientInterface> openWeatherClientProvider,
      Provider<WeatherRepositoryInterface> repositoryProvider) {
    return new WeatherService_Factory(openWeatherClientProvider, repositoryProvider);
  }

  public static WeatherService newInstance(OpenWeatherClientInterface openWeatherClient,
      WeatherRepositoryInterface repository) {
    return new WeatherService(openWeatherClient, repository);
  }
}
