package com.kelompok9.tracker.medical;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    TextView tvName, tvDevice, tvValue, tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvName = findViewById(R.id.tvName);
        tvDevice = findViewById(R.id.tvDevice);
        tvValue = findViewById(R.id.tvValue);
        tvStatus = findViewById(R.id.tvStatus);

        MedicalRecord record =
                getIntent().getParcelableExtra("medical_data");

        if(record != null) {

            tvName.setText("Nama Pasien : " +
                    record.getPatientName());

            tvDevice.setText("Alat Medis : " +
                    record.getDeviceType());

            tvValue.setText("Nilai : " +
                    record.getMeasurementValue());

            tvStatus.setText("Status : " +
                    record.getStatus());
        }
    }
}