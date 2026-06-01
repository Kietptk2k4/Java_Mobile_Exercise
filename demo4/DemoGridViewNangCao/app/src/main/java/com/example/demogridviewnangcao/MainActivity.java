package com.example.demogridviewnangcao;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<HinhAnh> arrayHinhAnh;
    GridView gridView;
    HinhAnhAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridView = findViewById(R.id.gvHinhanh);
        arrayHinhAnh = new ArrayList<>();

        // Thêm dữ liệu mẫu
        arrayHinhAnh.add(new HinhAnh(R.drawable.android1, "Hình 1"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android2, "Hình 2"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android3, "Hình 3"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android4, "Hình 4"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android5, "Hình 5"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android6, "Hình 6"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android7, "Hình 7"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android8, "Hình 8"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.android9, "Hình 9"));

        adapter = new HinhAnhAdapter(this, R.layout.dong_hinh_anh, arrayHinhAnh);
        gridView.setAdapter(adapter);

        // Bắt sự kiện click vào từng hình
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                // Lấy đối tượng tại vị trí click
                HinhAnh hinhAnh = arrayHinhAnh.get(i);

                Intent intent = new Intent(MainActivity.this, PictureActivity.class);

                // Đóng gói dữ liệu vào Bundle
                Bundle bundle = new Bundle();
                bundle.putSerializable("ha", hinhAnh);

                intent.putExtra("data", bundle);
                startActivity(intent);
            }
        });
    }
}