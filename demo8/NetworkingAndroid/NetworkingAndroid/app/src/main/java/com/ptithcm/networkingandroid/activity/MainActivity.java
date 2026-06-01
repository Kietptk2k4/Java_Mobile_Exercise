package com.ptithcm.networkingandroid.activity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.ptithcm.networkingandroid.R;
import com.ptithcm.networkingandroid.adapter.WeatherAdapter;
import com.ptithcm.networkingandroid.model.WeatherForecast;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView txtCityName, txtTemperature, txtCityTemperature;
    private EditText edtSearch;
    private ImageView imgSearch, imgSeasonForecast;
    private ListView lvWeatherForecast;
    private ArrayList<WeatherForecast> weatherForecastList;
    private WeatherAdapter weatherAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        
        imgSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cityName = edtSearch.getText().toString();
                if (!cityName.isEmpty()) {
                    getWeatherData(cityName);
                } else {
                    Toast.makeText(MainActivity.this, "Please enter city name", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Default city
        getWeatherData("Saigon");
    }

    private void initViews() {
        txtCityName = findViewById(R.id.txtCityName);
        txtTemperature = findViewById(R.id.txtTemperature);
        txtCityTemperature = findViewById(R.id.txtCityTemperature);
        edtSearch = findViewById(R.id.editTextTextPersonName);
        imgSearch = findViewById(R.id.imgSearch);
        imgSeasonForecast = findViewById(R.id.imgSeasonForecast);
        lvWeatherForecast = findViewById(R.id.lvWeatherForecast);

        weatherForecastList = new ArrayList<>();
        weatherAdapter = new WeatherAdapter(this, R.layout.layout_weather_items, weatherForecastList);
        lvWeatherForecast.setAdapter(weatherAdapter);
    }

    private void getWeatherData(String cityName) {
        String url = "https://api.weatherapi.com/v1/forecast.json?key=fc8f4188ad3f48d8a10132707221212&q=" + cityName + "&days=1&aqi=no&alerts=no";

        RequestQueue queue = Volley.newRequestQueue(this);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // Location info
                            JSONObject location = response.getJSONObject("location");
                            String name = location.getString("name");
                            txtCityName.setText(name);

                            // Current weather
                            JSONObject current = response.getJSONObject("current");
                            String temp = current.getString("temp_c");
                            txtTemperature.setText(temp + "°C");

                            JSONObject condition = current.getJSONObject("condition");
                            String conditionText = condition.getString("text");
                            String conditionIcon = condition.getString("icon");
                            txtCityTemperature.setText(conditionText);
                            Picasso.get().load("https:" + conditionIcon).into(imgSeasonForecast);

                            // Forecast list
                            weatherForecastList.clear();
                            JSONObject forecast = response.getJSONObject("forecast");
                            JSONArray forecastday = forecast.getJSONArray("forecastday");
                            JSONObject day0 = forecastday.getJSONObject(0);
                            JSONArray hour = day0.getJSONArray("hour");

                            for (int i = 0; i < hour.length(); i++) {
                                JSONObject hourObj = hour.getJSONObject(i);
                                String time = hourObj.getString("time");
                                String hourTemp = hourObj.getString("temp_c");
                                String wind = hourObj.getString("wind_kph");
                                JSONObject hourCondition = hourObj.getJSONObject("condition");
                                String hourIcon = hourCondition.getString("icon");

                                weatherForecastList.add(new WeatherForecast(time, hourTemp, hourIcon, wind));
                            }
                            weatherAdapter.notifyDataSetChanged();

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Toast.makeText(MainActivity.this, "Error fetching weather data", Toast.LENGTH_SHORT).show();
                Log.e("WeatherAPI", "Error: " + error.getMessage());
            }
        });

        queue.add(jsonObjectRequest);
    }
}
