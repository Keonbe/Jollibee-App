package com.example.jollibeeapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    DataHelper myData;
    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvRegisterLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myData = new DataHelper(this);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegisterLink = findViewById(R.id.tvRegisterLink);
    }

    // Message Window Method
    public void myMessageWindow(String title, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.show();
    }

    // Intent to Register
    public void OnClickIntentRegister(View view) {
        Intent intent = new Intent(this, Register.class);
        startActivity(intent);
    }

    // Login Button Handler
    public void OnClickLogin(View view) {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validation Empty Fields
        if (username.isEmpty() || password.isEmpty()) {
            myMessageWindow("Error", "Please enter username and password");
            return;
        }

        // Validate login credentials
        boolean isValid;
        try {
            isValid = myData.validateLogin(username, password);
        } catch (Exception e) {
            myMessageWindow("Error", "Database error. Try again.");
            return;
        }

        if (isValid) {
            String fullName = myData.getCustomerName(username);
            if (fullName == null || fullName.trim().isEmpty()) {
                fullName = username;
            }

            Toast.makeText(this, "Welcome, " + fullName + "!", Toast.LENGTH_SHORT).show();

            // Clear fields
            etUsername.setText("");
            etPassword.setText("");

            // Navigate to TransactionView with user data
            Intent intent = new Intent(this, TransactionView.class);
            intent.putExtra("USERNAME", username);
            intent.putExtra("CUSTOMER_NAME", fullName);
            startActivity(intent);
            finish();
        } else {
            myMessageWindow("Error", "Invalid username or password");
        }
    }
}