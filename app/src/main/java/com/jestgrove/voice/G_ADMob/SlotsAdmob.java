package com.jestgrove.voice.G_ADMob;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.jestgrove.voice.R;

import java.util.Objects;

import static android.content.ContentValues.TAG;
import static com.jestgrove.voice.G_ADMob.SlotsId.backInterAdNumber;
import static com.jestgrove.voice.G_ADMob.SlotsId.callAdNumber;
import static com.jestgrove.voice.G_ADMob.SlotsId.dynamicReachLimit;
import static com.jestgrove.voice.G_ADMob.SlotsId.manageCTR;
import static com.jestgrove.voice.G_ADMob.SlotsId.pressNumber;
import static com.jestgrove.voice.G_ADMob.SlotsId.showCTRNative;
import static com.jestgrove.voice.G_ADMob.SlotsId.showEveryInter;
import static com.jestgrove.voice.G_ADMob.SlotsId.showNativeAd;


public class SlotsAdmob {

    public static int interAdCount = 1;

    public static InterstitialAd interstitialAds;
    public static int manageCTRStatic = 1;
    private View actionBtn;
    public static int reachLimit = 0;
    public static  RewardedAd rewardedAd;
    private RewardedInterstitialAd rewardedInterstitialAd;
    public static int backInterAdCount = 1;
    public static int backRewardAdCount = 1;

    //    #IntertitialAd
    public void interstitialLoad(Context context) {
        MobileAds.initialize(context, initializationStatus -> {
        });

        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(context, SlotsId.interAdId, adRequest, new InterstitialAdLoadCallback() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                interstitialAds = null;
                super.onAdFailedToLoad(loadAdError);

            }

            @Override
            public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                interstitialAds = null;
                Log.e("Loaded Eroor==","Loaddone"+interstitialAd);
                interstitialAds = interstitialAd;
                super.onAdLoaded(interstitialAd);
            }
        });
    }


    
    public void showInd(Activity context,final Adclick adclick) {
        if(!SlotsId.showIntern){
            adclick.onAdClick();
            return;
        }
//        performAction();
        if ((interstitialAds == null)) {
            interstitialLoad(context);
            adclick.onAdClick();
        }else{
            if(callAdNumber == interAdCount){
                interAdCount = 1;
                interstitialAds.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdClicked() {
                        adclick.onAdClick();
                        super.onAdClicked();
                    }

                    @Override
                    public void onAdDismissedFullScreenContent() {
                        interstitialAds = null;
                        adclick.onAdClick();
                        super.onAdDismissedFullScreenContent();
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                        interstitialLoad(context);
                    }

                    @Override
                    public void onAdImpression() {
                        interstitialLoad(context);
                        super.onAdImpression();
                    }

                    @Override
                    public void onAdShowedFullScreenContent() {
                        super.onAdShowedFullScreenContent();
                    }
                });
                interstitialAds.show(context);

            }else {
                interAdCount++;
                adclick.onAdClick();
            }
        }
    }


    public void showInd1(Activity context,final Adclick adclick) {
        if(!showEveryInter){
            adclick.onAdClick();
            return;
        }

        if ((interstitialAds == null)) {
            interstitialLoad(context);
            adclick.onAdClick();
            return;
        }
        if(backInterAdNumber == backInterAdCount) {
            interstitialAds.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdClicked() {
                    adclick.onAdClick();
                    super.onAdClicked();
                }

                @Override
                public void onAdDismissedFullScreenContent() {
                    interstitialAds = null;
                    adclick.onAdClick();
                    super.onAdDismissedFullScreenContent();
                }

                @Override
                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                    interstitialLoad(context);
                }

                @Override
                public void onAdImpression() {
                    interstitialLoad(context);
                    super.onAdImpression();
                }

                @Override
                public void onAdShowedFullScreenContent() {
                    super.onAdShowedFullScreenContent();
                }
            });
            interstitialAds.show(context);

        }else{
            backInterAdCount++;
            adclick.onAdClick();
        }

    }

//    public void loadRewardAd(Activity footballWebActivity){
//        if(showRewardAd){
//            AdRequest adRequest = new AdRequest.Builder().build();
//            RewardedAd.load(footballWebActivity, SlotsId.rewardedId,
//                    adRequest, new RewardedAdLoadCallback() {
//                        @Override
//                        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                            // Handle the error.
//                            Log.d(TAG, loadAdError.toString());
//                            rewardedAd = null;
//                        }
//
//                        @Override
//                        public void onAdLoaded(@NonNull RewardedAd ad) {
//
//                            rewardedAd = ad;
//                            Log.d(TAG, "Ad was loaded.");
//                        }
//                    });
//        }
//
//    }

