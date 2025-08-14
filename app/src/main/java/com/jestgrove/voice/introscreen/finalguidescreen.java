package com.jestgrove.voice.introscreen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.ChooseCountryCurrencyActivity;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.R;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.utils.Check_Internet;

public class finalguidescreen extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(finalguidescreen.this);
    TextView keepSafeButton;
    ShimmerFrameLayout shimmer_view_container;
    SlotsAdmob ads;
    FrameLayout unifiedNative;
    LoadAd ads_inter = new LoadAd();

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finalguidescreen);

        keepSafeButton = findViewById(R.id.keepSafeButton);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);

        ads = new SlotsAdmob();
        ads.nativeAdUnified(this, unifiedNative, shimmer_view_container);
        // PreferenceHelper.setBooleanValue(finalGuideScreen.this, PreferenceHelper.FIRST_TIME, false);

        keepSafeButton.setOnClickListener(view -> ads_inter.showInd(finalguidescreen.this, () -> {
            startActivity(new Intent(finalguidescreen.this, ChooseCountryCurrencyActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
            finish();
        }));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent back = new Intent(finalguidescreen.this, middleScreen.class);
        startActivity(back);
    }
}