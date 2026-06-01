package com.example.demolistviewnangcao;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class CityAdapter extends BaseAdapter {

    private Context context;
    private int layout;
    private List<City> cityList;

    public CityAdapter(Context context, int layout, List<City> cityList) {
        this.context = context;
        this.layout = layout;
        this.cityList = cityList;
    }

    @Override
    public int getCount() {
        return cityList.size();
    }

    @Override
    public Object getItem(int i) {
        return cityList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    private class ViewHolder {
        TextView txtTen, txtLink;
        ImageView imgHinh;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder holder;

        if (view == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            view = inflater.inflate(layout, null);

            holder = new ViewHolder();

            holder.txtTen = view.findViewById(R.id.txtTen);
            holder.txtLink = view.findViewById(R.id.txtLink);
            holder.imgHinh = view.findViewById(R.id.imgHinh);
            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }


        City city = cityList.get(i);
        holder.txtTen.setText(city.getNameCity());
        holder.txtLink.setText(city.getLinkWiki());
        holder.imgHinh.setImageResource(city.getHinh());

        return view;
    }
}
