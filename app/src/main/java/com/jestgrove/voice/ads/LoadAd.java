package com.jestgrove.voice.ads;

import static com.jestgrove.voice.ads.Constants.callAdNumber;
import static com.jestgrove.voice.ads.facebookAdsInter.interstitialAd;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.jestgrove.voice.R;

import java.util.ArrayList;
import java.util.List;

public class LoadAd {
    //    private static NativeAd nativeAd;
    private static LinearLayout adView;
    private static com.google.android.gms.ads.nativead.NativeAd nativeAd1;
    public static Dialog customDialog;
    public static Dialog customDialoga;
    private static NativeAd nativeAd;
    public static InterstitialAd interstitialAds;
    public static int intertitialCount = 1;
    facebookAdsInter facebookPromotion = new facebookAdsInter();

    public void interstitialLoad(Context context) {
        MobileAds.initialize(context, initializationStatus -> {
        });

        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(context, Constants.INTERTIALS_AD, adRequest, new InterstitialAdLoadCallback() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                Log.e("Load ERROR===", "loaderror++" + loadAdError);
                interstitialAds = null;
                super.onAdFailedToLoad(loadAdError);
            }

            @Override
            public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                Log.e("Loaded Eroor==", "Loaddone" + interstitialAd);
                interstitialAds = interstitialAd;
                super.onAdLoaded(interstitialAd);
            }
        });
    }

    public void showInd(Activity context, final Adclick adclick) {
        Log.e("IntetitialAds======", "InteraLoaded" + interstitialAds);

        if ((interstitialAds == null)) {
            Log.e("Reach here======", "Reachhere===interstitialAds");
//            adclick.onAdClick();
            //Call FaceboookAds
            if (interstitialAd != null && interstitialAd.isAdLoaded()) {
                adclick.onAdClick();
                interstitialAd.show();
            } else {
                facebookPromotion.loadFBInter(context);
                ProgressDialog progressDialog = new ProgressDialog(context);
                progressDialog.show();
                progressDialog.setMessage("Please Wait...");
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        progressDialog.dismiss();
                        if (interstitialAd != null && facebookAdsInter.interstitialAd.isAdLoaded()) {
                            adclick.onAdClick();
                            interstitialAd.show();
                        } else {
                            adclick.onAdClick();
                        }
                    }
                }, 2500);
            }
        } else {
            Log.e("Reach here======", "Googleee===interstitialAds");

            if (callAdNumber == intertitialCount) {
                intertitialCount = 1;
                interstitialAds.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdClicked() {
                        adclick.onAdClick();
                        super.onAdClicked();
                    }

                    @Override
                    public void onAdDismissedFullScreenContent() {
                        adclick.onAdClick();
                        super.onAdDismissedFullScreenContent();
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(@NonNull com.google.android.gms.ads.AdError adError) {
                        if (interstitialAd != null && interstitialAd.isAdLoaded()) {
                            adclick.onAdClick();
                            interstitialAd.show();

                        } else {
                            facebookPromotion.loadFBInter(context);
                            ProgressDialog progressDialog = new ProgressDialog(context);
                            progressDialog.show();
                            progressDialog.setMessage("Please Wait...");
                            new Handler().postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    progressDialog.dismiss();
                                    if (interstitialAd != null && facebookAdsInter.interstitialAd.isAdLoaded()) {
                                        adclick.onAdClick();
                                        interstitialAd.show();
                                    } else {
                                        adclick.onAdClick();
                                    }
                                }
                            }, 2500);
                        }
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

            } else {
                intertitialCount++;
                adclick.onAdClick();
                return;
            }

        }
    }

   /* public static void showAdsDialog(Activity activity) {
        System.out.println("Show");
        Dialog dialog = customDialog;
        if (dialog != null) {
            dialog.dismiss();
            customDialog = null;
        }
        customDialog = new Dialog(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.ads_dialog, (ViewGroup) null);
        customDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        customDialog.setCancelable(false);
        customDialog.setContentView(inflate);
        if (!customDialog.isShowing() && !activity.isFinishing()) {
            customDialog.show();
        }
    }*/

    public static void hideAdsDialog() {
        System.out.println("Hide");
        Dialog dialog = customDialog;
        if (dialog != null && dialog.isShowing()) {
            customDialog.dismiss();
        }
    }

    public static void interAdsDialog(Activity activity) {
        System.out.println("Show");
        Dialog dialog = customDialoga;
        if (dialog != null) {
            dialog.dismiss();
            customDialoga = null;
        }
        customDialoga = new Dialog(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.ads_dialog1, (ViewGroup) null);
        customDialoga.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        customDialoga.setCancelable(false);
        customDialoga.setContentView(inflate);
        if (!customDialoga.isShowing() && !activity.isFinishing()) {
            customDialoga.show();
        }
    }

    public static void hideinterAdsDialog() {
        System.out.println("Hide");
        Dialog dialog = customDialoga;
        if (dialog != null && dialog.isShowing()) {
            customDialoga.dismiss();
        }
    }

    public static void LoadLogin(Activity activity) {
        System.out.println("Show");
        Dialog dialog = customDialoga;
        if (dialog != null) {
            dialog.dismiss();
            customDialoga = null;
        }
        customDialoga = new Dialog(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.load_dialog, (ViewGroup) null);
        customDialoga.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        customDialoga.setCancelable(false);
        customDialoga.setContentView(inflate);
        if (!customDialoga.isShowing() && !activity.isFinishing()) {
            customDialoga.show();
        }
    }

    public static void LoadLoginhideinterDialog() {
        System.out.println("Hide");
        Dialog dialog = customDialoga;
       /* if (dialog != null && dialog.isShowing()) {
            customDialoga.dismiss();
        }*/

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (dialog != null && dialog.isShowing()) {
                    customDialoga.dismiss();
                }
            }
        }, 500);
    }

    public static void facebookbanner(final Activity activity, final RelativeLayout adContainer, LinearLayout qubanner) {
        com.facebook.ads.AdView adView = new com.facebook.ads.AdView(activity, Constants.FBBANNER, com.facebook.ads.AdSize.BANNER_HEIGHT_50);
        adContainer.addView(adView);
        adView.loadAd();

        adView.buildLoadAdConfig().withAdListener(new com.facebook.ads.AdListener() {
            @Override
            public void onError(Ad ad, AdError adError) {
//                googlebanner(activity, adContainer, qubanner);
                Log.e("fbaderror", String.valueOf(adError));
//                Toast.makeText(activity, "facebookbanner"+adError,Toast.LENGTH_LONG).show();
                if (Constants.GameZob.equals("")) {
                } else {
                    qubanner.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onAdLoaded(Ad ad) {

            }

            @Override
            public void onAdClicked(Ad ad) {

            }

            @Override
            public void onLoggingImpression(Ad ad) {

            }
        });
    }

    public static void facebookbanner(final Activity activity, final RelativeLayout adContainer) {
        com.facebook.ads.AdView adView = new com.facebook.ads.AdView(activity, Constants.FBBANNER, com.facebook.ads.AdSize.BANNER_HEIGHT_50);
        adContainer.addView(adView);
        adView.loadAd();

        adView.buildLoadAdConfig().withAdListener(new com.facebook.ads.AdListener() {
            @Override
            public void onError(Ad ad, AdError adError) {
//                googlebanner(activity, adContainer, qubanner);
//                Log.d("error" adError);
//                Toast.makeText(activity, "facebookbanner"+adError,Toast.LENGTH_LONG).show();
            }

            @Override
            public void onAdLoaded(Ad ad) {

            }

            @Override
            public void onAdClicked(Ad ad) {

            }

            @Override
            public void onLoggingImpression(Ad ad) {

            }
        });
    }

    public static void googlebanner(final Activity activity, final RelativeLayout admobad, LinearLayout qubanner) {
        AdView madView = new AdView(activity);
        madView.setAdUnitId(Constants.BANNER_AD);
        admobad.addView(madView);
        AdRequest adRequest = new AdRequest.Builder().build();
        Display display = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);
        float widthPixels = outMetrics.widthPixels;
        float density = outMetrics.density;
        int adWidth = (int) (widthPixels / density);
        com.google.android.gms.ads.AdSize adSize = com.google.android.gms.ads.AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, adWidth);
        madView.setAdSize(adSize);

        madView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                // Code to be executed when an ad finishes loading.
                super.onAdLoaded();
                if (admobad != null) {
                    admobad.removeAllViews();
                }
                admobad.addView(madView);
//                qubanner.setVisibility(View.GONE);
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                super.onAdFailedToLoad(adError);
                Log.e("Aderror", adError.getMessage());
                facebookbanner(activity, admobad, qubanner);
            }

            @Override
            public void onAdOpened() {
                // Code to be executed when an ad opens an overlay that
                // covers the screen.
            }

            @Override
            public void onAdClicked() {
                // Code to be executed when the user clicks on an ad.
            }

            public void onAdLeftApplication() {
                // Code to be executed when the user has left the app.
            }

            @Override
            public void onAdClosed() {
                // Code to be executed when the user is about to return
                // to the app after tapping on an ad.
            }
        });
        madView.loadAd(adRequest);
    }

    public static void googlebanner(final Activity activity, final RelativeLayout admobad) {
        AdView madView = new AdView(activity);
        madView.setAdUnitId(Constants.BANNER_AD);
        admobad.addView(madView);
        AdRequest adRequest = new AdRequest.Builder().build();
        Display display = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);
        float widthPixels = outMetrics.widthPixels;
        float density = outMetrics.density;
        int adWidth = (int) (widthPixels / density);
        com.google.android.gms.ads.AdSize adSize = com.google.android.gms.ads.AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, adWidth);
        madView.setAdSize(adSize);

        madView.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                // Code to be executed when an ad finishes loading.
                super.onAdLoaded();
                if (admobad != null) {
                    admobad.removeAllViews();
                }
                admobad.addView(madView);
