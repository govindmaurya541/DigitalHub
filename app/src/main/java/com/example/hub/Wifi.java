package com.example.hub;

import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Wifi extends AppCompatActivity {

    private Switch sw;
    private TextView txtStatus;
    private WifiManager wifiManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Make sure your XML file is activity_wifi.xml
        setContentView(R.layout.activity_wifi);

        sw = findViewById(R.id.switchWifi);
        txtStatus = findViewById(R.id.txtStatus);

        wifiManager = (WifiManager) getApplicationContext().getSystemService(WIFI_SERVICE);

        if (wifiManager == null) {
            txtStatus.setText("Wi-Fi Not Supported");
            sw.setEnabled(false);
            return;
        }

        updateWifiStatus();

        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    // Android 10+ cannot enable/disable Wi-Fi directly
                    Intent intent = new Intent(Settings.Panel.ACTION_WIFI);
                    startActivity(intent);
                } else {
                    // Android 9 and below
                    wifiManager.setWifiEnabled(isChecked);
                    updateWifiStatus();
                }
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateWifiStatus();
    }

    private void updateWifiStatus() {

        if (wifiManager == null) return;

        boolean enabled = wifiManager.isWifiEnabled();

        sw.setOnCheckedChangeListener(null);

        sw.setChecked(enabled);

        txtStatus.setText(enabled ? "ON" : "OFF");

        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    Intent intent = new Intent(Settings.Panel.ACTION_WIFI);
                    startActivity(intent);
                } else {
                    wifiManager.setWifiEnabled(isChecked);
                    txtStatus.setText(isChecked ? "ON" : "OFF");
                }
            }
        });
    }
}