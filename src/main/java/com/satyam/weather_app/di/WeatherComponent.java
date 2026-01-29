package com.satyam.weather_app.di;

import dagger.Component;
import javax.inject.Singleton;

import com.satyam.weather_app.handlers.WeatherHandler;
// this is the main obj graph builder from where the objects are build
//tell the dagger to use the below modules mentioned in the components
@Singleton
@Component(modules = {
  WeatherModule.class,
  WeatherBindingsModule.class
})
//here build weather handler and its dependencies
// as there is file daggerweathercomponent file which is automatically generated
// and build everything in it by itself and give in the the handler

public interface WeatherComponent {

  WeatherHandler weatherHandler();

}


//how the whole dependency chain work heere as:
//request goes to component.weatherhandler()
//the dagger see weaherhadler need WeatherHandler(WeatherService_interface service)
//then biding moudle says WeatherService_interface → WeatherService
// dagger builds weatherservices where there is the need of the constructors = OpenWeatherClientInterface
//WeatherRepositoryInterface and resolve them from biding
// for weather repo there is need of mysqlpool provided by provides in weathermoudle and calls provideMySQLPool()
// so here dager is building everything automatically

//

