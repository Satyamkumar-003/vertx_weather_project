package com.satyam.weather_app.repository;

import com.satyam.weather_app.model.WeatherData;

import io.vertx.core.AsyncResult;
import io.vertx.core.Handler;
import io.vertx.mysqlclient.MySQLPool;
import io.vertx.sqlclient.Query;
import io.vertx.sqlclient.Row;
import io.vertx.sqlclient.RowSet;
import io.vertx.sqlclient.SqlConnection;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class WeatherRepositoryTest {

  @Mock
  MySQLPool pool;

  @Mock
  SqlConnection connection;

  @Mock
  Query<RowSet<Row>> query;

  @Mock
  RowSet<Row> rowSet;

  @InjectMocks
  WeatherRepository repository;

  @Test
  void saveWeather_success() {

    WeatherData data = new WeatherData();
    data.setCityName("Delhi");
    data.setLatitude(28.6);
    data.setLongitude(77.2);
    data.setTemperature(30.0);
    data.setHumidity(60);
    data.setDescription("clear");

    // mock getConnection callback
    doAnswer(invocation -> {
      Handler<AsyncResult<SqlConnection>> handler =
        invocation.getArgument(0);

      handler.handle(io.vertx.core.Future.succeededFuture(connection));
      return null;
    }).when(pool).getConnection(any());

    // mock query creation
    when(connection.query(anyString())).thenReturn(query);

    // mock execute callback
    doAnswer(invocation -> {
      Handler<AsyncResult<RowSet<Row>>> handler =
        invocation.getArgument(0);

      handler.handle(io.vertx.core.Future.succeededFuture(rowSet));
      return null;
    }).when(query).execute(any());

    var future = repository.saveWeather(data);

    future.onComplete(ar -> assertTrue(ar.succeeded()));

    verify(connection).query(contains("INSERT INTO weather_data"));
    verify(connection).close();
  }
}
