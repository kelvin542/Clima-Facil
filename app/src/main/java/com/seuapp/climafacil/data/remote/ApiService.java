package com.seuapp.climafacil.data.remote;

import com.seuapp.climafacil.data.model.WeatherResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("weather")
    Call<WeatherResponse> getWeather(
        @Query("format") String format,
        @Query("city_name") String cityName,
        @Query("key") String key
    );
}