//    public void loadRewardIntern(Activity footballWebActivity){
//        if(showRewardAd) {
//            RewardedInterstitialAd.load(footballWebActivity, SlotsId.rewardedInterId,
//                    new AdRequest.Builder().build(), new RewardedInterstitialAdLoadCallback() {
//                        @Override
//                        public void onAdLoaded(RewardedInterstitialAd ad) {
//                            rewardedInterstitialAd = ad;
//
//                        }
//                        @Override
//                        public void onAdFailedToLoad(LoadAdError loadAdError) {
//                            Log.d(TAG, loadAdError.toString());
//                            rewardedInterstitialAd = null;
//                        }
//                    });
//        }
//    }

//   public void manageRewardAds(Activity footballWebActivity, final Adclick adclick){
//       if(showRewardAd) {
//           if(SlotsId.interReward){
//               showRewardInter(footballWebActivity,adclick);
//           }else{
//               showFullRewardAds(footballWebActivity,adclick);
//           }
//       }else{
//           adclick.onAdClick();
//       }
//
//   }

//  public void showRewardInter(Activity footballWebActivity, final Adclick adclick){
//      if(backRewardAdNumber == backRewardAdCount) {
//          if(rewardedInterstitialAd != null){
//              rewardedInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                  @Override
//                  public void onAdClicked() {
//                      // Called when a click is recorded for an ad.
//                      Log.d(TAG, "Ad was clicked.");
//                  }
//
//                  @Override
//                  public void onAdDismissedFullScreenContent() {
//                      // Called when ad is dismissed.
//                      // Set the ad reference to null so you don't show the ad a second time.
//                      Log.d(TAG, "Ad dismissed fullscreen content.");
//                      rewardedInterstitialAd = null;
//                      adclick.onAdClick();
//                  }
//
//                  @Override
//                  public void onAdFailedToShowFullScreenContent(AdError adError) {
//                      // Called when ad fails to show.
//                      Log.e(TAG, "Ad failed to show fullscreen content.");
//                      rewardedInterstitialAd = null;
//                      onFailedShowReward(footballWebActivity,adclick);
//                  }
//
//                  @Override
//                  public void onAdImpression() {
//                      // Called when an impression is recorded for an ad.
//                      Log.d(TAG, "Ad recorded an impression.");
//                  }
//
//                  @Override
//                  public void onAdShowedFullScreenContent() {
//                      // Called when ad is shown.
//                      Log.d(TAG, "Ad showed fullscreen content.");
//                  }
//              });
//              rewardedInterstitialAd.show(footballWebActivity, new OnUserEarnedRewardListener() {
//                  @Override
//                  public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                      // Handle the reward.
//                      Log.d(TAG, "The user earned the reward.");
//                      int rewardAmount = rewardItem.getAmount();
//                      String rewardType = rewardItem.getType();
//                  }
//              });
//
//          }else{
//              adclick.onAdClick();
//          }
//      }else{
//          backInterAdCount++;
//         adclick.onAdClick();
//      }
//
//
//   }

//    public void showFullRewardAds(Activity footballWebActivity, Adclick adclick){
//        if(backRewardAdNumber == backRewardAdCount) {
//            if(rewardedAd != null){
//                rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                    @Override
//                    public void onAdClicked() {
//                        // Called when a click is recorded for an ad.
//                        Log.d(TAG, "Ad was clicked.");
//                    }
//
//                    @Override
//                    public void onAdDismissedFullScreenContent() {
//                        Log.d(TAG, "Ad dismissed fullscreen content.");
//                        rewardedAd = null;
//                        adclick.onAdClick();
//                    }
//
//                    @Override
//                    public void onAdFailedToShowFullScreenContent(AdError adError) {
//                        // Called when ad fails to show.
//                        Log.e(TAG, "Ad failed to show fullscreen content.");
//                        rewardedAd = null;
//                        loadRewardIntern(footballWebActivity);
//                        ProgressDialog progressDialog = new ProgressDialog(footballWebActivity);
//                        progressDialog.setMessage("Ready for Rewards...");
//                        progressDialog.show();
//                        new Handler().postDelayed(new Runnable() {
//                            @Override
//                            public void run() {
//                                progressDialog.dismiss();
//                                onFailedShowInterReward(footballWebActivity,adclick);
//                            }
//                        },1500);
//                    }
//
//                    @Override
//                    public void onAdImpression() {
//                        // Called when an impression is recorded for an ad.
//                        Log.d(TAG, "Ad recorded an impression.");
//                    }
//
//                    @Override
//                    public void onAdShowedFullScreenContent() {
//                        // Called when ad is shown.
//                        Log.d(TAG, "Ad showed fullscreen content.");
//                    }
//                });
//                rewardedAd.show(footballWebActivity, new OnUserEarnedRewardListener() {
//                    @Override
//                    public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                        // Handle the reward.
//                        Log.d(TAG, "The user earned the reward.");
//                        int rewardAmount = rewardItem.getAmount();
//                        String rewardType = rewardItem.getType();
//                    }
//                });
//            }else {
//                loadRewardAd(footballWebActivity);
//            }
//
//        }else {
//            backRewardAdCount++;
//            adclick.onAdClick();
//
//        }
//
//    }

