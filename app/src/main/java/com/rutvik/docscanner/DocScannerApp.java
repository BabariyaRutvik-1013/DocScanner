package com.rutvik.docscanner;

import android.app.Application;

import dagger.hilt.android.HiltAndroidApp;

@HiltAndroidApp
public class DocScannerApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
    }
}
