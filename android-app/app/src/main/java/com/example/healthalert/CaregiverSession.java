package com.example.healthalert;

// Demo-only session; replace with server-issued authentication later.
final class CaregiverSession {
    private static boolean signedIn;

    static void signIn() { signedIn = true; }
    static boolean isSignedIn() { return signedIn; }
    static void signOut() { signedIn = false; }
}