//    public void onFailedShowInterReward(Activity footballWebActivity, Adclick adclick){
//        rewardedInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//            @Override
//            public void onAdClicked() {
//                // Called when a click is recorded for an ad.
//                Log.d(TAG, "Ad was clicked.");
//            }
//
//            @Override
//            public void onAdDismissedFullScreenContent() {
//                // Called when ad is dismissed.
//                // Set the ad reference to null so you don't show the ad a second time.
//                Log.d(TAG, "Ad dismissed fullscreen content.");
//                rewardedInterstitialAd = null;
//                adclick.onAdClick();
//            }
//
//            @Override
//            public void onAdFailedToShowFullScreenContent(AdError adError) {
//                // Called when ad fails to show.
//                Log.e(TAG, "Ad failed to show fullscreen content.");
//                rewardedInterstitialAd = null;
//                adclick.onAdClick();
//
//            }
//
//            @Override
//            public void onAdImpression() {
//                // Called when an impression is recorded for an ad.
//                Log.d(TAG, "Ad recorded an impression.");
//            }
//
//            @Override
//            public void onAdShowedFullScreenContent() {
//                // Called when ad is shown.
//                Log.d(TAG, "Ad showed fullscreen content.");
//            }
//        });
//        if(rewardedInterstitialAd != null){
//            rewardedInterstitialAd.show(footballWebActivity, new OnUserEarnedRewardListener() {
//                @Override
//                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                    // Handle the reward.
//                    Log.d(TAG, "The user earned the reward.");
//                    int rewardAmount = rewardItem.getAmount();
//                    String rewardType = rewardItem.getType();
//                }
//            });
//        }
//    }

//    public void onFailedShowReward(Activity footballWebActivity, Adclick adclick){
//        if(rewardedAd != null){
//            rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
//                @Override
//                public void onAdClicked() {
//                    // Called when a click is recorded for an ad.
//                    Log.d(TAG, "Ad was clicked.");
//                }
//
//                @Override
//                public void onAdDismissedFullScreenContent() {
//                    // Called when ad is dismissed.
//                    // Set the ad reference to null so you don't show the ad a second time.
//                    Log.d(TAG, "Ad dismissed fullscreen content.");
//                    rewardedAd = null;
//                    adclick.onAdClick();
//                }
//
//                @Override
//                public void onAdFailedToShowFullScreenContent(AdError adError) {
//                    // Called when ad fails to show.
//                    Log.e(TAG, "Ad failed to show fullscreen content.");
//                    rewardedAd = null;
//                    adclick.onAdClick();
//                }
//
//                @Override
//                public void onAdImpression() {
//                    // Called when an impression is recorded for an ad.
//                    Log.d(TAG, "Ad recorded an impression.");
//                }
//
//                @Override
//                public void onAdShowedFullScreenContent() {
//                    // Called when ad is shown.
//                    Log.d(TAG, "Ad showed fullscreen content.");
//                }
//            });
//            rewardedAd.show(footballWebActivity, new OnUserEarnedRewardListener() {
//                @Override
//                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
//                    // Handle the reward.
//                    Log.d(TAG, "The user earned the reward.");
//                    int rewardAmount = rewardItem.getAmount();
//                    String rewardType = rewardItem.getType();
//                }
//            });
//        }else {
//
//        }
//
//    }



