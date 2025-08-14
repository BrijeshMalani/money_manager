package com.jestgrove.voice;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import java.util.Objects;

public class FeedbackActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(FeedbackActivity.this);
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads;
    RelativeLayout bottomNative1;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_feedback);
        Button btnSendFeedback = findViewById(R.id.btnSendFeedback);
        Button btnReviewPlayStore = findViewById(R.id.btnReviewPlayStore);
        Button btnFeedbackForm = findViewById(R.id.btnFeedbackForm);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);
        ads = new SlotsAdmob();
        if (Common.noads == 1) {
            ads.loadNativeAd(FeedbackActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        btnSendFeedback.setOnClickListener(v -> sendFeedbackEmail());
        btnReviewPlayStore.setOnClickListener(v -> openPlayStoreForReview());
        btnFeedbackForm.setOnClickListener(v -> openFeedbackForm());
    }

    public void sendFeedbackEmail() {
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:")); // Only email apps should handle this
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"brijeshmalani2@gmail.com"}); // Replace with your email address
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "App Feedback");
        emailIntent.putExtra(Intent.EXTRA_TEXT, "");

        try {
            startActivity(Intent.createChooser(emailIntent, "Send feedback..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(FeedbackActivity.this, "There are no email clients installed.", Toast.LENGTH_SHORT).show();
        }
    }

    public void openPlayStoreForReview() {
        try {
            Uri uri = Uri.parse("market://details?id=" + getPackageName());
            Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
            goToMarket.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY | Intent.FLAG_ACTIVITY_NEW_DOCUMENT | Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
            startActivity(goToMarket);
        } catch (android.content.ActivityNotFoundException e) {
            // If the Play Store is not available, open in browser
            Uri uri = Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName());
            Intent goToMarket = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(goToMarket);
        }
    }

    public void openFeedbackForm() {
        Uri uri = Uri.parse("https://forms.gle/g3Ff8zvSy8fwuEkp8"); // Replace with your form URL
        Intent openForm = new Intent(Intent.ACTION_VIEW, uri);
        startActivity(openForm);
    }
}