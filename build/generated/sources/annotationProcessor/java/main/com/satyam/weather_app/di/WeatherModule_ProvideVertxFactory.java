package com.satyam.weather_app.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.annotation.processing.Generated;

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
public final class WeatherModule_ProvideVertxFactory implements Factory<Vertx> {
  private final WeatherModule module;

  public WeatherModule_ProvideVertxFactory(WeatherModule module) {
    this.module = module;
  }

  @Override
  public Vertx get() {
    return provideVertx(module);
  }

  public static WeatherModule_ProvideVertxFactory create(WeatherModule module) {
    return new WeatherModule_ProvideVertxFactory(module);
  }

  public static Vertx provideVertx(WeatherModule instance) {
    return Preconditions.checkNotNullFromProvides(instance.provideVertx());
  }
}
