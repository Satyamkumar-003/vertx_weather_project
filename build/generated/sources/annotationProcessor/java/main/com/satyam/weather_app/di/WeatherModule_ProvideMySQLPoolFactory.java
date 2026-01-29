package com.satyam.weather_app.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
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
public final class WeatherModule_ProvideMySQLPoolFactory implements Factory<MySQLPool> {
  private final WeatherModule module;

  private final Provider<Vertx> vertxProvider;

  public WeatherModule_ProvideMySQLPoolFactory(WeatherModule module,
      Provider<Vertx> vertxProvider) {
    this.module = module;
    this.vertxProvider = vertxProvider;
  }

  @Override
  public MySQLPool get() {
    return provideMySQLPool(module, vertxProvider.get());
  }

  public static WeatherModule_ProvideMySQLPoolFactory create(WeatherModule module,
      Provider<Vertx> vertxProvider) {
    return new WeatherModule_ProvideMySQLPoolFactory(module, vertxProvider);
  }

  public static MySQLPool provideMySQLPool(WeatherModule instance, Vertx vertx) {
    return Preconditions.checkNotNullFromProvides(instance.provideMySQLPool(vertx));
  }
}
