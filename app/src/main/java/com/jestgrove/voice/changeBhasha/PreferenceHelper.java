package com.jestgrove.voice.changeBhasha;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

public class PreferenceHelper {

    public static SharedPreferences AppPreference = null;

    public static final String Intruder_selfie = "Intruder_selfie";
    public static String LANGUAGE_CODE = "LANGUAGE_CODE";
    public static String PREF_NAME = "vault";
    public static final String isStorageServicePrm = "isstorageserviceprm";
    public static final String pref_AppData = "pref_AppData";


    public static String getStringValue(Context context, String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        AppPreference = sharedPreferences;
        return sharedPreferences.getString(str, str2);
    }



    public static void setStringValue(Context context, String str, String str2) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        AppPreference = sharedPreferences;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString(str, str2);
        edit.apply();
    }


    public static void clearPreference(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, 0);
        AppPreference = sharedPreferences;
        sharedPreferences.edit().clear().apply();
    }

    public static void saveToUserDefaults(Context context, String str, String str2) {
        Log.d("Utils", "Saving:" + str + ":" + str2);
        SharedPreferences.Editor edit = context.getSharedPreferences(PREF_NAME, 0).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    public static String getFromUserDefaults(Context context, String str) {
        Log.d("Utils", "Get:" + str);
        return context.getSharedPreferences(PREF_NAME, 0).getString(str, "");
    }

}
