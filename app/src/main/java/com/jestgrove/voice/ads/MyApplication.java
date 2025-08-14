package com.jestgrove.voice.ads;

import android.app.Activity;

import androidx.annotation.NonNull;
import androidx.multidex.MultiDexApplication;

import com.google.android.gms.ads.MobileAds;
import com.jestgrove.voice.utils.Common;

public class MyApplication extends MultiDexApplication {

    AppOpenManager appOpenManager;

    @Override
    public void onCreate() {
        super.onCreate();

//        if (Common.noads == 1) {
            MobileAds.initialize(this, initializationStatus -> {
            });
            appOpenManager = new AppOpenManager(this);
//        }
    }

    public interface OnShowAdCompleteListener {
        void onShowAdComplete();
    }

    public void showAdIfAvailable(@NonNull Activity activity, @NonNull OnShowAdCompleteListener onShowAdCompleteListener) {
        appOpenManager.showAdIfSplashAvailable(activity, onShowAdCompleteListener);
    }
}