//    Preload NativeAds =========================================================================================

    public void preLoadNativeAd(final Activity activity) {
        Log.e("NativeId=====Pre","PreloadId"+ SlotsId.nativeAd);
        AdLoader.Builder builder = new AdLoader.Builder(activity, SlotsId.nativeAd);
        builder.forNativeAd(unifiedNativeAd -> {
            Log.d("TAG1234", "preLoadNativeAd: preload ad loaded");
            nativeAds = unifiedNativeAd;
            Log.d("TAG.Ads", "onUnifiedNativeAdLoaded: ");
        });

        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
            }

            @Override
            public void onAdOpened() {
                if (nativeAds != null) {
                    nativeAds.destroy();
                    nativeAds = null;
                    Log.d("TAG", "onAdOpened: nulling preload ad "+ nativeAds);
                }
                preLoadNativeAd(activity);
                super.onAdOpened();
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
                Log.e("Preloadednative","trueLoaded");
            }
        }).build();

        AdRequest adRequest = new AdRequest.Builder().build();
        adLoader.loadAd(adRequest);
    }

    public void preLoadBannerNativeAd(final Activity activity) {
        AdLoader.Builder builder = new AdLoader.Builder(activity, SlotsId.nativeAd3);
        builder.forNativeAd(NativeAd -> {
            Log.d("TAG1234", "preLoadNativeAd: preload ad loaded");
            bannerAd = NativeAd;
            Log.d("TAG.Ads", "onUnifiedNativeAdLoaded: ");
        });

        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
            }

            @Override
            public void onAdOpened() {
                if (bannerAd != null) {
                    bannerAd.destroy();
                    bannerAd = null;
                    Log.d("TAG", "onAdOpened: nulling preload ad "+ nativeAds);
                }
                preLoadBannerNativeAd(activity);
                super.onAdOpened();
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
            }
        }).build();
        AdRequest adRequest = new AdRequest.Builder().build();
        adLoader.loadAd(adRequest);
    }

    public void preLoadSmallNativeAd(final Activity activity) {
        AdLoader.Builder builder = new AdLoader.Builder(activity, SlotsId.nativeAd2);
        builder.forNativeAd(NativeAd -> {
            Log.d("TAG1234", "preLoadNativeAd: preload ad loaded");
            smallNativeAd = NativeAd;
            Log.d("TAG.Ads", "onUnifiedNativeAdLoaded: ");
        });

        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
            }

            @Override
            public void onAdOpened() {
                if (smallNativeAd != null) {
                    smallNativeAd.destroy();
                    smallNativeAd = null;
                    Log.d("TAG", "onAdOpened: nulling preload ad "+ smallNativeAd);
                }
                preLoadSmallNativeAd(activity);
                super.onAdOpened();
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
            }
        }).build();
        AdRequest adRequest = new AdRequest.Builder().build();
        adLoader.loadAd(adRequest);
    }

    public void preLoadSmallNative2Ad(final Activity activity) {
        AdLoader.Builder builder = new AdLoader.Builder(activity, SlotsId.nativeAd2);
        builder.forNativeAd(NativeAd -> {
            Log.d("TAG1234", "preLoadNativeAd: preload ad loaded");
            smallNative2Ad = NativeAd;
            Log.d("TAG.Ads", "onUnifiedNativeAdLoaded: ");
        });

        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(false).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
            }

            @Override
            public void onAdOpened() {
                if (smallNative2Ad != null) {
                    smallNative2Ad.destroy();
                    smallNative2Ad = null;
                    Log.d("TAG", "onAdOpened: nulling preload ad "+ smallNative2Ad);
                }
                preLoadSmallNative2Ad(activity);
                super.onAdOpened();
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
            }

            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
            }
        }).build();
        AdRequest adRequest = new AdRequest.Builder().build();
        adLoader.loadAd(adRequest);
    }

//    ==============================================================================================================

    //    #load Native Ads =========================================================================================
    public void loadNativeAd(final Activity context, final FrameLayout frameLayout, final ShimmerFrameLayout shimmer_view_container) {
        refreshAd(context,frameLayout,shimmer_view_container);
    }

    private void refreshAd(final Activity context, final FrameLayout frameLayout, ShimmerFrameLayout shimmer_view_container) {
        shimmer_view_container.setVisibility(View.VISIBLE);
        shimmer_view_container.startShimmer();
        if (nativeAds != null) {
            Log.d("TAG1234", "preLoadNativeAd: populate preloaded ad");
            populateNativeAd(context, frameLayout,shimmer_view_container);
            nativeAds = null;
            nativeAdvanceRequest(context,frameLayout,shimmer_view_container);
        }else{
            Log.e("nativeAdPopulations ","GoneatPopulation");
            nativeAdvanceRequest(context,frameLayout,shimmer_view_container);
        }
    }

    private void populateNativeAd(final Activity context, final FrameLayout frameLayout, ShimmerFrameLayout shimmer_view_container) {
        if (nativeAds != null) {
            NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                    .inflate(R.layout.adunity, null);
            populateUnifiedNativeAdView(nativeAds, adView,shimmer_view_container);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        }
    }

    void nativeAdvanceRequest(Activity context, FrameLayout frameLayout, ShimmerFrameLayout shimmer_view_container){
        AdLoader.Builder builder = new AdLoader.Builder(context, SlotsId.nativeAd);
        builder.forNativeAd(unifiedNativeAd -> {
            if (nativeAds != null) {
                nativeAds.destroy();
            }
            nativeAds = unifiedNativeAd;
            @SuppressLint("InflateParams") NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                    .inflate(R.layout.adunity, null);
            populateUnifiedNativeAdView(unifiedNativeAd, adView,shimmer_view_container);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        });

        VideoOptions videoOptions = new VideoOptions.Builder()
                .setStartMuted(false)
                .build();

        NativeAdOptions adOptions = new NativeAdOptions.Builder()
                .setVideoOptions(videoOptions)
                .build();

        builder.withNativeAdOptions(adOptions);

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                nativeAdUnified(context,frameLayout,shimmer_view_container);
                super.onAdFailedToLoad(loadAdError);

            }
            @Override
            public void onAdOpened() {
                shimmer_view_container.stopShimmer();
                shimmer_view_container.setVisibility(View.GONE);
            }

            @Override
            public void onAdImpression() {
                shimmer_view_container.stopShimmer();
                shimmer_view_container.setVisibility(View.GONE);
            }
        }).build();
        AdRequest adRequest = new AdRequest.Builder().build();
        adLoader.loadAd(adRequest);

    }

    private void populateUnifiedNativeAdView(NativeAd nativeAd,NativeAdView adView,ShimmerFrameLayout shimmer_view_container) {
        MediaView mediaView = adView.findViewById(R.id.ad_media);
        adView.setMediaView(mediaView);
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));


        ((TextView) Objects.requireNonNull(adView.getHeadlineView())).setText(nativeAd.getHeadline());
        actionBtn = adView.getCallToActionView();



        if (nativeAd.getBody() == null) {
            Objects.requireNonNull(adView.getBodyView()).setVisibility(View.INVISIBLE);
        } else {
            Objects.requireNonNull(adView.getBodyView()).setVisibility(View.VISIBLE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }

        if (nativeAd.getCallToAction() == null) {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.INVISIBLE);
        } else {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.VISIBLE);
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }

        if (nativeAd.getIcon() == null) {
            Objects.requireNonNull(adView.getIconView()).setVisibility(View.GONE);
        } else {
            ((ImageView) Objects.requireNonNull(adView.getIconView())).setImageDrawable(
                    nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }

        adView.setNativeAd(nativeAd);
        shimmer_view_container.stopShimmer();
        shimmer_view_container.setVisibility(View.GONE);

    }


