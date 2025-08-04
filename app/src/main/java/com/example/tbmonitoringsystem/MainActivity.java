package com.example.tbmonitoringsystem;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize BottomNavigationView
        bottomNavigationView = findViewById(R.id.bottomnavView);

        // Set the initial fragment to HomeFragment
        replaceFragment(new HomeFragment());

        // Set navigation item selection listener
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.homeButton) {
                replaceFragment(new HomeFragment());
                Toast.makeText(MainActivity.this, "Home Selected", Toast.LENGTH_SHORT).show();
            } else if (itemId == R.id.inquiriesButton) {
                replaceFragment(new InquiryFragment());
                Toast.makeText(MainActivity.this, "Inquiries Selected", Toast.LENGTH_SHORT).show();
            } else if (itemId == R.id.viewReportButton) {
               replaceFragment(new ViewReportFragment());
                Toast.makeText(MainActivity.this, "View Report Selected", Toast.LENGTH_SHORT).show();
            } else if (itemId == R.id.callCentreButton) {
                replaceFragment(new CallCentreFragment());
                Toast.makeText(MainActivity.this, "Call Centre Selected", Toast.LENGTH_SHORT).show();
            } else if (itemId == R.id.updatesButton) {
                replaceFragment(new UpdatesFragment());
                Toast.makeText(MainActivity.this, "Updates Selected", Toast.LENGTH_SHORT).show();
            }

            return true;
        });
    }

    // Method to replace fragments
    private void replaceFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.contentPlaceholder, fragment) // Replace with your fragment container ID
                .commit();
    }
}
