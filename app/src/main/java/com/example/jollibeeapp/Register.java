package com.example.jollibeeapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity {

    DataHelper myData;
    EditText etFirstName, etLastName, etUsername, etPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        myData = new DataHelper(this);
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickRegister(v);
            }
        });
    }

    // Register Button Handler
    public void onClickRegister(View view) {
        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Field Validation
        if (firstName.isEmpty()) {
            showError("First Name cannot be empty");
            etFirstName.requestFocus();
            return;
        }

        if (lastName.isEmpty()) {
            showError("Last Name cannot be empty");
            etLastName.requestFocus();
            return;
        }

        if (username.isEmpty()) {
            showError("Username cannot be empty");
            etUsername.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            showError("Password cannot be empty");
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            showError("Password must be at least 6 characters");
            etPassword.requestFocus();
            return;
        }

        // Check if username already exists (see datahelper)
        if (myData.isUsernameExist(username)) {
            showError("Username already exists. Please choose another one.");
            etUsername.requestFocus();
            return;
        }

        // Combine first name and last name
        String customerName = firstName + " " + lastName;

        // Save new user
        boolean isRecordSaved = myData.SaveNewUser(customerName, username, password);

        if (isRecordSaved) {
            showSuccess();
        } else {
            showError("Registration failed. Please try again.");
        }
    }

    // Navigate to Login
    public void OnClickIntentRegister(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    // Show error message
    private void showError(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(Register.this);
        builder.setCancelable(true);
        builder.setTitle("Error");
        builder.setMessage(message);
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.show();
    }

    // Show success message
    private void showSuccess() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Register.this);
        builder.setCancelable(false);
        builder.setTitle("Success");
        builder.setMessage("Account created successfully! Please login.");
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                // Go back to login
                Intent intent = new Intent(Register.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
        builder.show();
    }
}