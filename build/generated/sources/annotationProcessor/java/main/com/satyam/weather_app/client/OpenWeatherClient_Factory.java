package com.satyam.weather_app.client;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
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
public final class OpenWeatherClient_Factory implements Factory<OpenWeatherClient> {
  private final Provider<Vertx> vertxProvider;

  public OpenWeatherClient_Factory(Provider<Vertx> vertxProvider) {
    this.vertxProvider = vertxProvider;
  }

  @Override
  public OpenWeatherClient get() {
    return newInstance(vertxProvider.get());
  }

  public static OpenWeatherClient_Factory create(Provider<Vertx> vertxProvider) {
    return new OpenWeatherClient_Factory(vertxProvider);
  }

  public static OpenWeatherClient newInstance(Vertx vertx) {
    return new OpenWeatherClient(vertx);
  }
}
