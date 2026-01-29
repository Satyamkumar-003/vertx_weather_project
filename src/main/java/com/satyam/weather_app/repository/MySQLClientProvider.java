//package com.satyam.weather_app.repository;
//
//import io.vertx.core.Vertx;
//import io.vertx.mysqlclient.MySQLConnectOptions;
//import io.vertx.mysqlclient.MySQLPool;
//import io.vertx.sqlclient.PoolOptions;
//
////This creates ONE shared MySQL connection pool for the whole app.
////You reuse the pool ✅ (fast, safe, scalable)
//
//public class MySQLClientProvider {
//
//  private static MySQLPool client;
//
//  public static MySQLPool getClient(Vertx vertx) {
//
//    if (client == null) {
//
//      MySQLConnectOptions connectOptions = new MySQLConnectOptions()
//        .setHost("localhost")
//        .setPort(3306)
//        .setDatabase("weather_db")
//        .setUser("weather_user")
//        .setPassword("weather_pass");
//
//      PoolOptions poolOptions = new PoolOptions()
//        .setMaxSize(5);
//
//      client = MySQLPool.pool(vertx, connectOptions, poolOptions);
//    }
//
//    return client;
//  }
//}
