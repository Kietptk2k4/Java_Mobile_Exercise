package com.example.demolistviewcoban;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Khai báo biến
    ArrayList<String> arrayMonhoc;
    ArrayAdapter<String> adapter;
    ListView lsView;
    Button btnThem, btnCapnhat;
    EditText editText;
    int pos = -1; // Biến lưu vị trí item đang chọn để cập nhật

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ View
        lsView = findViewById(R.id.lsView);
        btnThem = findViewById(R.id.btnThem);
        btnCapnhat = findViewById(R.id.btnCapnhat);
        editText = findViewById(R.id.edText);

        // Khởi tạo dữ liệu mẫu
        arrayMonhoc = new ArrayList<>();
        arrayMonhoc.add("Android");
        arrayMonhoc.add("Java");
        arrayMonhoc.add("PHP");
        arrayMonhoc.add("Python");
        arrayMonhoc.add("C++");

        // Gán Adapter cho ListView
        adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, arrayMonhoc);
        lsView.setAdapter(adapter);

        // 1. Chức năng THÊM
        btnThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String monHoc = editText.getText().toString();
                if (!monHoc.isEmpty()) {
                    arrayMonhoc.add(monHoc);
                    adapter.notifyDataSetChanged(); // Cập nhật lại giao diện
                    editText.setText(""); // Xóa trắng ô nhập
                }
            }
        });

        // 2. Sự kiện Click vào item (để lấy dữ liệu đưa lên ô nhập)
        lsView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                editText.setText(arrayMonhoc.get(i)); // Lấy text đổ lên EditText
                pos = i; // Lưu lại vị trí đang chọn
            }
        });

        // 3. Chức năng CẬP NHẬT
        btnCapnhat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Kiểm tra xem người dùng đã chọn item nào chưa (pos != -1)
                if (pos != -1) {
                    arrayMonhoc.set(pos, editText.getText().toString()); // Sửa dữ liệu tại vị trí pos
                    adapter.notifyDataSetChanged();
                    pos = -1; // Reset lại vị trí
                    editText.setText("");
                    Toast.makeText(MainActivity.this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Vui lòng chọn môn học để cập nhật", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 4. Chức năng XÓA (Nhấn giữ - Long Click)
        lsView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                Toast.makeText(MainActivity.this, "Đã xóa: " + arrayMonhoc.get(i), Toast.LENGTH_SHORT).show();
                arrayMonhoc.remove(i); // Xóa phần tử tại vị trí i
                adapter.notifyDataSetChanged();
                return false;
            }
        });
    }
}