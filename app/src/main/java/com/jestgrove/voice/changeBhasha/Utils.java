package com.jestgrove.voice.changeBhasha;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Environment;

import java.io.File;
import java.util.Locale;

@SuppressWarnings("all")

public class Utils {
    public static final String hideFile;
    public static final String hideImage;
    public static final String hideVideo;
    public static final String nohideFile;
    public static final String nohideImage;
    public static final String nohideVideo;
    public static final String restoredMedia;
    public static final String worngPwd;
    public static final String restorePath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/SecureFolder/";
    public static final String restorePathImage = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/SecureFolder/RestoredImage/";
    public static final String restorePathVideo = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/SecureFolder/RestoredVideo/";
    public static final String restorePathFiles = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/SecureFolder/RestoredFiles/";
    public static final String cameraImage = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "DCIM" + File.separator + "Camera";

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
        sb.append("/.UcSafe");
        hideImage = sb.toString();
        nohideImage = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/.UcSafe/.nomedia/.Photo/";
        hideVideo = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/.UcSafe";
        nohideVideo = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/.UcSafe/.nomedia/.Video/";
        hideFile = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/.UcSafe";
        nohideFile = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/.UcSafe/.nomedia/.Fiels/";
        restoredMedia = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/.UcSafe/.restoredMedia/";
        worngPwd = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/.UcSafe/.worngPwd/";
    }

    public static void updateLanguage(Context context) {
        String stringValue = PreferenceHelper.getStringValue(context, PreferenceHelper.LANGUAGE_CODE, "");
        Configuration configuration = context.getResources().getConfiguration();
        if (stringValue == null || stringValue.trim().isEmpty()) {
            try {
                stringValue = configuration.locale.getLanguage();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (stringValue == null || stringValue.trim().isEmpty()) {
            return;
        }
        Locale locale = new Locale(stringValue.toLowerCase());
        Locale.setDefault(locale);
        Configuration configuration2 = context.getResources().getConfiguration();
        configuration2.setLocale(locale);
        configuration.setLayoutDirection(locale);
        context.getResources().updateConfiguration(configuration2, context.getApplicationContext().getResources().getDisplayMetrics());
    }
}
