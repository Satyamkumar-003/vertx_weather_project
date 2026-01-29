package com.satyam.weather_app.di;

import com.satyam.weather_app.client.OpenWeatherClient;
import com.satyam.weather_app.client.OpenWeatherClient_Factory;
import com.satyam.weather_app.handlers.WeatherHandler;
import com.satyam.weather_app.handlers.WeatherHandler_Factory;
import com.satyam.weather_app.repository.WeatherRepository;
import com.satyam.weather_app.repository.WeatherRepository_Factory;
import com.satyam.weather_app.service.WeatherService;
import com.satyam.weather_app.service.WeatherService_Factory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import io.vertx.core.Vertx;
import io.vertx.mysqlclient.MySQLPool;
import javax.annotation.processing.Generated;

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
public final class DaggerWeatherComponent {
  private DaggerWeatherComponent() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private WeatherModule weatherModule;

    private Builder() {
    }

    public Builder weatherModule(WeatherModule weatherModule) {
      this.weatherModule = Preconditions.checkNotNull(weatherModule);
      return this;
    }

    public WeatherComponent build() {
      Preconditions.checkBuilderRequirement(weatherModule, WeatherModule.class);
      return new WeatherComponentImpl(weatherModule);
    }
  }

  private static final class WeatherComponentImpl implements WeatherComponent {
    private final WeatherComponentImpl weatherComponentImpl = this;

    private Provider<Vertx> provideVertxProvider;

    private Provider<OpenWeatherClient> openWeatherClientProvider;

    private Provider<MySQLPool> provideMySQLPoolProvider;

    private Provider<WeatherRepository> weatherRepositoryProvider;

    private Provider<WeatherService> weatherServiceProvider;

    private Provider<WeatherHandler> weatherHandlerProvider;

    private WeatherComponentImpl(WeatherModule weatherModuleParam) {

      initialize(weatherModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final WeatherModule weatherModuleParam) {
      this.provideVertxProvider = DoubleCheck.provider(WeatherModule_ProvideVertxFactory.create(weatherModuleParam));
      this.openWeatherClientProvider = DoubleCheck.provider(OpenWeatherClient_Factory.create(provideVertxProvider));
      this.provideMySQLPoolProvider = DoubleCheck.provider(WeatherModule_ProvideMySQLPoolFactory.create(weatherModuleParam, provideVertxProvider));
      this.weatherRepositoryProvider = DoubleCheck.provider(WeatherRepository_Factory.create(provideMySQLPoolProvider));
      this.weatherServiceProvider = DoubleCheck.provider(WeatherService_Factory.create(((Provider) openWeatherClientProvider), ((Provider) weatherRepositoryProvider)));
      this.weatherHandlerProvider = DoubleCheck.provider(WeatherHandler_Factory.create(((Provider) weatherServiceProvider), ((Provider) weatherRepositoryProvider)));
    }

    @Override
    public WeatherHandler weatherHandler() {
      return weatherHandlerProvider.get();
    }
  }
}