//                qubanner.setVisibility(View.GONE);
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                super.onAdFailedToLoad(adError);
                Log.e("Aderror", adError.getMessage());
                facebookbanner(activity, admobad);
            }

            @Override
            public void onAdOpened() {
                // Code to be executed when an ad opens an overlay that
                // covers the screen.
            }

            @Override
            public void onAdClicked() {
                // Code to be executed when the user clicks on an ad.
            }

            public void onAdLeftApplication() {
                // Code to be executed when the user has left the app.
            }

            @Override
            public void onAdClosed() {
                // Code to be executed when the user is about to return
                // to the app after tapping on an ad.
            }
        });
        madView.loadAd(adRequest);
    }

    public static void loadNativeAda(final Activity activity, LinearLayout qunative) {
        nativeAd = new NativeAd(activity, Constants.FBNAITVE);
        nativeAd.loadAd(nativeAd.buildLoadAdConfig().withAdListener(new NativeAdListener() {
            @Override
            public void onMediaDownloaded(Ad ad) {
            }

            @Override
            public void onError(Ad ad, AdError adError) {
                LoadAd.hideAdsDialog();
//                Toast.makeText(activity, "Facebook Native"+adError,Toast.LENGTH_LONG).show();
                if (Constants.GameZob.equals("")) {
                } else {
                    qunative.setVisibility(View.VISIBLE);
                }
             /*   if (Constants.NATIVE_AD != null && !Constants.NATIVE_AD.equals("") && !Constants.NATIVE_AD.equals("null")) {
                    refreshAda(activity);
                }*/
            }

            @Override
            public void onAdLoaded(Ad ad) {
                inflateAda(nativeAd, activity);
                LoadAd.hideAdsDialog();
                qunative.setVisibility(View.GONE);
            }

            @Override
            public void onAdClicked(Ad ad) {
            }

            @Override
            public void onLoggingImpression(Ad ad) {
            }
        }).build());
    }

    public static void loadNativeAda(final Activity activity) {
        nativeAd = new NativeAd(activity, Constants.FBNAITVE);
        nativeAd.loadAd(nativeAd.buildLoadAdConfig().withAdListener(new NativeAdListener() {
            @Override
            public void onMediaDownloaded(Ad ad) {
            }

            @Override
            public void onError(Ad ad, AdError adError) {
                LoadAd.hideAdsDialog();
//                Toast.makeText(activity, "facebook Native"+adError,Toast.LENGTH_LONG).show();
                if (Constants.GameZob.equals("")) {
                } else {
//                qunative.setVisibility(View.VISIBLE);
                }
             /*   if (Constants.NATIVE_AD != null && !Constants.NATIVE_AD.equals("") && !Constants.NATIVE_AD.equals("null")) {
                    refreshAda(activity);
                }*/
            }

            @Override
            public void onAdLoaded(Ad ad) {
                inflateAda(nativeAd, activity);
                LoadAd.hideAdsDialog();
//                qunative.setVisibility(View.GONE);
            }

            @Override
            public void onAdClicked(Ad ad) {
            }

            @Override
            public void onLoggingImpression(Ad ad) {
            }
        }).build());
    }

    private static void inflateAda(NativeAd nativeAd, final Activity activity) {
        nativeAd.unregisterView();
        LayoutInflater inflater = LayoutInflater.from(activity);
        NativeAdLayout nativeAdLayout = (NativeAdLayout) activity.findViewById(R.id.native_ad_container);

        adView = (LinearLayout) inflater.inflate(R.layout.native_ad_layout, nativeAdLayout, false);
        nativeAdLayout.addView(adView);
        LinearLayout adChoicesContainer = (LinearLayout) activity.findViewById(R.id.ad_choices_container);
        AdOptionsView adOptionsView = new AdOptionsView(activity, nativeAd, nativeAdLayout);
        adChoicesContainer.removeAllViews();
        adChoicesContainer.addView(adOptionsView, 0);
        MediaView nativeAdIcon = (MediaView) adView.findViewById(R.id.native_ad_icon);
        TextView nativeAdTitle = (TextView) adView.findViewById(R.id.native_ad_title);
        MediaView nativeAdMedia = (MediaView) adView.findViewById(R.id.native_ad_media);
        TextView nativeAdSocialContext = (TextView) adView.findViewById(R.id.native_ad_social_context);
        TextView nativeAdBody = (TextView) adView.findViewById(R.id.native_ad_body);
        TextView sponsoredLabel = (TextView) adView.findViewById(R.id.native_ad_sponsored_label);
        Button nativeAdCallToAction = (Button) adView.findViewById(R.id.native_ad_call_to_action);
        FrameLayout frm_media = (FrameLayout) adView.findViewById(R.id.frm_media);
        frm_media.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
        nativeAdTitle.setText(nativeAd.getAdvertiserName());
        nativeAdBody.setText(nativeAd.getAdBodyText());
        nativeAdSocialContext.setText(nativeAd.getAdSocialContext());
        nativeAdCallToAction.setVisibility(nativeAd.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);
        nativeAdCallToAction.setText(nativeAd.getAdCallToAction());
        sponsoredLabel.setText(nativeAd.getSponsoredTranslation());
        List<View> clickableViews = new ArrayList<>();
        clickableViews.add(nativeAdTitle);
        clickableViews.add(nativeAdCallToAction);
        nativeAd.registerViewForInteraction(
                adView,
                nativeAdMedia,
                nativeAdIcon,
                clickableViews);
    }

    public static void refreshAda(final Activity activity) {
        AdLoader.Builder builder = new AdLoader.Builder(activity, Constants.NATIVE_AD);
        builder.forNativeAd(new com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(@NonNull com.google.android.gms.ads.nativead.NativeAd unifiedNativeAd) {
                if (nativeAd1 != null) {
                    nativeAd1.destroy();
                }
                nativeAd1 = unifiedNativeAd;
                FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.fl_adplaceholder);
                NativeAdView adView = (NativeAdView) activity.getLayoutInflater().inflate(R.layout.ad_unified_1, null);
                populateUnifiedNativeAdView(unifiedNativeAd, adView);
                frameLayout.removeAllViews();
                frameLayout.addView(adView);
                LoadAd.hideAdsDialog();
            }
        });

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(LoadAdError errorCode) {
                LoadAd.hideAdsDialog();
                loadNativeAda(activity);
//              loadNativeAda(activity);
            }
        }).build();
        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void refreshAda(final Activity activity, LinearLayout qunative) {
        AdLoader.Builder builder = new AdLoader.Builder(activity, Constants.NATIVE_AD);
        builder.forNativeAd(new com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(@NonNull com.google.android.gms.ads.nativead.NativeAd unifiedNativeAd) {
                if (nativeAd1 != null) {
                    nativeAd1.destroy();
                }
                nativeAd1 = unifiedNativeAd;
                FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.fl_adplaceholder);
                NativeAdView adView = (NativeAdView) activity.getLayoutInflater().inflate(R.layout.ad_unified_1, null);
                populateUnifiedNativeAdView(unifiedNativeAd, adView);
                frameLayout.removeAllViews();
                frameLayout.addView(adView);
                LoadAd.hideAdsDialog();
                qunative.setVisibility(View.GONE);

            }
        });

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(LoadAdError errorCode) {
                LoadAd.hideAdsDialog();
                loadNativeAda(activity, qunative);
//                Toast.makeText(activity.getApplicationContext(), "Failed to load native ad: " + errorCode, Toast.LENGTH_SHORT).show();
            }
        }).build();
        adLoader.loadAd(new AdRequest.Builder().build());
    }

    private static void populateUnifiedNativeAdView(com.google.android.gms.ads.nativead.NativeAd nativeAd, NativeAdView adView) {
        com.google.android.gms.ads.nativead.MediaView mediaView = (com.google.android.gms.ads.nativead.MediaView) adView.findViewById(R.id.ad_media);
        adView.setMediaView(mediaView);
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setPriceView(adView.findViewById(R.id.ad_price));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setStoreView(adView.findViewById(R.id.ad_store));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.INVISIBLE);
        } else {
            adView.getBodyView().setVisibility(View.VISIBLE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }
        if (nativeAd.getCallToAction() == null) {
            adView.getCallToActionView().setVisibility(View.INVISIBLE);
        } else {
            adView.getCallToActionView().setVisibility(View.VISIBLE);
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }
        if (nativeAd.getIcon() == null) {
            adView.getIconView().setVisibility(View.GONE);
        } else {
            ((ImageView) adView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }
        if (nativeAd.getPrice() == null) {
            adView.getPriceView().setVisibility(View.INVISIBLE);
        } else {
            adView.getPriceView().setVisibility(View.VISIBLE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
        }
        if (nativeAd.getStore() == null) {
            adView.getStoreView().setVisibility(View.INVISIBLE);
        } else {
            adView.getStoreView().setVisibility(View.VISIBLE);
            ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
        }
        if (nativeAd.getStarRating() == null) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) adView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }
        if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
        }
        adView.setNativeAd(nativeAd);
