package com.ptithcm.networkingandroid.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.ptithcm.networkingandroid.R;
import com.ptithcm.networkingandroid.model.WeatherForecast;
import com.squareup.picasso.Picasso;

import java.util.List;

public class WeatherAdapter extends ArrayAdapter<WeatherForecast> {
    private Context context;
    private int resource;
    private List<WeatherForecast> weatherForecastList;

    public WeatherAdapter(Context context, int resource, List<WeatherForecast> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
        this.weatherForecastList = objects;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(resource, parent, false);
        }

        WeatherForecast weatherForecast = weatherForecastList.get(position);

        TextView txtTimeForecast = convertView.findViewById(R.id.txtTimeForecast);
        ImageView imgForecast = convertView.findViewById(R.id.imgForecast);
        TextView txtTemperatureForecast = convertView.findViewById(R.id.txtTemperatureForecast);
        TextView txtWindForecast = convertView.findViewById(R.id.txtWindForecast);

        txtTimeForecast.setText(weatherForecast.getTime());
        txtTemperatureForecast.setText(weatherForecast.getTemperature() + "°C");
        txtWindForecast.setText(weatherForecast.getWind() + " km/h");

        Picasso.get().load("https:" + weatherForecast.getIcon()).into(imgForecast);

        return convertView;
    }
}
