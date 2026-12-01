package com.example.healthalert;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        findViewById(R.id.caregiverLoginLink).setOnClickListener(view ->
                startActivity(new Intent(this, CaregiverLoginActivity.class)));

        EditText email = findViewById(R.id.emailInput);
        EditText password = findViewById(R.id.passwordInput);
        TextView showPassword = findViewById(R.id.togglePassword);
        showPassword.setOnClickListener(view -> {
            boolean wasHidden = password.getTransformationMethod() instanceof PasswordTransformationMethod;
            password.setTransformationMethod(wasHidden
                    ? HideReturnsTransformationMethod.getInstance()
                    : PasswordTransformationMethod.getInstance());
            showPassword.setText(wasHidden ? "Hide" : "Show");
            password.setSelection(password.getText().length());
        });

        findViewById(R.id.forgotPassword).setOnClickListener(view ->
                Toast.makeText(this, "Password reset will be added with backend authentication.",
                        Toast.LENGTH_LONG).show());

        findViewById(R.id.signInButton).setOnClickListener(view -> {
            String enteredEmail = email.getText().toString().trim();
            String enteredPassword = password.getText().toString();
            // Demo-only gate. NOT real authentication or secure credential validation.
            if (enteredEmail.equalsIgnoreCase("demo@healthalert.test")
                    && enteredPassword.equals("Demo1234")) {
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Use the demo email and password shown below.",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
