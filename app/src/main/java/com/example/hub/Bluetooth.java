package com.example.hub;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.util.Set;

public class Bluetooth extends AppCompatActivity {

    Button btnOn, btnOff, btnDiscover, btnPaired;
    BluetoothAdapter ba;

    ActivityResultLauncher<Intent> enableBtLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Change this only if your XML file is activity_bluetooth.xml
        setContentView(R.layout.activity_bluetooth);

        btnOn = findViewById(R.id.btnOn);
        btnOff = findViewById(R.id.btnOff);
        btnDiscover = findViewById(R.id.btnDiscover);
        btnPaired = findViewById(R.id.btnPaired);

        ba = BluetoothAdapter.getDefaultAdapter();

        if (ba == null) {
            Toast.makeText(this, "Bluetooth not supported", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        enableBtLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (checkPermission() && ba.isEnabled()) {
                        Toast.makeText(Bluetooth.this,
                                "Bluetooth Enabled",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(Bluetooth.this,
                                "Bluetooth Not Enabled",
                                Toast.LENGTH_SHORT).show();
                    }
                });

        // TURN ON
        btnOn.setOnClickListener(v -> {

            if (!checkPermission()) {
                requestPermission();
                return;
            }

            if (!ba.isEnabled()) {
                Intent intent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                enableBtLauncher.launch(intent);
            } else {
                Toast.makeText(Bluetooth.this,
                        "Bluetooth Already ON",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // TURN OFF
        btnOff.setOnClickListener(v -> {

            if (!checkPermission()) {
                requestPermission();
                return;
            }

            if (ba.isEnabled()) {

                Intent intent = new Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS);
                startActivity(intent);

                Toast.makeText(Bluetooth.this,
                        "Please turn OFF Bluetooth from Settings",
                        Toast.LENGTH_LONG).show();

            } else {

                Toast.makeText(Bluetooth.this,
                        "Bluetooth Already OFF",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // DISCOVERABLE
        btnDiscover.setOnClickListener(v -> {

            if (!checkPermission()) {
                requestPermission();
                return;
            }

            Intent intent = new Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE);
            intent.putExtra(BluetoothAdapter.EXTRA_DISCOVERABLE_DURATION, 5);
            startActivity(intent);
        });

        // PAIRED DEVICES
        btnPaired.setOnClickListener(v -> {

            if (!checkPermission()) {
                requestPermission();
                return;
            }

            Set<BluetoothDevice> devices = ba.getBondedDevices();

            if (devices != null && !devices.isEmpty()) {

                StringBuilder builder = new StringBuilder();

                for (BluetoothDevice device : devices) {

                    builder.append("Name : ")
                            .append(device.getName())
                            .append("\nAddress : ")
                            .append(device.getAddress())
                            .append("\n\n");
                }

                Toast.makeText(Bluetooth.this,
                        builder.toString(),
                        Toast.LENGTH_LONG).show();

            } else {

                Toast.makeText(Bluetooth.this,
                        "No Paired Devices",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean checkPermission() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            return ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.BLUETOOTH_CONNECT
            ) == PackageManager.PERMISSION_GRANTED;
        }

        return true;
    }

    private void requestPermission() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.BLUETOOTH_CONNECT,
                            Manifest.permission.BLUETOOTH_SCAN
                    },
                    100
            );
        }
    }
}