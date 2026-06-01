package com.example.broadcastreceiverdemo.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class NetworkChangeReceiver extends BroadcastReceiver {

    public interface OnNetworkChangeListener {
        void onNetworkChanged(boolean connected, String type);
    }

    private OnNetworkChangeListener listener;

    public NetworkChangeReceiver(OnNetworkChangeListener listener) {
        this.listener = listener;
    }

    @Override
    public void onReceive(Context context, Intent intent) {

        ConnectivityManager cm =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo network = cm.getActiveNetworkInfo();

        boolean connected = network != null && network.isConnected();

        String type = "No Network";

        if (connected) {

            if (network.getType() == ConnectivityManager.TYPE_WIFI)
                type = "WiFi";

            else
                type = "Mobile Data";
        }

        listener.onNetworkChanged(connected, type);
    }
}