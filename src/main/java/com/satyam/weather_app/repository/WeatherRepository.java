package com.satyam.weather_app.repository;

import com.satyam.weather_app.model.WeatherData;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.mysqlclient.MySQLPool;
import io.vertx.sqlclient.SqlConnection;
//logger
import io.vertx.core.logging.Logger;
import io.vertx.core.logging.LoggerFactory;
import javax.inject.Singleton;

import javax.inject.Inject;

@Singleton
public class WeatherRepository implements WeatherRepositoryInterface {

  private final MySQLPool client;
  private static final Logger LOGGER =
    LoggerFactory.getLogger(WeatherRepository.class);

  // here we will
  //saving,reading and updating
  // passing into the pool connection
  @Inject
  public WeatherRepository(MySQLPool client) {

    this.client = client;
    LOGGER.info("WeatherRepository initialized with MySQLPool");
  }

  // Insert weather data into MySQL (Vert.x 4.2.1 - LEGACY WORKING STYLE)
  // this is the saveweather method which is used in the services to store the data in the db
  // and here we are storing the data
  // weatherdata data as object
  @Override
  public Future<Void> saveWeather(WeatherData data) {

    LOGGER.info("Saving weather data for city: " + data.getCityName());

    //creating the promise so db operation can async
    Promise<Void> promise = Promise.promise();
    // escape is used to avoid the sql breaking
    // Safe handling of nulls & strings
    String city = escape(data.getCityName());
    String zipcode = data.getZipcode() == null ? "NULL" : "'" + escape(data.getZipcode()) + "'";
    String description = data.getDescription() == null ? "NULL" : "'" + escape(data.getDescription()) + "'";

    Double lat = data.getLatitude();
    Double lng = data.getLongitude();
    Double temp = data.getTemperature();
    Integer humidity = data.getHumidity();

    // inserting and updating over here
    String sql = "INSERT INTO weather_data " +
      "(city_name, latitude, longitude, zipcode, temperature, humidity, description) VALUES (" +
      "'" + city + "', " +
      lat + ", " +
      lng + ", " +
      zipcode + ", " +
      temp + ", " +
      humidity + ", " +
      description +
      ") ON DUPLICATE KEY UPDATE " +
      "latitude = VALUES(latitude), " +
      "longitude = VALUES(longitude), " +
      "zipcode = VALUES(zipcode), " +
      "temperature = VALUES(temperature), " +
      "humidity = VALUES(humidity), " +
      "description = VALUES(description), " +
      "created_at = CURRENT_TIMESTAMP";

    LOGGER.debug("UPSERT SQL: " + sql);

    client.getConnection(ar -> {

      if (ar.failed()) {
        LOGGER.error("Failed to get MySQL connection", ar.cause());
        promise.fail(ar.cause());
        return;
      }

      SqlConnection conn = ar.result();

      conn.query(sql).execute(res -> {

        conn.close();

        if (res.failed()) {
          LOGGER.error("Failed to get MySQL connection", res.cause());
          res.cause().printStackTrace();   //
          promise.fail(res.cause());
        } else {
          promise.complete();
        }
      });
    });

    return promise.future();
  }