//    ===============================Load BannerAd =============================================

    public void bannerAd(final Activity context, final FrameLayout frameLayout,final ShimmerFrameLayout shimmer_view_container){
        shimmer_view_container.setVisibility(View.VISIBLE);
        shimmer_view_container.startShimmer();

        AdView adView= new AdView(context);
        adView.setAdUnitId(SlotsId.bannerId);
        if(frameLayout != null){
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        }
        final AdSize adSize = getAdSize(context, frameLayout);
        adView.setAdSize(adSize);

        AdRequest adRequest =
                new AdRequest.Builder().build();
        adView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                super.onAdLoaded();

            }

            @Override
            public void onAdClosed() {
                super.onAdClosed();
            }

            @Override
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                Log.e(TAG, "onAdFailedAdaptiveBanner: " + loadAdError.toString());
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
                shimmer_view_container.setVisibility(View.GONE);
                shimmer_view_container.stopShimmer();
            }

            @Override
            public void onAdOpened() {
                super.onAdOpened();
                shimmer_view_container.setVisibility(View.GONE);
                shimmer_view_container.stopShimmer();
            }
        });

        // Start loading the ad in the background.
        adView.loadAd(adRequest);
    }


    public AdSize getAdSize(Context context, FrameLayout adContainerView) {
        // Determine the screen width (less decorations) to use for the ad width.
        Display display = ((Activity) context).getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);

        float density = outMetrics.density;

        float adWidthPixels = adContainerView.getWidth();

        // If the ad hasn't been laid out, default to the full screen width.
        if (adWidthPixels == 0) {
            adWidthPixels = outMetrics.widthPixels;
        }

        int adWidth = (int) (adWidthPixels / density);

        //  return AdSize.getCurrentOrientationBannerAdSizeWithWidth(context, adWidth);
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adWidth);
    }



//    load Banner Native Ads  =====================================================================================


    public void bannerNativeAds(final Activity context, final FrameLayout frameLayout,final ShimmerFrameLayout shimmer_view_container){
        if(!showNativeAd){
            frameLayout.setVisibility(View.GONE);
            shimmer_view_container.setVisibility(View.GONE);
            return;
        }
        frameLayout.setVisibility(View.VISIBLE);
        shimmer_view_container.setVisibility(View.VISIBLE);
        bannerNativeRefreshAd(context,frameLayout,shimmer_view_container);
    }

    private void bannerNativeRefreshAd(final Activity context, final FrameLayout frameLayout,ShimmerFrameLayout shimmer_view_container){
        shimmer_view_container.setVisibility(View.VISIBLE);
        shimmer_view_container.startShimmer();
        if (bannerAd != null) {
            Log.d("TAG1234", "preLoadNativeAd: populate preloaded ad");
            populateNativeBannerAd(context, frameLayout,shimmer_view_container);
            bannerAd = null;
            advanceBannerNativeLoad(context,frameLayout,shimmer_view_container);
        }else{
            advanceBannerNativeLoad(context,frameLayout,shimmer_view_container);
        }
    }

    void advanceBannerNativeLoad(Activity context, final FrameLayout frameLayout, final ShimmerFrameLayout shimmer_view_container){
        AdLoader.Builder builder = new AdLoader.Builder(context, SlotsId.nativeAd3);

        builder.forNativeAd(unifiedNativeAd -> {
            if (bannerAd != null) {
                bannerAd.destroy();
            }
            bannerAd = unifiedNativeAd;
            @SuppressLint("InflateParams") NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                    .inflate(R.layout.bannnernative, null);
            bannerNativeAdView(unifiedNativeAd, adView,shimmer_view_container);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        });

        VideoOptions videoOptions = new VideoOptions.Builder()
                .setStartMuted(false)
                .build();

        NativeAdOptions adOptions = new NativeAdOptions.Builder()
                .setVideoOptions(videoOptions)
                .build();

        builder.withNativeAdOptions(adOptions);

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                bannerAd(context,frameLayout,shimmer_view_container);

                super.onAdFailedToLoad(loadAdError);
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
                shimmer_view_container.setVisibility(View.GONE);
                shimmer_view_container.stopShimmer();
            }

            @Override
            public void onAdOpened() {
                super.onAdOpened();
                shimmer_view_container.setVisibility(View.GONE);
                shimmer_view_container.stopShimmer();
            }
        }).build();
        AdRequest adRequest = new AdRequest.Builder()
                .build();

        adLoader.loadAd(adRequest);
    }

    private void populateNativeBannerAd(final Activity context, final FrameLayout frameLayout, final ShimmerFrameLayout shimmer_view_container) {
        if (bannerAd != null) {
            Log.d("TAG", "populateNativeAd: populating ad "+bannerAd);

            NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                    .inflate(R.layout.bannnernative, null);
            bannerNativeAdView(bannerAd, adView,shimmer_view_container);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        }
    }

    private void bannerNativeAdView(NativeAd nativeAd, NativeAdView adView, ShimmerFrameLayout shimmerFrameLayout) {

        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_advertiser));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
