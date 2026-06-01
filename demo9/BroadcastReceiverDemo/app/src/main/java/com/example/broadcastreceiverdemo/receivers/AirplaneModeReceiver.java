package com.example.broadcastreceiverdemo.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AirplaneModeReceiver extends BroadcastReceiver {

    public interface OnAirplaneModeListener {

        void onAirplaneModeChanged(boolean isOn);
    }

    private OnAirplaneModeListener listener;

    public AirplaneModeReceiver(OnAirplaneModeListener listener) {

        this.listener = listener;
    }

    @Override
    public void onReceive(Context context,
                          Intent intent) {

        boolean isOn =
                intent.getBooleanExtra("state",
                        false);

        listener.onAirplaneModeChanged(isOn);
    }
}