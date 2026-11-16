# Health Alert — Android Studio (Java) + Caregiver Dashboard

This project is a standalone Android Studio Java prototype based on the team's Health Alert sketches. It includes the existing login and patient dashboard, plus the new caregiver overview and simulated emergency alert.

## Open it

1. Unzip this archive to a normal local folder (for example `Documents/HealthAlert-Caregiver-Complete`).
2. In Android Studio, select **File > Open**, then select the folder that contains `settings.gradle.kts`.
3. Select **File > Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK**. Use **JDK 17**. (Gradle 8.7 does not support JVM 25.)
4. Wait for Gradle sync. Select an emulator in Device Manager, choose the `app` configuration, and click Run.
5. The project is intended for Android SDK 35; Android Studio may prompt you to install SDK 35.

The project includes `gradlew.bat`, `gradlew`, and a **small locally compiled Gradle bootstrap JAR** in `gradle/wrapper/`. It is **not the standard Gradle wrapper JAR**, but it downloads the **official Gradle 8.7 distribution** on the first build, then runs it. Network access is needed for first-time Gradle and dependency downloads. You may replace the bootstrap with the standard Gradle wrapper at any time by running `gradle wrapper --gradle-version 8.7` with an existing Gradle installation.

## Demo login

- Email: `demo@healthalert.test`
- Password: `Demo1234`

These credentials are hardcoded for classroom demonstration. They are **not secure authentication**.

## Screen flow

1. **Login** -> **Patient dashboard**.
2. Tap **CG** in the patient dashboard header -> **Caregiver Overview**.
3. Scroll through Patient 1, Patient 2 and Patient 3 cards. Each shows four key mock readings: heart rate, oxygen, blood pressure, and HR variability.
4. Tap a card for a detail dialog.
5. Tap **Simulate emergency alert** to show a prominent red alert and a pop-up for Patient 1.
6. **Contact** in the pop-up explains that contact information is not configured. It does **not** call, message or alert anyone.
7. **Clear demo alert** removes the red alert; **Dismiss** only closes the pop-up.
8. Use the back arrow to return to the patient dashboard. Tap the **CG** avatar for profile and sign-out.

## What remains unimplemented

Real caregiver authorization, Spring Boot HTTP APIs, PostgreSQL, Bluetooth readings, WebSocket notifications, medical threshold logic, and actual emergency contact/escalation integration. Use no real personal health information in this demo. All values, timestamps, identities and alerts are fictional.

## Where to edit

- `app/src/main/java/com/example/healthalert/CaregiverActivity.java` — caregiver screen interactions
- `app/src/main/res/layout/activity_caregiver.xml` — overview layout
- `app/src/main/res/layout/patient_1_vitals.xml` (and 2, 3) — card readings
- `app/src/main/java/com/example/healthalert/DashboardActivity.java` — patient dashboard + caregiver navigation
- `app/src/main/java/com/example/healthalert/LoginActivity.java` — login logic

The project uses Android Gradle Plugin 8.6.1 and Gradle 8.7, with Java source compatibility 17. The Android SDK and emulator are installed by Android Studio, not bundled. This project has not been emulator-compiled in this container because Android SDK/Gradle build dependencies are unavailable here.