//        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
        actionBtn = adView.getCallToActionView();

        ((TextView) Objects.requireNonNull(adView.getHeadlineView())).setText(nativeAd.getHeadline());

        if (nativeAd.getCallToAction() == null) {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.INVISIBLE);
        } else {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.VISIBLE);
        }

        if (nativeAd.getIcon() == null) {
            Objects.requireNonNull(adView.getIconView()).setVisibility(View.GONE);
        } else {
            ((ImageView) Objects.requireNonNull(adView.getIconView())).setImageDrawable(nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getStarRating() == null) {
            Objects.requireNonNull(adView.getStarRatingView()).setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) Objects.requireNonNull(adView.getStarRatingView()))
                    .setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }




        if (nativeAd.getBody() == null) {
            Objects.requireNonNull(adView.getBodyView()).setVisibility(View.INVISIBLE);
        } else {
            ((TextView) Objects.requireNonNull(adView.getBodyView())).setText(nativeAd.getBody());
            adView.getBodyView().setVisibility(View.VISIBLE);
        }
        adView.setNativeAd(nativeAd);
        shimmerFrameLayout.setVisibility(View.GONE);
        shimmerFrameLayout.stopShimmer();
//
//        adView.setNativeAd(nativeAd);
    }

//    #LoadUnifiedNative  ==========================================================================================

    public void nativeAdUnified(final Activity context, final FrameLayout frameLayout , final ShimmerFrameLayout shimmerFrameLayout){
        if(!showNativeAd){
            frameLayout.setVisibility(View.GONE);
            shimmerFrameLayout.setVisibility(View.GONE);
            return;
        }
        frameLayout.setVisibility(View.VISIBLE);
        shimmerFrameLayout.setVisibility(View.VISIBLE);

        if(showCTRNative){
            nativeAdUnifiedRefreshAd(context,frameLayout,shimmerFrameLayout);
        }else{
            nativeAdUnifiedRefreshAd2(context,frameLayout,shimmerFrameLayout);
        }

    }

    void populateUnifiedAd(Activity context, FrameLayout frameLayout,ShimmerFrameLayout shimmer_view_container ){
        Log.e("Ad2","Uni2");

        NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                .inflate(R.layout.ads_unified, null);
        ads_UnifiedNativeAdView(smallNativeAd, adView,shimmer_view_container);
        frameLayout.removeAllViews();
        frameLayout.addView(adView);
    }

    private void ads_UnifiedNativeAdView(NativeAd nativeAd, NativeAdView adView,ShimmerFrameLayout shimmer_view_container) {
        MediaView mediaView = adView.findViewById(R.id.ad_media);
        mediaView.setMediaContent(nativeAd.getMediaContent());
        mediaView.setImageScaleType(ImageView.ScaleType.CENTER_CROP);
        adView.setMediaView(mediaView);
        mediaView.setVisibility(View.GONE);


        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setBodyView(adView.findViewById(R.id.ad_advertiser));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_body));
        actionBtn = adView.getCallToActionView();

