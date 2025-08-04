package com.example.tbmonitoringsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class InquiryFragment extends Fragment {

    private LinearLayout chatButton;
    private LinearLayout formButton;
    private LinearLayout resourcesButton;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_inquiry, container, false); // Correct layout for Fragment

        // Initialize the buttons
        chatButton = view.findViewById(R.id.chatButton);
        formButton = view.findViewById(R.id.formButton);
        resourcesButton = view.findViewById(R.id.resourcesButton);

        // Chat Button click listener
        chatButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the chat activity
                Intent chatIntent = new Intent(getActivity(), ChatActivity.class);
                startActivity(chatIntent);
            }
        });

        // Form Button click listener
        formButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the inquiry form activity
                Intent formIntent = new Intent(getActivity(), FormActivity.class);
                startActivity(formIntent);
            }
        });

        // Resources Button click listener
        resourcesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ResourcesActivity.class);
                startActivity(intent);
                // Navigate to a new activity with resources or show a Toast for now
                showResources();
            }
        });

        return view;
    }

    private void showResources() {
        // Here, you can either start a new activity with resources or show a dialog

        // For now, show a simple Toast as a placeholder
        Toast.makeText(getActivity(), "Opening Resources Section", Toast.LENGTH_SHORT).show();

        // If you want to navigate to another activity with resources:
        // Intent resourcesIntent = new Intent(getActivity(), ResourcesActivity.class);
        // startActivity(resourcesIntent);
    }
}
