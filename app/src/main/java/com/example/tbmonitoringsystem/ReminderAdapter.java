package com.example.tbmonitoringsystem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ReminderAdapter extends RecyclerView.Adapter<ReminderAdapter.ReminderViewHolder> {

    private Context context;
    private List<Reminder> reminderList;

    // Constructor to initialize context and list
    public ReminderAdapter(Context context, List<Reminder> reminderList) {
        this.context = context;
        this.reminderList = reminderList;
    }

    // ViewHolder creation
    @NonNull
    @Override
    public ReminderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_reminder, parent, false);
        return new ReminderViewHolder(view);
    }

    // Binding data to the ViewHolder
    @Override
    public void onBindViewHolder(@NonNull ReminderViewHolder holder, int position) {
        // Get the current reminder
        Reminder reminder = reminderList.get(position);

        // Populate the TextViews with reminder details
        if (reminder != null) {
            holder.titleTextView.setText(reminder.getTitle());
            holder.descriptionTextView.setText(reminder.getDescription());
            holder.dateTextView.setText(reminder.getDate());
        }
    }

    @Override
    public int getItemCount() {
        return reminderList == null ? 0 : reminderList.size();
    }

    // ViewHolder class to manage item views
    public static class ReminderViewHolder extends RecyclerView.ViewHolder {

        private final TextView titleTextView;
        private final TextView descriptionTextView;
        private final TextView dateTextView;

        public ReminderViewHolder(@NonNull View itemView) {
            super(itemView);

            // Initialize views
            titleTextView = itemView.findViewById(R.id.reminderTitle);
            descriptionTextView = itemView.findViewById(R.id.reminderDescription);
            dateTextView = itemView.findViewById(R.id.reminderDate);
        }
    }
}