//        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
//        adView.setStoreView(adView.findViewById(R.id.ad_store));
//        adView.setPriceView(adView.findViewById(R.id.ad_price));
//        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));

        ((TextView) Objects.requireNonNull(adView.getHeadlineView())).setText(nativeAd.getHeadline());
        ((TextView) Objects.requireNonNull(adView.getAdvertiserView())).setText(nativeAd.getAdvertiser());



        if(nativeAd.getAdvertiser() == null){
            Objects.requireNonNull(adView.getAdvertiserView()).setVisibility(View.GONE);
        }else{
            ((TextView) Objects.requireNonNull(adView.getAdvertiserView())).setText(nativeAd.getAdvertiser());

        }


        if (nativeAd.getBody() == null) {
            Objects.requireNonNull(adView.getBodyView()).setVisibility(View.GONE);
        } else {
            ((TextView) Objects.requireNonNull(adView.getBodyView())).setText(nativeAd.getBody());
        }

        if (nativeAd.getCallToAction() == null) {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.INVISIBLE);
        } else {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.VISIBLE);
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());

        }

        if (nativeAd.getIcon() == null) {
            Objects.requireNonNull(adView.getIconView()).setVisibility(View.GONE);
        } else {
            ((ImageView) Objects.requireNonNull(adView.getIconView())).setImageDrawable(
                    nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }
        Log.e("Ad3","Uni3");

        shimmer_view_container.stopShimmer();
        shimmer_view_container.setVisibility(View.GONE);
        adView.setNativeAd(nativeAd);

    }

    void adUnifiedRefresh(Activity context, FrameLayout frameLayout , ShimmerFrameLayout shimmer_view_container){
        AdLoader.Builder builder = new AdLoader.Builder(context, SlotsId.nativeAd2);

        builder.forNativeAd(unifiedNativeAd -> {
            if (smallNativeAd != null) {
                smallNativeAd.destroy();
            }
            smallNativeAd = unifiedNativeAd;
            @SuppressLint("InflateParams") NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                    .inflate(R.layout.ads_unified, null);
            ads_UnifiedNativeAdView(unifiedNativeAd, adView ,shimmer_view_container);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        });

        VideoOptions videoOptions = new VideoOptions.Builder()
                .setStartMuted(false)
                .build();

        NativeAdOptions adOptions = new NativeAdOptions.Builder()
                .setVideoOptions(videoOptions)
                .build();

        builder.withNativeAdOptions(adOptions);

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);

            }
            @Override
            public void onAdOpened() {
                shimmer_view_container.stopShimmer();
                shimmer_view_container.setVisibility(View.GONE);
            }

            @Override
            public void onAdImpression() {
                shimmer_view_container.stopShimmer();
                shimmer_view_container.setVisibility(View.GONE);
            }
        }).build();
        AdRequest adRequest = new AdRequest.Builder()
                .build();

        adLoader.loadAd(adRequest);
        shimmer_view_container.stopShimmer();
        shimmer_view_container.setVisibility(View.GONE);


    }

    private void nativeAdUnifiedRefreshAd(final Activity context, final FrameLayout frameLayout, final ShimmerFrameLayout shimmer_view_container){
        shimmer_view_container.setVisibility(View.VISIBLE);
        shimmer_view_container.startShimmer();
        Log.e("Ad1","Uni1");
        if (smallNativeAd != null) {
            Log.d("TAG1234", "preLoadNativeAd: populate preloaded ad");
            populateUnifiedAd(context,frameLayout,shimmer_view_container);
            smallNativeAd = null;
            adUnifiedRefresh(context,frameLayout,shimmer_view_container);
        }else{
            adUnifiedRefresh(context,frameLayout,shimmer_view_container);
        }

//        AdLoader.Builder builder = new AdLoader.Builder(context, SecureIdFile.nativeAd);
//
//        builder.forNativeAd(unifiedNativeAd -> {
//            if (smallNativeAd != null) {
//                smallNativeAd.destroy();
//            }
//            smallNativeAd = unifiedNativeAd;
//            @SuppressLint("InflateParams") NativeAdView adView = (NativeAdView) context.getLayoutInflater()
//                    .inflate(R.layout.ads_unified, null);
//            ads_UnifiedNativeAdView(unifiedNativeAd, adView);
//            frameLayout.removeAllViews();
//            frameLayout.addView(adView);
//        });
//
//        VideoOptions videoOptions = new VideoOptions.Builder()
//                .setStartMuted(false)
//                .build();
//
//        NativeAdOptions adOptions = new NativeAdOptions.Builder()
//                .setVideoOptions(videoOptions)
//                .build();
//
//        builder.withNativeAdOptions(adOptions);
//
//        AdLoader adLoader = builder.withAdListener(new AdListener() {
//            @Override
//            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
//                facebookPromotion.loadUnifiedNativeAd(context,frameLayout);
//                super.onAdFailedToLoad(loadAdError);
////                applovin.createUnifiedNativeAdLoader(context,frameLayout);
//
//            }
//
//            @Override
//            public void onAdImpression() {
//                shimmer_view_container.stopShimmer();
//                shimmer_view_container.setVisibility(View.GONE);
//            }
//
//            @Override
//            public void onAdOpened() {
//                shimmer_view_container.stopShimmer();
//                shimmer_view_container.setVisibility(View.GONE);
//            }
//        }).build();
//        AdRequest adRequest = new AdRequest.Builder()
//                .build();
//
//        adLoader.loadAd(adRequest);

    }


