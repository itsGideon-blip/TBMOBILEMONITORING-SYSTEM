package com.example.tbmonitoringsystem;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class HomeFragment extends Fragment {

    private TextView welcomeTextView, lastVisitTextView, bloodTypeTextview, ageTextview, userNameTextView;
    private ImageView userImageView;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View rootView = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize Views
        welcomeTextView = rootView.findViewById(R.id.welcomeText);
        userNameTextView = rootView.findViewById(R.id.userName);
        lastVisitTextView = rootView.findViewById(R.id.lastVisit);
        bloodTypeTextview = rootView.findViewById(R.id.bloodType);
        ageTextview = rootView.findViewById(R.id.age);
        userImageView = rootView.findViewById(R.id.userImage);

        // Fetch user data from Firebase
        fetchUserData();

        return rootView;
    }

    private void fetchUserData() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();

        if (currentUser != null) {
            String uid = currentUser.getUid(); // Get the current user's UID
            DatabaseReference databaseReference = FirebaseDatabase.getInstance()
                    .getReference("UserData")
                    .child(uid);

            // Fetch user data
            databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        String userName = snapshot.child("name").getValue(String.class);
                        String lastVisit = snapshot.child("lastVisit").getValue(String.class);
                        String role = snapshot.child("role").getValue(String.class);
                        String age = snapshot.child("age").getValue(String.class);
                        String bloodType = snapshot.child("bloodType").getValue(String.class);

                        // Log values to ensure they are not null
                        Log.d("HomeFragment", "userName: " + userName);
                        Log.d("HomeFragment", "lastVisit: " + lastVisit);
                        Log.d("HomeFragment", "role: " + role);
                        Log.d("HomeFragment", "age: " + age);
                        Log.d("HomeFragment", "bloodType: " + bloodType);

                        // Update UI with the fetched data
                        updateUI(userName, lastVisit, role, age, bloodType);
                    } else {
                        Toast.makeText(getContext(), "User data not found!", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Toast.makeText(getContext(), "Failed to fetch data: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            Toast.makeText(getContext(), "User not logged in!", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateUI(String userName, String lastVisit, String role, String age, String bloodType) {
        // Set the data to the respective TextViews
        welcomeTextView.setText("Welcome, " + userName);
        userNameTextView.setText(userName);
        lastVisitTextView.setText(lastVisit);
        bloodTypeTextview.setText(bloodType);
        ageTextview.setText(age);

        // Set default profile image (replace with a default drawable resource)
        userImageView.setImageResource(R.drawable.profile_image); // Replace with your default image drawable
    }
}
