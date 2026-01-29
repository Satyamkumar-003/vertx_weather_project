package com.satyam.weather_app.model;

public class WeatherData {

  private String cityName;
  private Double latitude;
  private Double longitude;
  private String zipcode;
  private Double temperature;
  private Integer humidity;
  private String description;

  // this is for
//  Read JSON → mapTo(WeatherData.class)
//  Save to DB → pass WeatherData
//  Return response → encode WeatherData

  public WeatherData() {
    // Default constructor required for JSON mapping
  }

  public String getCityName() {
    return cityName;
  }

  public void setCityName(String cityName) {
    this.cityName = cityName;
  }

  public Double getLatitude() {
    return latitude;
  }

  public void setLatitude(Double latitude) {
    this.latitude = latitude;
  }

  public Double getLongitude() {
    return longitude;
  }

  public void setLongitude(Double longitude) {
    this.longitude = longitude;
  }

  public String getZipcode() {
    return zipcode;
  }

  public void setZipcode(String zipcode) {
    this.zipcode = zipcode;
  }

  public Double getTemperature() {
    return temperature;
  }

  public void setTemperature(Double temperature) {
    this.temperature = temperature;
  }

  public Integer getHumidity() {
    return humidity;
  }

  public void setHumidity(Integer humidity) {
    this.humidity = humidity;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }
}
