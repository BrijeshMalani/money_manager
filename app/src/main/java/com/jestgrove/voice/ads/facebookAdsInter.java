package com.jestgrove.voice.ads;

import android.app.Activity;
import android.util.Log;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;

public class facebookAdsInter {

    public static InterstitialAd interstitialAd;
    public void loadFBInter(Activity activity){
        interstitialAd = new InterstitialAd(activity, Constants.FBINT);

        InterstitialAdListener madlistner = null;

        InterstitialAdListener finalMadlistner = madlistner;
        madlistner = new InterstitialAdListener() {
            @Override
            public void onInterstitialDisplayed(Ad ad) {

            }
            @Override
            public void onInterstitialDismissed(Ad ad) {
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(finalMadlistner).build());
            }

            @Override
            public void onError(Ad ad, AdError adError) {
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(finalMadlistner).build());
                Log.e("Aderror======", "aderror==" + adError);
                /// on error ad loading

            }

            @Override
            public void onAdLoaded(Ad ad) {
                Log.e("===AdLoader===", "adLoaded==" + ad);

            }

            @Override
            public void onAdClicked(Ad ad) {
                //// on ad clicked

            }

            @Override
            public void onLoggingImpression(Ad ad) {

            }
        };
        interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(madlistner).build());
    }
}
