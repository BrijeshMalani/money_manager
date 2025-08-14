package com.jestgrove.voice.introscreen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Check_Internet;

public class middleScreen extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(middleScreen.this);
    TextView keepSafeButton;
    ShimmerFrameLayout shimmer_view_container;
    SlotsAdmob ads;
    FrameLayout unifiedNative;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_middlescreen);

        keepSafeButton = findViewById(R.id.keepSafeButton);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);

        ads = new SlotsAdmob();
        ads.nativeAdUnified(this, unifiedNative, shimmer_view_container);

        keepSafeButton.setOnClickListener(view -> ads.showInd(middleScreen.this, () -> {
            Intent lock = new Intent(middleScreen.this, finalguidescreen.class);
            startActivity(lock);
        }));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent back = new Intent(middleScreen.this, firstScreen.class);
        startActivity(back);
    }
}