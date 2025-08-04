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
import com.example.tbmonitoringsystem.R;

public class ViewReportFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_view_report, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Example: Dynamic data binding to the layout views
        TextView visitsTextView = view.findViewById(R.id.visitsTextView);
        TextView diagnosisTextView = view.findViewById(R.id.diagnosisTextView);
        TextView treatmentTextView = view.findViewById(R.id.treatmentTextView);
        TextView medicationTextView = view.findViewById(R.id.medicationTextView);

        // Dummy data - replace with actual data source logic
        int numberOfVisits = 5;
        String lastDiagnosis = "Tuberculosis";
        String treatmentPlan = "6-month TB treatment";
        String medications = "Rifampicin, Isoniazid";

        // Set text dynamically
        visitsTextView.setText(getString(R.string.visits_text, numberOfVisits));
        diagnosisTextView.setText(getString(R.string.diagnosis_text, lastDiagnosis));
        treatmentTextView.setText(getString(R.string.treatment_text, treatmentPlan));
        medicationTextView.setText(getString(R.string.medication_text, medications));
    }
}
