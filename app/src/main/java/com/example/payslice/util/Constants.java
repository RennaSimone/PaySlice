package com.example.payslice.util;

import com.example.payslice.BuildConfig;

public class Constants {

    public static final int MINIMUM_LENGTH_PASSWORD = 8;

    // URL del Realtime Database, letto da local.properties (chiave firebase.database.url).
    // Vedi README.md per la configurazione.
    public static final String DATABASE_URL = BuildConfig.FIREBASE_DATABASE_URL;
}
