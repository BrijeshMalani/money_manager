package com.jestgrove.voice;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.utils.Common;

import java.util.Objects;

public class HelpActivity extends AppCompatActivity {
    SlotsAdmob ads;
    RelativeLayout banner_ad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_help);
        banner_ad = findViewById(R.id.banner_ad);
        ads = new SlotsAdmob();
        if (Common.noads == 0) {
            banner_ad.setVisibility(View.GONE);
        } else {
            banner_ad.setVisibility(View.VISIBLE);
        }
        if (Common.noads == 1) {
            LoadAd.googlebanner(this, findViewById(R.id.rel_banr));
        }
    }
}