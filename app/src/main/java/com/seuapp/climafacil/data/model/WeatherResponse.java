package com.seuapp.climafacil.data.model;

import java.util.List;

public class WeatherResponse {
    public Results results;

    public static class Results {
        public String city;
        public String description;
        public double temp;
        public Double latitude;
        public Double longitude;
        public List<Forecast> forecast;
    }

    public static class Forecast {
        public String date;
        public String weekday;
        public int max;
        public int min;
        public String description;
        public String condition;
    }
}
