package com.example.broadcastreceiverdemo.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class CustomReceiver extends BroadcastReceiver {

    public static final String CUSTOM_ACTION =
            "com.example.broadcastreceiverdemo.CUSTOM";
    public static final String EXTRA_MESSAGE = "message";

    public interface OnCustomBroadcastListener {

        void onCustomBroadcastReceived(String message);
    }

    private OnCustomBroadcastListener listener;

    public CustomReceiver(OnCustomBroadcastListener listener) {

        this.listener = listener;
    }

    @Override
    public void onReceive(Context context,
                          Intent intent) {

        String message =
                intent.getStringExtra(EXTRA_MESSAGE);

        listener.onCustomBroadcastReceived(message);
    }
}
