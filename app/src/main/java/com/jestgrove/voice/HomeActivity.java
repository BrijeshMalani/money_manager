package com.jestgrove.voice;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.FirebaseMessaging;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.ads.Constants;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.autoupdate.UpdateManager;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;
import com.jestgrove.voice.utils.FirebasePushNotificationClass;
import com.onesignal.OneSignal;

import java.util.Objects;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {
    Check_Internet check_internet = new Check_Internet(HomeActivity.this);
    Fragment fragment;
    BottomNavigationView bottomNavigationView;
    FirebaseAnalytics firebaseAnalytics;
    Bundle params;
    SlotsAdmob ads;
    RelativeLayout banner_ad;
    FrameLayout unifiedNative;
    RelativeLayout bottomNative1;
    ShimmerFrameLayout shimmer_view_container;
    private static final String ONESIGNAL_APP_ID = "937dc27f-bd02-4285-b23e-ae19a3943461";
    String loginEmail;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @SuppressLint("RestrictedApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_home);
        banner_ad = findViewById(R.id.banner_ad);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);

        loginEmail = getIntent().getStringExtra("login_email");
        // Enable verbose OneSignal logging to debug issues if needed.
        OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE);
        // OneSignal Initialization
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);
        OneSignal.promptForPushNotifications();
        if (Common.noads == 0) {
            if (Constants.REWARDEDQU.equals("1")) {
                bottomNative1.setVisibility(View.GONE);
            } else {
                banner_ad.setVisibility(View.GONE);
            }
        } else {
            if (Constants.REWARDEDQU.equals("1")) {
                bottomNative1.setVisibility(View.VISIBLE);
            } else {
                banner_ad.setVisibility(View.VISIBLE);
            }
        }
        //Firebase Push Notification
        Intent intentBackgroungService = new Intent(this, FirebasePushNotificationClass.class);
        startService(intentBackgroungService);

        FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
        firebaseMessaging.subscribeToTopic("new_user_forums");

//      String latestVersion = "9.0.5"; // Replace this with the actual version from the server
        UpdateManager updateManager = new UpdateManager(this);
        updateManager.checkForUpdate(Constants.STARTUPREW);

        ads = new SlotsAdmob();

        params = new Bundle();
        if (Common.noads == 1) {
            if (Constants.REWARDEDQU.equals("1")) {
                ads.bannerNativeAds(HomeActivity.this, unifiedNative, shimmer_view_container);
            } else {
                LoadAd.googlebanner(this, findViewById(R.id.rel_banr));
            }
        }

        firebaseAnalytics = FirebaseAnalytics.getInstance(this);
        SharedPreferences editor = getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE);
        Common.TOKEN = editor.getString("LOGIN_TOKEN", "");

        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);
        bottomNavigationView.setSelectedItemId(R.id.transaction);
    }

    TransactionFragment transactionFragment = new TransactionFragment();
    StatsFragment statsFragment = new StatsFragment();
    AccountsFragment accountsFragment = new AccountsFragment();
    MoreFragment moreFragment = new MoreFragment();

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        params.putInt("ButtonId", item.getItemId());
        switch (item.getItemId()) {
            case R.id.transaction:
                if (Common.noads == 1) {
                    if (Constants.REWARDEDQU.equals("1")) {
                        ads.bannerNativeAds(HomeActivity.this, unifiedNative, shimmer_view_container);
                    } else {
                        LoadAd.googlebanner(this, findViewById(R.id.rel_banr));
                    }
                }
                check_internet.check_internet();
                getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, transactionFragment).commit();
                return true;

            case R.id.stats:
                if (Common.noads == 1) {
                    if (Constants.REWARDEDQU.equals("1")) {
                        ads.bannerNativeAds(HomeActivity.this, unifiedNative, shimmer_view_container);
                    } else {
                        LoadAd.googlebanner(this, findViewById(R.id.rel_banr));
                    }
                }
                check_internet.check_internet();
                getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, statsFragment).commit();
                return true;

            case R.id.accounts:
                if (Common.noads == 1) {
                    if (Constants.REWARDEDQU.equals("1")) {
                        ads.bannerNativeAds(HomeActivity.this, unifiedNative, shimmer_view_container);
                    } else {
                        LoadAd.googlebanner(this, findViewById(R.id.rel_banr));
                    }
                }
                check_internet.check_internet();
                getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, accountsFragment).commit();
                return true;

            case R.id.more:
                if (Common.noads == 1) {
                    if (Constants.REWARDEDQU.equals("1")) {
                        ads.bannerNativeAds(HomeActivity.this, unifiedNative, shimmer_view_container);
                    } else {
                        LoadAd.googlebanner(this, findViewById(R.id.rel_banr));
                    }
                }
                check_internet.check_internet();
                getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, moreFragment).commit();
                return true;
        }
        firebaseAnalytics.logEvent("navigation", params);
        return false;
    }

    boolean doubleBackToExitPressedOnce = false;

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        bottomNavigationView.setSelectedItemId(R.id.transaction);
        if (Objects.equals(StatsFragment.fragmentBackPressed, "1")) {
            fragment = new TransactionFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.flFragment, fragment, "Home").addToBackStack("test").commit();
            check_internet.check_internet();
        } else if (Objects.equals(AccountsFragment.fragmentBackPressed, "1")) {
            fragment = new TransactionFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.flFragment, fragment, "Home").addToBackStack("test").commit();
            check_internet.check_internet();
        } else if (Objects.equals(MoreFragment.fragmentBackPressed, "1")) {
            fragment = new TransactionFragment();
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.flFragment, fragment, "Home").addToBackStack("test").commit();
            check_internet.check_internet();
        } else if (Objects.equals(TransactionFragment.fragmentBackPressed, "1")) {
            if (Common.back == 1) {
                fragment = new TransactionFragment();
                FragmentManager fragmentManager = getSupportFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.flFragment, fragment, "Home").addToBackStack("test").commit();
                check_internet.check_internet();
            } else {
                AlertExitDialogue();
            }
        } else {
            if (doubleBackToExitPressedOnce) {
                finishAffinity();
                System.exit(0);
                return;
            }
            doubleBackToExitPressedOnce = true;
            Toast.makeText(this, "Press BACK again to Exit", Toast.LENGTH_SHORT).show();
            new Handler(Looper.getMainLooper()).postDelayed(() -> doubleBackToExitPressedOnce = false, 2000);
        }
    }

    private void AlertExitDialogue() {
        final BottomSheetDialog dialogSortBy = new BottomSheetDialog(HomeActivity.this, R.style.SheetDialog);
        dialogSortBy.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialogSortBy.setContentView(R.layout.exit_dialogue);
        final CardView tv_cancel = dialogSortBy.findViewById(R.id.tv_cancel);
        FrameLayout adNative = dialogSortBy.findViewById(R.id.native_ad_container);
        ShimmerFrameLayout shimmer_view_container = dialogSortBy.findViewById(R.id.shimmer_view_container);
        dialogSortBy.show();
        if (Common.noads == 0) {
            assert shimmer_view_container != null;
            shimmer_view_container.setVisibility(View.GONE);
        } else {
            ads.loadNativeAd(this, adNative, shimmer_view_container);
        }
        assert tv_cancel != null;
        tv_cancel.setOnClickListener(v -> {
            finish();
            finishAffinity();
            System.exit(0);
        });
    }
}