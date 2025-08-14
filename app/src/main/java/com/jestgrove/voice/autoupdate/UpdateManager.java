package com.jestgrove.voice.autoupdate;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;

import com.jestgrove.voice.R;

public class UpdateManager {
    private final Context context;

    public UpdateManager(Context context) {
        this.context = context;
    }

    // Function to check if an update is needed
    public void checkForUpdate(String latestVersion) {
        String currentVersion = getCurrentVersion();
        if (!currentVersion.equals(latestVersion)) {
            // Show update dialog
            showUpdateDialog();
        }
    }

    // Get current app version
    private String getCurrentVersion() {
        String version = "";
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            version = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return version;
    }

    // Show update dialog
    private void showUpdateDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.update_available);
        builder.setMessage(R.string.update_note);
        builder.setCancelable(false); // Make dialog non-dismissible
        builder.setPositiveButton(R.string.update_now, (dialogInterface, i) -> {
            // Redirect to Play Store or APK URL
            openPlayStore();
        });
        builder.setNegativeButton(R.string.later, (dialogInterface, i) -> dialogInterface.dismiss());
        builder.show();
    }

    // Open Play Store
    private void openPlayStore() {
        final String appPackageName = context.getPackageName(); // Get current app's package name
        try {
            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
        } catch (android.content.ActivityNotFoundException e) {
            context.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + appPackageName)));
        }
    }
}