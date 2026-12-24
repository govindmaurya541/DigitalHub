package com.example.hub;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Torch extends AppCompatActivity {

    ImageView imgTorch;
    ImageButton btnPower;

    CameraManager cameraManager;
    String cameraId;

    boolean isTorchOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_torch);

        imgTorch = findViewById(R.id.imageView5);
        btnPower = findViewById(R.id.imageButton16);

        cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);

        try {
            cameraId = cameraManager.getCameraIdList()[0];
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }

        btnPower.setOnClickListener(v -> {

            try {

                if (!isTorchOn) {

                    cameraManager.setTorchMode(cameraId, true);

                    imgTorch.setImageResource(R.drawable.ln);
                    btnPower.setImageResource(R.drawable.on);

                    isTorchOn = true;

                } else {

                    cameraManager.setTorchMode(cameraId, false);

                    imgTorch.setImageResource(R.drawable.lf);
                    btnPower.setImageResource(R.drawable.off);

                    isTorchOn = false;
                }

            } catch (Exception e) {

                Toast.makeText(Torch.this,
                        "Torch not supported",
                        Toast.LENGTH_SHORT).show();
            }

        });

    }
}