//        VideoController vc = nativeAd.getVideoController();
//        if (vc.hasVideoContent()) {
//            vc.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() {
//                @Override
//                public void onVideoEnd() {
//                    super.onVideoEnd();
//                }
//            });
//        }
    }

    public static void refreshAdasmall(final Activity activity, LinearLayout qunative) {
        AdLoader.Builder builder = new AdLoader.Builder(activity, Constants.NATIVE_AD);
        builder.forNativeAd(new com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(@NonNull com.google.android.gms.ads.nativead.NativeAd unifiedNativeAd) {
                if (nativeAd1 != null) {
                    nativeAd1.destroy();
                }
                nativeAd1 = unifiedNativeAd;
                FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.fl_adplaceholder);
                NativeAdView adView = (NativeAdView) activity.getLayoutInflater().inflate(R.layout.ad_gnativegridlayout2, null);
                populateUnifiedNativeAdViewsmall(unifiedNativeAd, adView);
                frameLayout.removeAllViews();
                frameLayout.addView(adView);
                LoadAd.hideAdsDialog();
                qunative.setVisibility(View.GONE);
            }
        });

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(LoadAdError errorCode) {
                LoadAd.hideAdsDialog();
                loadNativeAdasmall(activity);
//                Toast.makeText(activity.getApplicationContext(), "Failed to load native ad: " + errorCode, Toast.LENGTH_SHORT).show();
            }
        }).build();
        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void refreshAdasmall(final Activity activity) {
        AdLoader.Builder builder = new AdLoader.Builder(activity, Constants.NATIVE_AD);
        builder.forNativeAd(new com.google.android.gms.ads.nativead.NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(@NonNull com.google.android.gms.ads.nativead.NativeAd unifiedNativeAd) {
                if (nativeAd1 != null) {
                    nativeAd1.destroy();
                }
                nativeAd1 = unifiedNativeAd;
                FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.fl_adplaceholder);
                NativeAdView adView = (NativeAdView) activity.getLayoutInflater().inflate(R.layout.ad_gnativegridlayout2, null);
                populateUnifiedNativeAdViewsmall(unifiedNativeAd, adView);
                try {
                    frameLayout.removeAllViews();
                    frameLayout.addView(adView);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                LoadAd.hideAdsDialog();
            }
        });

        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(LoadAdError errorCode) {
                LoadAd.hideAdsDialog();
                loadNativeAdasmall(activity);
//                Toast.makeText(activity.getApplicationContext(), "Failed to load native ad: " + errorCode, Toast.LENGTH_SHORT).show();
            }
        }).build();
        adLoader.loadAd(new AdRequest.Builder().build());
    }

    private static void populateUnifiedNativeAdViewsmall(com.google.android.gms.ads.nativead.NativeAd nativeAd, NativeAdView adView) {
        com.google.android.gms.ads.nativead.MediaView mediaView = (com.google.android.gms.ads.nativead.MediaView) adView.findViewById(R.id.ad_media);
        adView.setMediaView(mediaView);
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
//        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
//        adView.setPriceView(adView.findViewById(R.id.ad_price));
//        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
//        adView.setStoreView(adView.findViewById(R.id.ad_store));
//        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));
        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.INVISIBLE);
        } else {
            adView.getBodyView().setVisibility(View.VISIBLE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }
        if (nativeAd.getCallToAction() == null) {
            adView.getCallToActionView().setVisibility(View.INVISIBLE);
        } else {
            adView.getCallToActionView().setVisibility(View.VISIBLE);
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }
       /* if (nativeAd.getIcon() == null) {
            adView.getIconView().setVisibility(View.GONE);
        } else {
            ((ImageView) adView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }
        if (nativeAd.getPrice() == null) {
            adView.getPriceView().setVisibility(View.INVISIBLE);
        } else {
            adView.getPriceView().setVisibility(View.VISIBLE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
        }
        if (nativeAd.getStore() == null) {
            adView.getStoreView().setVisibility(View.INVISIBLE);
        } else {
            adView.getStoreView().setVisibility(View.VISIBLE);
            ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
        }
        if (nativeAd.getStarRating() == null) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) adView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }
        if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
        }*/
        adView.setNativeAd(nativeAd);
//        VideoController vc = nativeAd.getVideoController();
//        if (vc.hasVideoContent()) {
//            vc.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() {
//                @Override
//                public void onVideoEnd() {
//                    super.onVideoEnd();
//                }
//            });
//        }
    }

    public static void loadNativeAdasmall(final Activity activity) {
        nativeAd = new NativeAd(activity, Constants.FBNAITVE);
        nativeAd.loadAd(nativeAd.buildLoadAdConfig().withAdListener(new NativeAdListener() {
            @Override
            public void onMediaDownloaded(Ad ad) {
            }

            @Override
            public void onError(Ad ad, AdError adError) {
                LoadAd.hideAdsDialog();
//                qunative.setVisibility(View.VISIBLE);
             /*   if (Constants.NATIVE_AD != null && !Constants.NATIVE_AD.equals("") && !Constants.NATIVE_AD.equals("null")) {
                    refreshAda(activity);
                }*/
            }

            @Override
            public void onAdLoaded(Ad ad) {
                inflateAdasmall(nativeAd, activity);
                LoadAd.hideAdsDialog();
//                qunative.setVisibility(View.GONE);
            }

            @Override
            public void onAdClicked(Ad ad) {
            }

            @Override
            public void onLoggingImpression(Ad ad) {
            }
        }).build());

    }

    private static void inflateAdasmall(NativeAd nativeAd, final Activity activity) {
        nativeAd.unregisterView();
        LayoutInflater inflater = LayoutInflater.from(activity);
        NativeAdLayout nativeAdLayout = (NativeAdLayout) activity.findViewById(R.id.native_ad_container);

        adView = (LinearLayout) inflater.inflate(R.layout.small_native_ad_layout, nativeAdLayout, false);
        try {
            nativeAdLayout.addView(adView);
            RelativeLayout adChoicesContainer = (RelativeLayout) activity.findViewById(R.id.ad_choices_container);//
            AdOptionsView adOptionsView = new AdOptionsView(activity, nativeAd, nativeAdLayout);
            adChoicesContainer.removeAllViews();
            adChoicesContainer.addView(adOptionsView, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }

        MediaView nativeAdIcon = (MediaView) adView.findViewById(R.id.native_ad_icon);   //
        TextView nativeAdTitle = (TextView) adView.findViewById(R.id.native_ad_title);  //
//        MediaView nativeAdMedia = (MediaView) adView.findViewById(R.id.native_ad_media);
        TextView nativeAdSocialContext = (TextView) adView.findViewById(R.id.native_ad_social_context); //
//        TextView nativeAdBody = (TextView) adView.findViewById(R.id.native_ad_body);
        TextView sponsoredLabel = (TextView) adView.findViewById(R.id.native_ad_sponsored_label); //
        Button nativeAdCallToAction = (Button) adView.findViewById(R.id.native_ad_call_to_action); //
//        FrameLayout frm_media = (FrameLayout) adView.findViewById(R.id.frm_media);
        /*frm_media.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });*/
        nativeAdTitle.setText(nativeAd.getAdvertiserName());
//        nativeAdBody.setText(nativeAd.getAdBodyText());
        nativeAdSocialContext.setText(nativeAd.getAdSocialContext());
        nativeAdCallToAction.setVisibility(nativeAd.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);
        nativeAdCallToAction.setText(nativeAd.getAdCallToAction());
        sponsoredLabel.setText(nativeAd.getSponsoredTranslation());
        List<View> clickableViews = new ArrayList<>();
        clickableViews.add(nativeAdTitle);
        clickableViews.add(nativeAdCallToAction);
        nativeAd.registerViewForInteraction(
                adView,
//                nativeAdMedia,
                nativeAdIcon,
                clickableViews);
    }
}