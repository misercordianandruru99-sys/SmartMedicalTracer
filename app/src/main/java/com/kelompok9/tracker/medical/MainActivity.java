package com.kelompok9.tracker.medical;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName, etValue;
    RadioGroup radioGroup;
    Button btnProcess;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etValue = findViewById(R.id.etValue);
        radioGroup = findViewById(R.id.radioGroupDevice);
        btnProcess = findViewById(R.id.btnProcess);

        btnProcess.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String valueText = etValue.getText().toString().trim();

            if(name.isEmpty() || valueText.isEmpty()
                    || radioGroup.getCheckedRadioButtonId() == -1) {

                Toast.makeText(this,
                        "Semua input wajib diisi!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            double value = Double.parseDouble(valueText);

            int selectedId = radioGroup.getCheckedRadioButtonId();
            RadioButton selectedRadio = findViewById(selectedId);

            String deviceType = selectedRadio.getText().toString();

            String status = "Normal";

            if(deviceType.equals("Termometer Digital") && value > 37.5) {
                status = "Anomali";
            }
            else if(deviceType.equals("Oksimeter") && value < 95) {
                status = "Anomali";
            }
            else if(deviceType.equals("Tensimeter") && value > 130) {
                status = "Anomali";
            }

            MedicalRecord record = new MedicalRecord(
                    name,
                    deviceType,
                    value,
                    status
            );

            Log.d("DEBUGA_MEDICAL_APP",
                    "Nama: " + name +
                            ", Device: " + deviceType +
                            ", Value: " + value +
                            ", Status: " + status);

            Intent intent = new Intent(MainActivity.this,
                    DetailActivity.class);

            intent.putExtra("medical_data", record);

            startActivity(intent);

        });
    }
}