  // 🔹 Search weather data by city name
  // we are using it in the mainverticle class for finding the data
  @Override
  public Future<WeatherData> findByCity(String cityName) {

    LOGGER.info("Searching weather data by city: " + cityName);


    Promise<WeatherData> promise = Promise.promise();

    String sql = "SELECT city_name, latitude, longitude, zipcode, temperature, humidity, description " +
      "FROM weather_data WHERE city_name = '" + cityName + "' " +
      "ORDER BY created_at DESC LIMIT 1";

    client.getConnection(ar -> {

      if (ar.failed()) {
        LOGGER.error("Failed to get MySQL connection", ar.cause());
        promise.fail(ar.cause());
        return;
      }

      SqlConnection conn = ar.result();

      conn.query(sql).execute(res -> {

        conn.close();

        if (res.failed()) {
          LOGGER.error("Failed to get MySQL connection", res.cause());
          promise.fail(res.cause());
          return;
        }

        if (!res.result().iterator().hasNext()) {
          LOGGER.warn("No weather data found for city: " + cityName);
          promise.complete(null);
          return;
        }

        var row = res.result().iterator().next();

        WeatherData data = new WeatherData();
        data.setCityName(row.getString("city_name"));
        data.setLatitude(row.getDouble("latitude"));
        data.setLongitude(row.getDouble("longitude"));
        data.setZipcode(row.getString("zipcode"));
        data.setTemperature(row.getDouble("temperature"));
        data.setHumidity(row.getInteger("humidity"));
        data.setDescription(row.getString("description"));

        promise.complete(data);
      });
    });

    return promise.future();
  }
  // 🔹 Search weather data by zipcode
  @Override
  public Future<WeatherData> findByZipcode(String zipcode) {

    LOGGER.info("Searching weather data by zipcode: " + zipcode);


    Promise<WeatherData> promise = Promise.promise();

    String sql = "SELECT city_name, latitude, longitude, zipcode, temperature, humidity, description " +
      "FROM weather_data WHERE zipcode = '" + zipcode + "' " +
      "ORDER BY created_at DESC LIMIT 1";

    client.getConnection(ar -> {

      if (ar.failed()) {
        LOGGER.error("Failed to get MySQL connection", ar.cause());
        promise.fail(ar.cause());
        return;
      }

      SqlConnection conn = ar.result();

      conn.query(sql).execute(res -> {

        conn.close();

        if (res.failed()) {
          LOGGER.error("Failed to get MySQL connection", res.cause());
          promise.fail(res.cause());
          return;
        }

        if (!res.result().iterator().hasNext()) {
          promise.complete(null);
          return;
        }

        var row = res.result().iterator().next();

        WeatherData data = new WeatherData();
        data.setCityName(row.getString("city_name"));
        data.setLatitude(row.getDouble("latitude"));
        data.setLongitude(row.getDouble("longitude"));
        data.setZipcode(row.getString("zipcode"));
        data.setTemperature(row.getDouble("temperature"));
        data.setHumidity(row.getInteger("humidity"));
        data.setDescription(row.getString("description"));

        promise.complete(data);
      });
    });

    return promise.future();
  }
  // 🔹 Search weather data by exact latitude and longitude
  @Override
  public Future<WeatherData> findByLatLng(Double latitude, Double longitude) {

    LOGGER.info("Searching weather data by lat=" + latitude + ", lng=" + longitude);


    Promise<WeatherData> promise = Promise.promise();

    String sql = "SELECT city_name, latitude, longitude, zipcode, temperature, humidity, description " +
      "FROM weather_data WHERE latitude = " + latitude + " AND longitude = " + longitude + " " +
      "ORDER BY created_at DESC LIMIT 1";

    client.getConnection(ar -> {

      if (ar.failed()) {
        LOGGER.error("Failed to get MySQL connection", ar.cause());
        promise.fail(ar.cause());
        return;
      }

      SqlConnection conn = ar.result();

      conn.query(sql).execute(res -> {

        conn.close();

        if (res.failed()) {
          LOGGER.error("Failed to get MySQL connection", res.cause());
          promise.fail(res.cause());
          return;
        }

        if (!res.result().iterator().hasNext()) {
          promise.complete(null);
          return;
        }

        var row = res.result().iterator().next();

        WeatherData data = new WeatherData();
        data.setCityName(row.getString("city_name"));
        data.setLatitude(row.getDouble("latitude"));
        data.setLongitude(row.getDouble("longitude"));
        data.setZipcode(row.getString("zipcode"));
        data.setTemperature(row.getDouble("temperature"));
        data.setHumidity(row.getInteger("humidity"));
        data.setDescription(row.getString("description"));

        promise.complete(data);
      });
    });

    return promise.future();
  }

  // 🔹 Update weather data by city name
  @Override
  public Future<Void> updateWeatherByCity(WeatherData data) {

    LOGGER.info("Updating weather data for city: " + data.getCityName());


    Promise<Void> promise = Promise.promise();

    String sql = "UPDATE weather_data SET " +
      "temperature = " + data.getTemperature() + ", " +
      "humidity = " + data.getHumidity() + ", " +
      "description = '" + data.getDescription() + "', " +
      "created_at = CURRENT_TIMESTAMP " +
      "WHERE city_name = '" + data.getCityName() + "'";

    client.getConnection(ar -> {

      if (ar.failed()) {
        LOGGER.error("Failed to get MySQL connection", ar.cause());
        promise.fail(ar.cause());
        return;
      }

      SqlConnection conn = ar.result();

      conn.query(sql).execute(res -> {

        conn.close();

        if (res.failed()) {
          LOGGER.error("Failed to get MySQL connection", res.cause());
          promise.fail(res.cause());
        } else {
          promise.complete();
        }
      });
    });

    return promise.future();
  }

  // Escape single quotes to avoid SQL breaking
  @Override
  public String escape(String value) {
    return value.replace("'", "''");
  }
}
