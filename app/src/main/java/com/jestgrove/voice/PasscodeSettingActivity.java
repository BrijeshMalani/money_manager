package com.jestgrove.voice;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Common;

import java.util.Objects;

public class PasscodeSettingActivity extends AppCompatActivity {
    ImageView img_back;
    TextView set_password;
    TextView reset_password;
    TextView delete_password;
    TextView toggleAppLockButton;
    private SharedPreferences preferences;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads;
    RelativeLayout bottomNative1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_passcode_setting);
        ads = new SlotsAdmob();
        img_back = findViewById(R.id.img_back);
        set_password = findViewById(R.id.set_password);
        reset_password = findViewById(R.id.reset_password);
        delete_password = findViewById(R.id.delete_password);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);

        preferences = getSharedPreferences("AppLockPrefs", MODE_PRIVATE);

        toggleAppLockButton = findViewById(R.id.toggleAppLockButton);
        if (Common.noads == 1) {
            ads.loadNativeAd(PasscodeSettingActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        // Set button text based on whether the app lock is enabled
        boolean isAppLockEnabled = preferences.getBoolean("isAppLockEnabled", true);
        toggleAppLockButton.setText(isAppLockEnabled ? "Disable App Lock" : "Enable App Lock");

        toggleAppLockButton.setOnClickListener(v -> toggleAppLock());

        set_password.setOnClickListener(v -> {
            Intent intent = new Intent(PasscodeSettingActivity.this, PasscodeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("action", "set");
            startActivity(intent);
        });
        reset_password.setOnClickListener(v -> {
            Intent intent = new Intent(PasscodeSettingActivity.this, ResetPasscodeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("action", "reset");
            startActivity(intent);
        });
        delete_password.setOnClickListener(v -> {
            Intent intent = new Intent(PasscodeSettingActivity.this, PasscodeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("action", "delete");
            startActivity(intent);
        });
        img_back.setOnClickListener(v -> finish());
    }

    private void toggleAppLock() {
        SharedPreferences.Editor editor = preferences.edit();

        // Check current lock state and toggle it
        boolean isAppLockEnabled = preferences.getBoolean("isAppLockEnabled", true);

        if (isAppLockEnabled) {
            editor.putBoolean("isAppLockEnabled", false);
            Toast.makeText(this, "App Lock Disabled", Toast.LENGTH_SHORT).show();
        } else {
            editor.putBoolean("isAppLockEnabled", true);
            Toast.makeText(this, "App Lock Enabled", Toast.LENGTH_SHORT).show();
        }
        editor.apply();

        // Update button text based on the new state
        TextView toggleAppLockButton = findViewById(R.id.toggleAppLockButton);
        toggleAppLockButton.setText(isAppLockEnabled ? "Enable App Lock" : "Disable App Lock");
    }
}