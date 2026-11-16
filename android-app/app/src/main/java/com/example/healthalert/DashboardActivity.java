package com.example.healthalert;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends Activity {
    private final int[] heartRates = {78, 81, 75, 83, 76};
    private final int[] oxygens = {97, 98, 96, 97, 99};
    private final String[] pressures = {"120/80", "118/78", "122/82", "124/80", "119/79"};
    private final int[] hrvReadings = {42, 44, 39, 47, 43};
    private final String[] tips = {
            "Drink water regularly and follow your care team's guidance.",
            "Take a gentle walk if your health professional says it's appropriate.",
            "Keep a record of readings to discuss with your healthcare provider.",
            "Aim for consistent sleep and regular rest.",
            "Ask a healthcare professional about any concerns in your readings."
    };
    private int measurementIndex = 0;
    private boolean hasMeasured = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        if (savedInstanceState != null) {
            measurementIndex = savedInstanceState.getInt("measurementIndex", 0);
            hasMeasured = savedInstanceState.getBoolean("hasMeasured", false);
        }
        showVitals();
        updateReadings();

        findViewById(R.id.measureButton).setOnClickListener(view -> {
            measurementIndex = (measurementIndex + 1) % heartRates.length;
            hasMeasured = true;
            updateReadings();
            Toast.makeText(this, "Sample readings updated", Toast.LENGTH_SHORT).show();
        });
        findViewById(R.id.vitalsTab).setOnClickListener(view -> showVitals());
        findViewById(R.id.insightsTab).setOnClickListener(view -> showInsights());
        findViewById(R.id.profileButton).setOnClickListener(view ->
                new AlertDialog.Builder(this)
                        .setTitle("Demo patient")
                        .setMessage("This prototype uses a fictional patient profile.")
                        .setNegativeButton("Close", null)
                        .setPositiveButton("Sign out", (dialog, which) -> {
                            startActivity(new Intent(this, LoginActivity.class));
                            finish();
                        }).show());
        findViewById(R.id.caregiverButton).setOnClickListener(view ->
                startActivity(new Intent(this, CaregiverActivity.class)));
        findViewById(R.id.healthTipsCard).setOnClickListener(view ->
                new AlertDialog.Builder(this).setTitle("Health tips")
                        .setMessage(tips[measurementIndex] + "\n\nThese are general wellness suggestions, not medical advice.")
                        .setPositiveButton("OK", null).show());

        setMetricClick(R.id.cardHeartRate, "Heart rate", "beats per minute (bpm)");
        setMetricClick(R.id.cardOxygen, "Oxygen levels", "percentage (%)");
        setMetricClick(R.id.cardBloodPressure, "Blood pressure", "systolic/diastolic mmHg");
        setMetricClick(R.id.cardHRV, "Heart-rate variability", "milliseconds (ms)");
        setMetricClick(R.id.cardPulsePressure, "Pulse pressure", "mmHg; systolic minus diastolic pressure");
        setMetricClick(R.id.cardArterialPressure, "Mean arterial pressure", "estimated mmHg; (systolic + 2 × diastolic) / 3");
    }

    private void setMetricClick(int id, String title, String description) {
        findViewById(id).setOnClickListener(view ->
                new AlertDialog.Builder(this).setTitle(title)
                        .setMessage("Unit: " + description
                                + "\n\nValues are simulated for testing only. A device and backend connection will be added later.")
                        .setPositiveButton("OK", null).show());
    }

    private void showVitals() {
        findViewById(R.id.vitalsContainer).setVisibility(View.VISIBLE);
        findViewById(R.id.insightsContainer).setVisibility(View.GONE);
        findViewById(R.id.vitalsTab).setBackgroundResource(R.drawable.bg_selected_pill);
        findViewById(R.id.insightsTab).setBackgroundResource(R.drawable.bg_outline_pill);
        ((TextView)findViewById(R.id.vitalsTab)).setTextColor(getColor(R.color.blue));
        ((TextView)findViewById(R.id.insightsTab)).setTextColor(getColor(R.color.text_primary));
    }

    private void showInsights() {
        findViewById(R.id.vitalsContainer).setVisibility(View.GONE);
        findViewById(R.id.insightsContainer).setVisibility(View.VISIBLE);
        findViewById(R.id.vitalsTab).setBackgroundResource(R.drawable.bg_outline_pill);
        findViewById(R.id.insightsTab).setBackgroundResource(R.drawable.bg_selected_pill);
        ((TextView)findViewById(R.id.vitalsTab)).setTextColor(getColor(R.color.text_primary));
        ((TextView)findViewById(R.id.insightsTab)).setTextColor(getColor(R.color.blue));
    }

    private void setText(int viewId, String value) {
        ((TextView) findViewById(viewId)).setText(value);
    }

    private void updateReadings() {
        int heartRate = heartRates[measurementIndex];
        int oxygen = oxygens[measurementIndex];
        String bloodPressure = pressures[measurementIndex];
        String[] values = bloodPressure.split("/");
        int systolic = Integer.parseInt(values[0]);
        int diastolic = Integer.parseInt(values[1]);
        int pulsePressure = systolic - diastolic;
        int meanArterialPressure = Math.round((systolic + 2f * diastolic) / 3f);

        setText(R.id.valueHeartRate, heartRate + " bpm");
        setText(R.id.valueOxygen, oxygen + "%");
        setText(R.id.valueBloodPressure, bloodPressure);
        setText(R.id.valueHRV, hrvReadings[measurementIndex] + " ms");
        setText(R.id.valuePulsePressure, pulsePressure + " mmHg");
        setText(R.id.valueArterialPressure, meanArterialPressure + " mmHg");
        setText(R.id.healthTip, tips[measurementIndex]);
        // Labels intentionally say "Demo" rather than making clinical normal/abnormal claims.
        setText(R.id.insightsSummary, "Heart rate: " + heartRate + " bpm\n"
                + "Oxygen: " + oxygen + "%\n"
                + "Blood pressure: " + bloodPressure + " mmHg\n"
                + "HR variability: " + hrvReadings[measurementIndex] + " ms");
        if (hasMeasured) {
            String currentTime = new SimpleDateFormat("h:mm a", Locale.getDefault()).format(new Date());
            setText(R.id.lastMeasured, "Last measured (simulated): " + currentTime);
        } else {
            setText(R.id.lastMeasured, "Last measured: Demo readings (tap Measure)");
        }
    }

    @Override
    @SuppressWarnings("NullableProblems") // Framework nullability annotations are not exposed by the SDK.
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putInt("measurementIndex", measurementIndex);
        state.putBoolean("hasMeasured", hasMeasured);
    }
}
