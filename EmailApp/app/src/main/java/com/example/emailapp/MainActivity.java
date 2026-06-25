package com.example.emailapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // ✅ DECLARE VARIABLES HERE
    LinearLayout inboxLayout, composeLayout;
    Button fab, sendBtn;
    EditText email, subject, message;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ✅ LINK XML IDS
        inboxLayout = findViewById(R.id.inboxLayout);
        composeLayout = findViewById(R.id.composeLayout);
        fab = findViewById(R.id.fab);

        email = findViewById(R.id.email);
        subject = findViewById(R.id.subject);
        message = findViewById(R.id.message);
        sendBtn = findViewById(R.id.sendBtn);

        // ✅ FAB → OPEN COMPOSE
        fab.setOnClickListener(v -> {
            inboxLayout.setVisibility(View.GONE);
            composeLayout.setVisibility(View.VISIBLE);
        });

        // ✅ SEND EMAIL
        sendBtn.setOnClickListener(v -> {
            String to = email.getText().toString();
            String sub = subject.getText().toString();
            String msg = message.getText().toString();

            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("message/rfc822");
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{to});
            intent.putExtra(Intent.EXTRA_SUBJECT, sub);
            intent.putExtra(Intent.EXTRA_TEXT, msg);

            startActivity(Intent.createChooser(intent, "Send Email"));
        });
    }
}