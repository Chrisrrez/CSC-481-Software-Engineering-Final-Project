package com.example.healthalert;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

/** Caregiver overview. All data and alerts on this screen are fictional demo data. */
public class CaregiverActivity extends Activity {
    private final String[] patientNames = {"Patient 1", "Patient 2", "Patient 3"};
    private final String[] heartRates = {"160 bpm", "76 bpm", "82 bpm"};
    private final String[] oxygens = {"95%", "98%", "97%"};
    private final String[] bloodPressures = {"142/88", "118/76", "122/80"};
    private final String[] variability = {"30 ms", "45 ms", "43 ms"};
    private boolean demoAlert = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_caregiver);
        if (savedInstanceState != null) {
            demoAlert = savedInstanceState.getBoolean("demoAlert", false);
        }
        findViewById(R.id.backToPatient).setOnClickListener(view -> finish());
        findViewById(R.id.caregiverAvatar).setOnClickListener(view ->
                new AlertDialog.Builder(this)
                        .setTitle("Demo caregiver")
                        .setMessage("This prototype uses fictional patient records. This screen does not authenticate caregivers or grant real patient access.")
                        .setNegativeButton("Close", null)
                        .setPositiveButton("Sign out", (dialog, which) -> {
                            Intent intent = new Intent(this, LoginActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                            finishAffinity();
                        }).show());
        findViewById(R.id.simulateAlertButton).setOnClickListener(view -> {
            demoAlert = true;
            updateAlertUI();
            showEmergencyPopup();
        });
        findViewById(R.id.alertBanner).setOnClickListener(view -> showEmergencyPopup());
        findViewById(R.id.patientCard1).setOnClickListener(view -> showPatientDetails(0));
        findViewById(R.id.patientCard2).setOnClickListener(view -> showPatientDetails(1));
        findViewById(R.id.patientCard3).setOnClickListener(view -> showPatientDetails(2));
        updateAlertUI();
    }

    private void updateAlertUI() {
        findViewById(R.id.alertBanner).setVisibility(demoAlert ? View.VISIBLE : View.GONE);
        TextView status = findViewById(R.id.patient1Status);
        status.setText(demoAlert ? "DEMO ALERT" : "Demo readings");
        status.setTextColor(getColor(demoAlert ? R.color.red : R.color.text_muted));
    }

    private void showPatientDetails(int patientIndex) {
        String details = "Heart rate: " + heartRates[patientIndex]
                + "\nOxygen: " + oxygens[patientIndex]
                + "\nBlood pressure: " + bloodPressures[patientIndex] + " mmHg"
                + "\nHR variability: " + variability[patientIndex]
                + "\n\nThese are fictional demo readings, not live measurements.";
        new AlertDialog.Builder(this)
                .setTitle(patientNames[patientIndex] + " — Vitals")
                .setMessage(details)
                .setPositiveButton("Close", null)
                .show();
    }

    private void showEmergencyPopup() {
        if (!demoAlert) return;
        new AlertDialog.Builder(this)
                .setTitle("DEMO ALERT — Patient 1")
                .setMessage("Simulated heart rate: 160 bpm.\n\nA demonstration emergency alert has been triggered. This is not connected to a medical device or an emergency service.")
                .setNegativeButton("Dismiss", null)
                .setNeutralButton("Clear demo alert", (dialog, which) -> {
                    demoAlert = false;
                    updateAlertUI();
                })
                .setPositiveButton("Contact", (dialog, which) ->
                        new AlertDialog.Builder(this)
                                .setTitle("Contact information not configured")
                                .setMessage("A real version would show authorized emergency contacts and appropriate escalation options. No call or notification has been sent.")
                                .setPositiveButton("OK", null).show())
                .show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("demoAlert", demoAlert);
    }
}
