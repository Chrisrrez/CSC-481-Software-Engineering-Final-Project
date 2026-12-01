package com.example.healthalert;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.text.InputType;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends Activity {
    private HealthReading latestReading;
    private final String healthTip = "Keep a record of readings to discuss with your healthcare provider.";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        latestReading = ReadingRepository.getLatest();
        showVitals();
        updateReadings();

        findViewById(R.id.measureButton).setOnClickListener(view -> showMeasurementDialog());
        findViewById(R.id.vitalsTab).setOnClickListener(view -> showVitals());
        findViewById(R.id.insightsTab).setOnClickListener(view -> showInsights());
        findViewById(R.id.profileButton).setOnClickListener(view ->
                new AlertDialog.Builder(this)
                        .setTitle("Demo patient")
                        .setMessage("This prototype uses a fictional patient profile.")
                        .setNegativeButton("Close", null)
                        .setPositiveButton("Sign out", (dialog, which) -> {
                            // Preserve the latest demo reading when switching roles.
                            startActivity(new Intent(this, LoginActivity.class));
                            finish();
                        }).show());
        findViewById(R.id.caregiverButton).setOnClickListener(view ->
                startActivity(new Intent(this, CaregiverLoginActivity.class)));
        findViewById(R.id.healthTipsCard).setOnClickListener(view ->
                new AlertDialog.Builder(this).setTitle("Health tips")
                        .setMessage(healthTip + "\n\nThese are general wellness suggestions, not medical advice.")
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
                                + "\n\nValues are manually entered, not measured by this app. The backend is not connected yet.")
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

    private EditText addInput(LinearLayout form, String label) {
        TextView title = new TextView(this);
        title.setText(label);
        form.addView(title);
        EditText input = new EditText(this);
        input.setHint("Enter value");
        input.setInputType(InputType.TYPE_CLASS_NUMBER);
        input.setSingleLine(true);
        form.addView(input);
        return input;
    }

    private Integer readInput(EditText input, int minimum, int maximum) {
        try {
            int value = Integer.parseInt(input.getText().toString().trim());
            if (value >= minimum && value <= maximum) return value;
        } catch (NumberFormatException ignored) {
        }
        input.setError(maximum == Integer.MAX_VALUE
                ? "Enter a whole number of at least " + minimum
                : "Enter a whole number from " + minimum + " to " + maximum);
        return null;
    }

    private void showMeasurementDialog() {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        int padding = (int) (20 * getResources().getDisplayMetrics().density);
        form.setPadding(padding, padding, padding, padding);

        EditText heartRateInput = addInput(form, "Heart rate (bpm)");
        EditText oxygenInput = addInput(form, "Oxygen level (%)");
        EditText systolicInput = addInput(form, "Systolic blood pressure (mmHg)");
        EditText diastolicInput = addInput(form, "Diastolic blood pressure (mmHg)");
        EditText hrvInput = addInput(form, "Heart-rate variability (ms)");

        ScrollView scroll = new ScrollView(this);
        scroll.addView(form);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Enter health readings")
                .setView(scroll)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", null)
                .create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(view -> {
            Integer heartRate = readInput(heartRateInput, 0, Integer.MAX_VALUE);
            Integer oxygen = readInput(oxygenInput, 0, 100);
            Integer systolic = readInput(systolicInput, 0, Integer.MAX_VALUE);
            Integer diastolic = readInput(diastolicInput, 0, Integer.MAX_VALUE);
            Integer hrv = readInput(hrvInput, 0, Integer.MAX_VALUE);
            if (heartRate == null || oxygen == null || systolic == null
                    || diastolic == null || hrv == null) return;
            if (systolic < diastolic) {
                systolicInput.setError("Systolic must be at least diastolic");
                return;
            }
            HealthReading reading = new HealthReading(heartRate, oxygen, systolic,
                    diastolic, hrv, System.currentTimeMillis());
            saveReading(reading);
            dialog.dismiss();
        });
    }

    private void saveReading(HealthReading reading) {
        ReadingRepository.save(reading);
        latestReading = reading;
        updateReadings();
        // Future backend integration: submit reading through an authenticated API.
        Toast.makeText(this, "Readings updated for patient and caregiver", Toast.LENGTH_SHORT).show();
    }

    private void updateReadings() {
        setText(R.id.healthTip, healthTip);
        if (latestReading == null) {
            int[] valueIds = {R.id.valueHeartRate, R.id.valueOxygen,
                    R.id.valueBloodPressure, R.id.valueHRV,
                    R.id.valuePulsePressure, R.id.valueArterialPressure};
            for (int id : valueIds) setText(id, "--");
            setText(R.id.insightsSummary, "No readings entered yet.");
            setText(R.id.lastMeasured, "No readings yet (tap Measure)");
            return;
        }
        HealthReading reading = latestReading;
        int pulsePressure = reading.systolic - reading.diastolic;
        long meanArterialPressure = Math.round((reading.systolic + 2.0 * reading.diastolic) / 3.0);
        String bloodPressure = reading.systolic + "/" + reading.diastolic;

        setText(R.id.valueHeartRate, reading.heartRate + " bpm");
        setText(R.id.valueOxygen, reading.oxygen + "%");
        setText(R.id.valueBloodPressure, bloodPressure);
        setText(R.id.valueHRV, reading.hrv + " ms");
        setText(R.id.valuePulsePressure, pulsePressure + " mmHg");
        setText(R.id.valueArterialPressure, meanArterialPressure + " mmHg");
        setText(R.id.insightsSummary, "Heart rate: " + reading.heartRate + " bpm\n"
                + "Oxygen: " + reading.oxygen + "%\n"
                + "Blood pressure: " + bloodPressure + " mmHg\n"
                + "HR variability: " + reading.hrv + " ms");
        String time = new SimpleDateFormat("MMM d, yyyy h:mm a", Locale.getDefault())
                .format(new Date(reading.recordedAt));
        setText(R.id.lastMeasured, "Last entered: " + time);
    }

}
