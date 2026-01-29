package com.satyam.weather_app.di;

import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;

import com.satyam.weather_app.service.WeatherService;
import com.satyam.weather_app.service.WeatherService_interface;

import com.satyam.weather_app.repository.WeatherRepository;
import com.satyam.weather_app.repository.WeatherRepositoryInterface;

import com.satyam.weather_app.client.OpenWeatherClient;
import com.satyam.weather_app.client.OpenWeatherClientInterface;

// this is mainly for the interface -> implementation biding
//so when someone ask for the weather_service_interface it give the weatherservices
// bind is only used when there is mapping of interface to implementing not the creation of the object
@Module
public abstract class WeatherBindingsModule {

  @Binds
  @Singleton
  abstract WeatherService_interface bindWeatherService(
    WeatherService impl
  );

  @Binds
  @Singleton
  abstract WeatherRepositoryInterface bindWeatherRepository(
    WeatherRepository impl
  );

  @Binds
  @Singleton
  abstract OpenWeatherClientInterface bindOpenWeatherClient(
    OpenWeatherClient impl
  );
}
