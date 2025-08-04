package com.example.tbmonitoringsystem;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ResourcesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ResourceAdapter resourceAdapter;
    private List<Resource> resourceList;
    private ProgressBar progressBar;

    // Firebase database reference
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resources);

        // Initialize RecyclerView and ProgressBar
        recyclerView = findViewById(R.id.resourcesRecyclerView);
        progressBar = findViewById(R.id.progressBar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize the list of resources
        resourceList = new ArrayList<>();
        resourceAdapter = new ResourceAdapter(this, resourceList);
        recyclerView.setAdapter(resourceAdapter);

        // Set item click listener to open URL in browser
        resourceAdapter.setOnItemClickListener(resource -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(resource.getLink()));
            startActivity(intent);
        });

        // Initialize Firebase Database reference
        databaseReference = FirebaseDatabase.getInstance().getReference("Resources");

        // Fetch data from Firebase
        fetchResources();
    }

    private void fetchResources() {
        progressBar.setVisibility(View.VISIBLE); // Show the ProgressBar while data is loading
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Log.d("ResourcesActivity", "Data fetched from Firebase");

                resourceList.clear(); // Clear the list before adding new data
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Resource resource = dataSnapshot.getValue(Resource.class);
                    if (resource != null) {
                        resourceList.add(resource); // Add the resource to the list
                        Log.d("ResourcesActivity", "Resource: " + resource.getTitle()); // Log the resource
                    }
                }

                if (resourceList.isEmpty()) {
                    Log.d("ResourcesActivity", "No resources found in Firebase.");
                }

                resourceAdapter.notifyDataSetChanged(); // Notify the adapter that data has changed
                progressBar.setVisibility(View.GONE); // Hide the ProgressBar after data is loaded
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Show an error message if data fetching fails
                Log.e("ResourcesActivity", "Failed to fetch data: " + error.getMessage());
                Toast.makeText(ResourcesActivity.this, "Failed to fetch data: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                progressBar.setVisibility(View.GONE); // Hide the ProgressBar if there's an error
            }
        });
    }
}
