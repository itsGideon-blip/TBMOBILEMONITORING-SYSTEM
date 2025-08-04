package com.example.tbmonitoringsystem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class AddReminderActivity extends AppCompatActivity {

    private EditText titleEditText;
    private EditText descriptionEditText;
    private EditText dateEditText;
    private Button saveButton;

    // Firebase Database Reference
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_reminder);

        // Initialize Firebase
        databaseReference = FirebaseDatabase.getInstance().getReference("Reminders");

        // Initialize views
        titleEditText = findViewById(R.id.titleEditText);
        descriptionEditText = findViewById(R.id.descriptionEditText);
        dateEditText = findViewById(R.id.dateEditText);
        saveButton = findViewById(R.id.saveButton);

        // Save button click listener
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = titleEditText.getText().toString().trim();
                String description = descriptionEditText.getText().toString().trim();
                String date = dateEditText.getText().toString().trim();

                if (title.isEmpty() || description.isEmpty() || date.isEmpty()) {
                    Toast.makeText(AddReminderActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    saveReminderToFirebase(title, description, date);
                }
            }
        });
    }

    private void saveReminderToFirebase(String title, String description, String date) {
        // Generate a unique key for each reminder
        String reminderId = databaseReference.push().getKey();

        // Create a HashMap to store reminder details
        HashMap<String, Object> reminderMap = new HashMap<>();
        reminderMap.put("id", reminderId);
        reminderMap.put("title", title);
        reminderMap.put("description", description);
        reminderMap.put("date", date);

        // Save to Firebase
        databaseReference.child(reminderId).setValue(reminderMap)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(AddReminderActivity.this, "Reminder saved successfully", Toast.LENGTH_SHORT).show();
                        finish(); // Close the activity
                    } else {
                        Toast.makeText(AddReminderActivity.this, "Failed to save reminder", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
