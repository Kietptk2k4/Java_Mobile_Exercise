package com.example.demolistviewnangcao;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView lvCity;
    ArrayList<City> cityArrayList;
    CityAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Ánh xạ ListView
        lvCity = findViewById(R.id.lvCity);

        // 2. Khởi tạo dữ liệu
        cityArrayList = new ArrayList<>();
        // Lưu ý: R.drawable.newyork phải khớp với tên ảnh bạn chép vào ở Bước 1
        cityArrayList.add(new City("New York", R.drawable.newyork, "http://newyork.com"));
        cityArrayList.add(new City("Paris", R.drawable.paris, "http://paris.com"));
        cityArrayList.add(new City("Rome", R.drawable.rome, "http://rome.com"));

        // 3. Khởi tạo Adapter
        adapter = new CityAdapter(this, R.layout.dong_thanh_pho, cityArrayList);

        // 4. Gán Adapter cho ListView
        lvCity.setAdapter(adapter);

        // 5. Bắt sự kiện click
        lvCity.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(MainActivity.this, "Bạn chọn: " + cityArrayList.get(i).getNameCity(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}