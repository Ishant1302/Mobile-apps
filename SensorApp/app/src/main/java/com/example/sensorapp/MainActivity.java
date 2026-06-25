package com.example.sensorapp;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity implements SensorEventListener {
    private SensorManager sensorManager;
    private Sensor accelerometer, proximity, light;
    private TextView xValue, yValue, zValue;
    private TextView proximityValue, proximityStatus;
    private TextView lightValue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_main);
            xValue = findViewById(R.id.xValue);
            yValue = findViewById(R.id.yValue);
            zValue = findViewById(R.id.zValue);
            proximityValue = findViewById(R.id.proximityValue);
            proximityStatus = findViewById(R.id.proximityStatus);
            lightValue = findViewById(R.id.lightValue);
            sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
            if (sensorManager != null) {
                accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
                proximity = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);
                light = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
            } else {
                Toast.makeText(this, "Sensor Manager not available", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        if (sensorManager != null) {
            if (accelerometer != null)
                sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
            if (proximity != null)
                sensorManager.registerListener(this, proximity, SensorManager.SENSOR_DELAY_NORMAL);
            if (light != null)
                sensorManager.registerListener(this, light, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }
    @Override
    protected void onPause() {
        super.onPause();
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }
    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event == null || event.sensor == null) return;
        switch (event.sensor.getType()) {
            case Sensor.TYPE_ACCELEROMETER:
                if (xValue != null && yValue != null && zValue != null) {
                    xValue.setText("X: " + String.format("%.2f", event.values[0]) + " m/s²");
                    yValue.setText("Y: " + String.format("%.2f", event.values[1]) + " m/s²");
                    zValue.setText("Z: " + String.format("%.2f", event.values[2]) + " m/s²");
                }
                break;
            case Sensor.TYPE_PROXIMITY:
                if (proximityValue != null && proximityStatus != null) {
                    float distance = event.values[0];
                    proximityValue.setText("Distance: " + distance + " cm");

                    if (distance == 0) {
                        proximityStatus.setText("Status: Near");
                    } else {
                        proximityStatus.setText("Status: Far");
                    }
                }
                break;
            case Sensor.TYPE_LIGHT:
                if (lightValue != null) {
                    lightValue.setText("Intensity: " + String.format("%.2f", event.values[0]) + " lx");
                }
                break;
        }
    }
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
