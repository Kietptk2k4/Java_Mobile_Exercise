package com.example.demogridviewnangcao;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class PictureActivity extends AppCompatActivity {

    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_picture);

        imageView = findViewById(R.id.imageView);

        // Nhận dữ liệu từ MainActivity
        Intent intent = getIntent();
        Bundle bundle = intent.getBundleExtra("data");

        if (bundle != null) {
            // Lấy đối tượng HinhAnh ra (phải ép kiểu về HinhAnh)
            HinhAnh hinhAnh = (HinhAnh) bundle.getSerializable("ha");
            if (hinhAnh != null) {
                imageView.setImageResource(hinhAnh.getHinh());
            }
        }
    }

    // Hàm xử lý sự kiện nút Back (được gọi từ XML android:onClick="BackActivity")
    public void BackActivity(View view) {
        finish(); // Đóng màn hình hiện tại
    }
}
