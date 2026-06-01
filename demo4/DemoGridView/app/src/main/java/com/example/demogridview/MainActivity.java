package com.example.demogridview;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    GridView gridView;
    String[] arrayName = {
            "A", "B", "C", "D", "E", "F", "G", "H", "I",
            "J", "K", "L", "M", "N", "O", "P", "Q", "R",
            "S", "T", "U", "V", "W", "X", "Y", "Z"
    };

    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Ánh xạ GridView
        gridView = findViewById(R.id.gvTen);

        // 2. Khởi tạo Adapter
        // Sử dụng layout có sẵn của Android (simple_list_item_1) để hiển thị từng ô chữ
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, arrayName);

        // 3. Gán Adapter cho GridView
        gridView.setAdapter(adapter);
    }
}