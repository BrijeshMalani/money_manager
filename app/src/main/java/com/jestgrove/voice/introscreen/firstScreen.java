package com.jestgrove.voice.introscreen;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Check_Internet;

public class firstScreen extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(firstScreen.this);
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
        setContentView(R.layout.activity_firstscreen);

        keepSafeButton = findViewById(R.id.keepSafeButton);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);

        ads = new SlotsAdmob();
        ads.nativeAdUnified(this, unifiedNative, shimmer_view_container);

        keepSafeButton.setOnClickListener(view -> {
            Intent lock = new Intent(firstScreen.this, middleScreen.class);
            startActivity(lock);
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        AlertExitDialogue();
    }

    private void AlertExitDialogue() {
        final BottomSheetDialog dialogSortBy = new BottomSheetDialog(firstScreen.this, R.style.SheetDialog);
        dialogSortBy.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialogSortBy.setContentView(R.layout.exit_dialogue);
        final CardView tv_cancel = dialogSortBy.findViewById(R.id.tv_cancel);
        FrameLayout adNative = dialogSortBy.findViewById(R.id.native_ad_container);
        ShimmerFrameLayout shimmer_view_container = dialogSortBy.findViewById(R.id.shimmer_view_container);
        dialogSortBy.show();

        ads.loadNativeAd(this, adNative, shimmer_view_container);
        assert tv_cancel != null;
        tv_cancel.setOnClickListener(v -> {
            finish();
            finishAffinity();
            System.exit(0);
        });
    }
}