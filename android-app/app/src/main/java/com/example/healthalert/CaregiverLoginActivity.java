package com.example.healthalert;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class CaregiverLoginActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_caregiver_login);

        findViewById(R.id.backFromCaregiverLogin).setOnClickListener(view -> finish());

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
            if (enteredEmail.equalsIgnoreCase("caregiver@healthalert.test")
                    && enteredPassword.equals("Caregiver1234")) {
                CaregiverSession.signIn();
                startActivity(new Intent(this, CaregiverActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Incorrect caregiver email or password.",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
