        inboxLayout = findViewById(R.id.inboxLayout);
        composeLayout = findViewById(R.id.composeLayout);
        fab = findViewById(R.id.fab);

        phoneNumber = findpackage com.example.smsapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

        public class MainActivity extends AppCompatActivity {

            LinearLayout inboxLayout, composeLayout;
            EditText phoneNumber, smsMessage;
            Button sendSmsBtn, fab;

            @Override
            protected void onCreate(Bundle savedInstanceState) {
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_main);

                // Link UI
                ViewById(R.id.phoneNumber);
        smsMessage = findViewById(R.id.smsMessage);
        sendSmsBtn = findViewById(R.id.sendSmsBtn);

        // ➕ Open compose screen
        fab.setOnClickListener(v -> {
            inboxLayout.setVisibility(View.GONE);
            composeLayout.setVisibility(View.VISIBLE);
        });

        // 📩 Send SMS
        sendSmsBtn.setOnClickListener(v -> {

            String number = phoneNumber.getText().toString();
            String message = smsMessage.getText().toString();

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("sms:" + number));
            intent.putExtra("sms_body", message);

            startActivity(intent);
        });
    }
}