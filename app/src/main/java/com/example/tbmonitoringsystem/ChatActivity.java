package com.example.tbmonitoringsystem;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {

    private ListView chatListView;
    private EditText messageInput;
    private ImageButton sendButton;
    private ArrayList<String> chatMessages;
    private ChatAdapter chatAdapter;
    private Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Initialize views
        chatListView = findViewById(R.id.chatListView);
        messageInput = findViewById(R.id.messageInput);
        sendButton = findViewById(R.id.sendButton);

        // Initialize chat messages list
        chatMessages = new ArrayList<>();
        chatAdapter = new ChatAdapter(this, chatMessages);
        chatListView.setAdapter(chatAdapter);

        // Initialize the handler
        handler = new Handler();

        // Handle send button click
        sendButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = messageInput.getText().toString().trim();
                if (!message.isEmpty()) {
                    // Add user message
                    chatMessages.add("You: " + message);
                    chatAdapter.notifyDataSetChanged();
                    chatListView.smoothScrollToPosition(chatMessages.size() - 1);

                    // Add automated response
                    chatMessages.add("Support: Hello, thanks for reaching out! Your specialist has been notified and will contact you shortly.");
                    chatAdapter.notifyDataSetChanged();
                    chatListView.smoothScrollToPosition(chatMessages.size() - 1);

                    // Schedule follow-up message
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            chatMessages.add("Support: I hope your issue was resolved. Reach out whenever you need help!");
                            chatAdapter.notifyDataSetChanged();
                            chatListView.smoothScrollToPosition(chatMessages.size() - 1);
                        }
                    }, 3000); // Delay of 3 seconds (3000 milliseconds)

                    // Clear input field
                    messageInput.setText("");
                }
            }
        });
    }
}
