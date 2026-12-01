package com.example.healthalert;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.List;

public class CaregiverActivity extends Activity {
    private final HealthReading[] patients = {null,
            new HealthReading(76, 98, 118, 76, 45, 0),
            new HealthReading(82, 97, 122, 80, 43, 0)};
    private final int[] cards = {R.id.patientCard1, R.id.patientCard2, R.id.patientCard3};
    private final int[] summaries = {R.id.patient1Summary, R.id.patient2Summary, R.id.patient3Summary};
    private final int[] statuses = {R.id.patient1Status, R.id.patient2Status, R.id.patient3Status};
    private boolean checked;
    private HealthReading lastCheckedReading;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!CaregiverSession.isSignedIn()) {
            startActivity(new Intent(this, CaregiverLoginActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_caregiver);
        checked = state != null && state.getBoolean("checked");
        lastCheckedReading = ReadingRepository.getLatest();
        findViewById(R.id.backToPatient).setOnClickListener(v -> exitCaregiver());
        findViewById(R.id.caregiverAvatar).setOnClickListener(v ->
                new AlertDialog.Builder(this).setTitle("Demo caregiver")
                        .setMessage("Demo sign-in only. No remote patient access.")
                        .setNegativeButton("Close", null)
                        .setPositiveButton("Sign out", (dialog, which) -> exitCaregiver()).show());
        for (int i = 0; i < cards.length; i++) {
            final int index = i;
            findViewById(cards[i]).setOnClickListener(v -> showPatientDetails(index));
        }
        findViewById(R.id.simulateAlertButton).setOnClickListener(v -> {
            checked = true;
            lastCheckedReading = ReadingRepository.getLatest();
            refresh();
            showAlerts();
        });
        findViewById(R.id.alertBanner).setOnClickListener(v -> showAlerts());
    }

    @Override protected void onResume() {
        super.onResume();
        if (!isFinishing() && CaregiverSession.isSignedIn()) {
            if (lastCheckedReading != ReadingRepository.getLatest()) checked = false;
            refresh();
        }
    }

    private void exitCaregiver() { CaregiverSession.signOut(); finish(); }
    @Override public void onBackPressed() { exitCaregiver(); }

    private void refresh() {
        patients[0] = ReadingRepository.getLatest();
        int flagged = 0;
        for (int i = 0; i < patients.length; i++) {
            HealthReading r = patients[i];
            boolean alert = checked && !AlertRules.check(r).isEmpty();
            if (alert) flagged++;
            ((TextView)findViewById(summaries[i])).setText(r == null ? "Awaiting measurements" :
                    r.heartRate + " bpm  •  " + r.oxygen + "% oxygen  •  " + r.systolic + "/" + r.diastolic);
            TextView status = findViewById(statuses[i]);
            String source = i == 0 ? "Manual readings" : "Fictional demo readings";
            status.setText(r == null ? "No readings submitted" : source + (alert ? " • ALERT — Review readings" : checked ? " • No demo rule triggered" : ""));
            status.setTextColor(getColor(alert ? R.color.red : R.color.text_muted));
            findViewById(cards[i]).setBackgroundResource(alert ? R.drawable.bg_alert : R.drawable.bg_card);
        }
        TextView banner = findViewById(R.id.alertBanner);
        banner.setVisibility(flagged > 0 ? View.VISIBLE : View.GONE);
        banner.setText(flagged + (flagged == 1 ? " patient flagged" : " patients flagged") + " — demo screening");
    }

    private void showPatientDetails(int i) {
        HealthReading r = patients[i];
        String details = "No readings submitted yet.";
        if (r != null) {
            details = "Heart rate: " + r.heartRate + " bpm\nOxygen: " + r.oxygen + "%\nBlood pressure: " + r.systolic + "/" + r.diastolic + " mmHg"
                    + "\nHR variability: " + r.hrv + " ms\nPulse pressure: " + (r.systolic-r.diastolic) + " mmHg\nMean arterial pressure: " + Math.round((r.systolic+2.0*r.diastolic)/3.0) + " mmHg";
            details += i == 0 ? "\n\nLast entered: " + new SimpleDateFormat("MMM d, yyyy h:mm a", Locale.getDefault()).format(new Date(r.recordedAt)) : "\n\nFictional sample readings.";
            List<String> reasons = AlertRules.check(r);
            if (checked && !reasons.isEmpty()) details += "\n\nDemo flags:\n" + android.text.TextUtils.join("\n", reasons);
        }
        new AlertDialog.Builder(this).setTitle("Patient " + (i+1) + " — Vitals").setMessage(details).setPositiveButton("Close", null).show();
    }

    private void showAlerts() {
        StringBuilder message = new StringBuilder();
        for (int i = 0; i < patients.length; i++) {
            List<String> reasons = AlertRules.check(patients[i]);
            if (!reasons.isEmpty()) {
                message.append("Patient ").append(i+1).append(i == 0 ? " (manual)\n" : " (fictional)\n");
                for (String reason : reasons) message.append("• ").append(reason).append("\n");
                message.append("\n");
            }
        }
        if (message.length() == 0) message.append("No available readings triggered the demo rules.\n\n");
        if (patients[0] == null) message.append("Patient 1 has no readings and was not checked.\n\n");
        message.append("Prototype screening only. No flag does not establish safety. HRV and derived pressures are not screened. No notification or emergency contact was sent.");
        new AlertDialog.Builder(this).setTitle("Reading check").setMessage(message.toString()).setPositiveButton("Close", null).show();
    }

    @Override protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        state.putBoolean("checked", checked);
    }
}
