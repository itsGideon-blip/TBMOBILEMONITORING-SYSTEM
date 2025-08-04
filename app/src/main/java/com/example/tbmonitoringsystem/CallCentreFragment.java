package com.example.tbmonitoringsystem;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class CallCentreFragment extends Fragment {

    private TextView title, hotlineLabel, hotlineNumbers, ambulanceLabel, ambulanceNumbers;
    private ImageView emergencyIcon, ambulanceIcon;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_call_centre, container, false);

        // Initialize the views
        title = view.findViewById(R.id.title);
        hotlineLabel = view.findViewById(R.id.hotline_label);
        hotlineNumbers = view.findViewById(R.id.hotline_numbers);
        ambulanceLabel = view.findViewById(R.id.ambulance_label);
        ambulanceNumbers = view.findViewById(R.id.ambulance_numbers);
        emergencyIcon = view.findViewById(R.id.emergency_icon);
        ambulanceIcon = view.findViewById(R.id.ambulance_icon);

        // Set dynamic data if needed (can be loaded from a database or API)
        setContactInformation();

        return view;
    }

    private void setContactInformation() {
        // Set title
        title.setText("Emergency Contact Information");

        // Set hotline section
        hotlineLabel.setText("Hotline:");
        hotlineNumbers.setText("0900 620 800\n1199\n(254) 0800 723 253\n(254) 710 633 855");

        // Set ambulance hotline section
        ambulanceLabel.setText("Ambulance Hotline:");
        ambulanceNumbers.setText("020 272 6300\n272 6450\n620 374 3858");
    }
}