//    Load Unified Native2 =========================================================================================


    public void nativeAdUnified2(final Activity context, final FrameLayout frameLayout){
//        nativeAdUnifiedRefreshAd2(context,frameLayout,);

    }

    private void nativeAdUnifiedRefreshAd2(final Activity context, final FrameLayout frameLayout, ShimmerFrameLayout shimmerFrameLayout){
        if (smallNative2Ad != null) {
            Log.d("TAG1234", "preLoadNativeAd: populate preloaded ad");
            populateNativeunified2Ad(context, frameLayout,shimmerFrameLayout);
            smallNative2Ad = null;
            adUnifiedRefresh2(context,frameLayout,shimmerFrameLayout);
        }else{
            adUnifiedRefresh2(context,frameLayout,shimmerFrameLayout);
        }
    }

    private void populateNativeunified2Ad(final Activity context, final FrameLayout frameLayout, final ShimmerFrameLayout shimmerFrameLayout) {
        if (smallNative2Ad != null) {
            Log.d("TAG", "populateNativeAd: populating ad "+smallNative2Ad);

            NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                    .inflate(R.layout.ads_unified2, null);
            ads_UnifiedNativeAdView2(smallNative2Ad, adView , shimmerFrameLayout);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        }
    }

    void adUnifiedRefresh2(Activity context, FrameLayout frameLayout, ShimmerFrameLayout shimmerFrameLayout){
        AdLoader.Builder builder = new AdLoader.Builder(context, SlotsId.nativeAd2);

        builder.forNativeAd(unifiedNativeAd -> {
            if (smallNative2Ad != null) {
                smallNative2Ad.destroy();
            }
            smallNative2Ad = unifiedNativeAd;
            @SuppressLint("InflateParams") NativeAdView adView = (NativeAdView) context.getLayoutInflater()
                    .inflate(R.layout.ads_unified2, null);
            ads_UnifiedNativeAdView2(unifiedNativeAd, adView,shimmerFrameLayout);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        });

        VideoOptions videoOptions = new VideoOptions.Builder()
                .setStartMuted(false)
                .build();

        NativeAdOptions adOptions = new NativeAdOptions.Builder()
                .setVideoOptions(videoOptions)
                .build();

        builder.withNativeAdOptions(adOptions);

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                super.onAdFailedToLoad(loadAdError);
                bannerNativeAds(context,frameLayout,shimmerFrameLayout);

            }

            @Override
            public void onAdOpened() {
                super.onAdOpened();
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(View.GONE);
            }

            @Override
            public void onAdImpression() {
                super.onAdImpression();
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(View.GONE);
            }
        }).build();
        AdRequest adRequest = new AdRequest.Builder()
                .build();

        adLoader.loadAd(adRequest);
    }

    private void ads_UnifiedNativeAdView2(NativeAd nativeAd, NativeAdView adView,ShimmerFrameLayout shimmerFrameLayout ) {
//        MediaView mediaView = adView.findViewById(R.id.ad_media);
//        mediaView.setMediaContent(nativeAd.getMediaContent());
//        mediaView.setImageScaleType(ImageView.ScaleType.CENTER_CROP);
//        adView.setMediaView(mediaView);
//        mediaView.setVisibility(View.GONE);


        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
//        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
//        adView.setStoreView(adView.findViewById(R.id.ad_store));
//        adView.setPriceView(adView.findViewById(R.id.ad_price));
//        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
        actionBtn = adView.getCallToActionView();

        ((TextView) Objects.requireNonNull(adView.getHeadlineView())).setText(nativeAd.getHeadline());

        if (nativeAd.getBody() == null) {
            Objects.requireNonNull(adView.getBodyView()).setVisibility(View.INVISIBLE);
        } else {
            ((TextView) Objects.requireNonNull(adView.getBodyView())).setText(nativeAd.getBody());
        }

        if (nativeAd.getCallToAction() == null) {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.INVISIBLE);
        } else {
            Objects.requireNonNull(adView.getCallToActionView()).setVisibility(View.VISIBLE);
            ((TextView) adView.getCallToActionView()).setText(nativeAd.getCallToAction());

        }

        if (nativeAd.getIcon() == null) {
            Objects.requireNonNull(adView.getIconView()).setVisibility(View.GONE);
        } else {
            ((ImageView) Objects.requireNonNull(adView.getIconView())).setImageDrawable(
                    nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }
        adView.setNativeAd(nativeAd);
        shimmerFrameLayout.stopShimmer();
        shimmerFrameLayout.setVisibility(View.GONE);
    }

    public void performAction(){
        if (pressNumber == manageCTRStatic && manageCTR && reachLimit <= dynamicReachLimit) {
            manageCTRStatic = 1;
            reachLimit++;
            if (actionBtn != null){
                actionBtn.performClick();
            }
        }else{
            manageCTRStatic++;
        }

    }

    public  static  NativeAd nativeAds;
    public  static  NativeAd smallNativeAd;
    public  static  NativeAd smallNative2Ad;
    private static  NativeAd bannerAd;
}
