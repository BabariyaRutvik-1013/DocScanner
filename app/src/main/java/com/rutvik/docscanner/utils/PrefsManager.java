package com.rutvik.docscanner.utils;

import android.content.Context;
import android.content.SharedPreferences;

import javax.inject.Inject;
import javax.inject.Singleton;

import dagger.hilt.android.qualifiers.ApplicationContext;

@Singleton
public class PrefsManager {
    private static final  String PRREF_NAME = "docscanner_prefs";
    private static  final String KEY_ON_BOARDING_DONE = "onboarding_done";

    private final SharedPreferences preferences;

    @Inject
    public PrefsManager(@ApplicationContext Context context){
        this.preferences = context.getSharedPreferences(PRREF_NAME, Context.MODE_PRIVATE);

    }
    public boolean isOnBoardingDone(){
        return preferences.getBoolean(KEY_ON_BOARDING_DONE, false);
    }
    public void setOnBoardingDone(boolean done) {
        preferences.edit().putBoolean(KEY_ON_BOARDING_DONE, done).apply();
    }
}
