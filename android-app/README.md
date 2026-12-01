# HealthAlert Android Studio project

Open the HealthAlert_PatientAlerts folder (the one containing settings.gradle) in Android Studio. Use JDK 17 (embedded JDK is usually suitable), install Android SDK Platform 35, and use Gradle 8.9. The project uses Android Gradle Plugin 8.7.3.

The standard Gradle wrapper JAR is not bundled because it was unavailable in the build environment. In Android Studio, select a local Gradle 8.9 installation under Settings > Build, Execution, Deployment > Build Tools > Gradle if prompted. Alternatively install Gradle 8.9 and run `gradle wrapper --gradle-version 8.9` in this folder to generate the standard wrapper, then sync. First sync needs internet access.

Run the app on an emulator or device (API 23+). Demo sign-in: demo@healthalert.test / Demo1234. Tap Measure, enter five readings, and Save. The two derived pressure values are calculated automatically. No backend, persistent database, or real authentication is implemented. The caregiver screen displays Patient 1 (manual readings) and two fictional sample patients. The latest reading is shared in memory between screens; signing out preserves it; process termination clears it. Patients 2 and 3 have fixed sample readings. Use test data only. The layouts were recreated because original XML files were not supplied.

## Separate caregiver sign-in

Open the caregiver login from the initial patient login screen or the patient dashboard. Caregiver demo credentials: caregiver@healthalert.test / Caregiver1234. Patient credentials are unchanged. Back or Sign out leaves the caregiver portal and ends the demo caregiver session. Both roles share the latest reading in memory, even when switching accounts. These hardcoded credentials are only for demonstration; do not enter real patient data.

## Reading checks
Check for alerts evaluates all available readings and highlights only triggered patients. Demo adult resting rules: heart rate outside 60–100, oxygen <=92%, systolic >=140 or <90, diastolic >=90 or <60. HRV and derived pressures are displayed but not screened. These are illustrative rules, not validated clinical triage; no flag is not proof of safety. No notifications are sent.
