
package com.example.broadcastreceiverdemo.activities;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.broadcastreceiverdemo.R;
import com.example.broadcastreceiverdemo.receivers.AirplaneModeReceiver;
import com.example.broadcastreceiverdemo.receivers.BatteryReceiver;
import com.example.broadcastreceiverdemo.receivers.CustomReceiver;
import com.example.broadcastreceiverdemo.receivers.NetworkChangeReceiver;

import java.text.DateFormat;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    private NetworkChangeReceiver networkReceiver;
    private BatteryReceiver batteryReceiver;
    private AirplaneModeReceiver airplaneReceiver;
    private CustomReceiver customReceiver;

    private TextView tvNetworkStatus;
    private TextView tvBatteryStatus;
    private TextView tvAirplaneStatus;
    private TextView tvLog;
    private EditText etMessage;
    private Button btnSendBroadcast;

    private final StringBuilder logBuilder = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();

        // Khởi tạo các Receiver với logic xử lý UI và Log
        networkReceiver = new NetworkChangeReceiver((connected, type) -> {
            String status = connected ? "Đã kết nối: " + type : "Mất kết nối mạng";
            tvNetworkStatus.setText(status);
            appendLog("[NETWORK] " + status);
        });

        batteryReceiver = new BatteryReceiver((level, charging, status) -> {
            String text = "Pin: " + level + "% | " + status;
            tvBatteryStatus.setText(text);
            appendLog("[BATTERY] " + text);
        });

        airplaneReceiver = new AirplaneModeReceiver(isOn -> {
            String status = isOn ? "BẬT" : "TẮT";
            tvAirplaneStatus.setText("Chế độ máy bay: " + status);
            appendLog("[AIRPLANE] Chế độ máy bay: " + status);
        });

        customReceiver = new CustomReceiver(message -> {
            appendLog("[CUSTOM] Nhận: " + message);
        });

        btnSendBroadcast.setOnClickListener(v -> {
            String message = etMessage.getText().toString().trim();
            if (!message.isEmpty()) {
                sendCustomBroadcast(message);
                etMessage.setText(""); // Xóa text sau khi gửi
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();

        IntentFilter networkFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        IntentFilter batteryFilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        IntentFilter airplaneFilter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        IntentFilter customFilter = new IntentFilter(CustomReceiver.CUSTOM_ACTION);

        ContextCompat.registerReceiver(this, networkReceiver, networkFilter, ContextCompat.RECEIVER_NOT_EXPORTED);
        ContextCompat.registerReceiver(this, batteryReceiver, batteryFilter, ContextCompat.RECEIVER_NOT_EXPORTED);
        ContextCompat.registerReceiver(this, airplaneReceiver, airplaneFilter, ContextCompat.RECEIVER_NOT_EXPORTED);
        
        ContextCompat.registerReceiver(this, customReceiver, customFilter, ContextCompat.RECEIVER_EXPORTED);

        appendLog("=== Tất cả receivers đã ĐĂNG KÝ ===");
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(networkReceiver);
        unregisterReceiver(batteryReceiver);
        unregisterReceiver(airplaneReceiver);
        unregisterReceiver(customReceiver);
        appendLog("=== Tất cả receivers đã HỦY ĐĂNG KÝ ===");
    }

    private void sendCustomBroadcast(String message) {
        Intent intent = new Intent(CustomReceiver.CUSTOM_ACTION);
        intent.putExtra(CustomReceiver.EXTRA_MESSAGE, message);
        intent.setPackage(getPackageName()); 
        sendBroadcast(intent);
    }

    private void initViews() {
        tvNetworkStatus = findViewById(R.id.tvNetworkStatus);
        tvBatteryStatus = findViewById(R.id.tvBatteryStatus);
        tvAirplaneStatus = findViewById(R.id.tvAirplaneStatus);
        tvLog = findViewById(R.id.tvLog);
        etMessage = findViewById(R.id.etMessage);
        btnSendBroadcast = findViewById(R.id.btnSendBroadcast);
    }

    private void appendLog(String message) {
        String time = DateFormat.getTimeInstance().format(new Date());
        logBuilder.insert(0, time + " - " + message + "\n");
        if (tvLog != null) {
            tvLog.setText(logBuilder.toString());
        }
    }
}
