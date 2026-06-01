package com.example.broadcastreceiverdemo.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;

public class BatteryReceiver extends BroadcastReceiver {

    public interface OnBatteryChangeListener {

        void onBatteryChanged(int level,
                              boolean charging,
                              String status);
    }

    private OnBatteryChangeListener listener;

    public BatteryReceiver(OnBatteryChangeListener listener) {

        this.listener = listener;
    }

    @Override
    public void onReceive(Context context,
                          Intent intent) {

        int level =
                intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);

        int scale =
                intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);

        int percent =
                (int) ((level / (float) scale) * 100);

        int plugged =
                intent.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1);

        boolean charging =
                plugged != 0;

        String status =
                charging ? "Charging" : "Not Charging";

        listener.onBatteryChanged(percent,
                charging,
                status);
    }
}