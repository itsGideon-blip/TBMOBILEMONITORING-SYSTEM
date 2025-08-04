package com.example.tbmonitoringsystem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;

public class FormActivity extends AppCompatActivity {

    private CheckBox medication1, medication2, medication3;
    private EditText timeInput1, timeInput2, timeInput3;
    private EditText tabletCount1, tabletCount2, tabletCount3;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        // Initialize Views
        medication1 = findViewById(R.id.medication1);
        medication2 = findViewById(R.id.medication2);
        medication3 = findViewById(R.id.medication3);

        timeInput1 = findViewById(R.id.timeInput1);
        timeInput2 = findViewById(R.id.timeInput2);
        timeInput3 = findViewById(R.id.timeInput3);

        tabletCount1 = findViewById(R.id.tabletCount1);
        tabletCount2 = findViewById(R.id.tabletCount2);
        tabletCount3 = findViewById(R.id.tabletCount3);

        submitButton = findViewById(R.id.submitButton);

        // Set Submit Button Click Listener
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSubmit();
            }
        });
    }

    private void handleSubmit() {
        // Store the medication details in a list
        ArrayList<String> medicationsTaken = new ArrayList<>();
        HashMap<String, String> medicationDetails = new HashMap<>();

        // Check and collect data for Medication 1
        if (medication1.isChecked()) {
            String time = timeInput1.getText().toString().trim();
            String count = tabletCount1.getText().toString().trim();

            if (!time.isEmpty() && !count.isEmpty()) {
                medicationsTaken.add("Rifampicin");
                medicationDetails.put("Rifampicin", "Time: " + time + ", Tablets: " + count);
            } else {
                showToast("Please provide time and tablet count for Rifampicin.");
                return;
            }
        }

        // Check and collect data for Medication 2
        if (medication2.isChecked()) {
            String time = timeInput2.getText().toString().trim();
            String count = tabletCount2.getText().toString().trim();

            if (!time.isEmpty() && !count.isEmpty()) {
                medicationsTaken.add("Isoniazid");
                medicationDetails.put("Isoniazid", "Time: " + time + ", Tablets: " + count);
            } else {
                showToast("Please provide time and tablet count for Isoniazid.");
                return;
            }
        }

        // Check and collect data for Medication 3
        if (medication3.isChecked()) {
            String time = timeInput3.getText().toString().trim();
            String count = tabletCount3.getText().toString().trim();

            if (!time.isEmpty() && !count.isEmpty()) {
                medicationsTaken.add("Pyrazinamide");
                medicationDetails.put("Pyrazinamide", "Time: " + time + ", Tablets: " + count);
            } else {
                showToast("Please provide time and tablet count for Pyrazinamide.");
                return;
            }
        }

        // Validate if at least one medication is selected
        if (medicationsTaken.isEmpty()) {
            showToast("Please select at least one medication.");
        } else {
            // Display a summary of medications taken
            StringBuilder summary = new StringBuilder("Medications Taken:\n");
            for (String medication : medicationsTaken) {
                summary.append("- ").append(medication).append(": ").append(medicationDetails.get(medication)).append("\n");
            }
            showToast(summary.toString());
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
