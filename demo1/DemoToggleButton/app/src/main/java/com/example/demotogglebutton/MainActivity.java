package com.example.demotogglebutton;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ToggleButton toggleButton;
    LinearLayout linearLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linearLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        toggleButton = findViewById(R.id.toggleButton);
        linearLayout = findViewById(R.id.linearLayout);

        // Gắn listener cho ToggleButton (lắng nghe khi trạng thái bật/tắt thay đổi)
        toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {

            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                // Hàm này được gọi mỗi khi ToggleButton đổi trạng thái

                // compoundButton: chính là ToggleButton đang được thao tác
                // b: trạng thái hiện tại
                //    true  = bật (ON)
                //    false = tắt (OFF)

                if (b) {
                    // Nếu ToggleButton đang bật
                    // → đổi màu nền của LinearLayout thành màu xanh
                    linearLayout.setBackgroundColor(Color.GREEN);
                } else {
                    // Nếu ToggleButton đang tắt
                    // → đổi màu nền thành màu đỏ
                    linearLayout.setBackgroundColor(Color.RED);
                }
            }
        });
    }
}