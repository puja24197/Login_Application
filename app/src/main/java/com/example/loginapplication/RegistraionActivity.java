package com.example.loginapplication;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegistraionActivity extends AppCompatActivity {
    EditText regEmail, regPassword;
    Button regButton;
    ProgressBar regBar;
    TextView wantToLog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_registraion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        regEmail = findViewById(R.id.email);
        regPassword = findViewById(R.id.password1);
        regButton = findViewById(R.id.register);
        regBar = findViewById(R.id.regprogress);
        wantToLog = findViewById(R.id.wantlog);

        regButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String setMail = String.valueOf(regEmail.getText());
                String setPassword = String.valueOf(regPassword.getText());

                if (TextUtils.isEmpty(setMail)) {
                    Toast.makeText(RegistraionActivity.this, "Invalid Email", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(setPassword)) {
                    Toast.makeText(RegistraionActivity.this, "Invalid Password", Toast.LENGTH_SHORT).show();
                    return;
                }
            }
        });

    }
}