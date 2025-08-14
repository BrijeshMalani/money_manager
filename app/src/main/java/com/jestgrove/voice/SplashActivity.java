package com.jestgrove.voice;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.MobileAds;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.G_ADMob.SlotsId;
import com.jestgrove.voice.ads.AESUtils;
import com.jestgrove.voice.ads.Adclick;
import com.jestgrove.voice.ads.Constants;
import com.jestgrove.voice.ads.Datum;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.ads.MyApplication;
import com.jestgrove.voice.changeBhasha.Utils;
import com.jestgrove.voice.subscription.ConnectionClass;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {
    String passcode;
    private static final int LOCK_REQUEST_CODE = 221;
    private BillingClient billingClient;
    Boolean ispremium = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_splash);
        // Change the status bar color
        Window window = getWindow();
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.red)); // Replace "your_color" with your color resource
        billingClient = BillingClient.newBuilder(SplashActivity.this).setListener(purchasesUpdatedListener).enablePendingPurchases().build();
        MobileAds.initialize(this);
        AudienceNetworkAds.initialize(this);

//        List<String> testDeviceIds = Arrays.asList("9E0DC52881A3E720F6DFF406DA785F91");
//        RequestConfiguration configuration =
//                new RequestConfiguration.Builder().setTestDeviceIds(testDeviceIds).build();
//        MobileAds.setRequestConfiguration(configuration);
        query_purchase();

        //////////////////////////////////////////////////////////////////////////////////////////////////////////////
        ConnectivityManager conMgr = (ConnectivityManager) getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo netInfo = conMgr.getActiveNetworkInfo();
        Utils.updateLanguage(SplashActivity.this);
        if (netInfo == null || !netInfo.isConnected() || !netInfo.isAvailable()) {
            android.app.Dialog dialog = new android.app.Dialog(this);
            dialog.setContentView(R.layout.alert_dialog);
            dialog.setCanceledOnTouchOutside(false);
            dialog.setCancelable(false);
            TextView set_diolog_massage = dialog.findViewById(R.id.set_massage);
            LottieAnimationView alert_dialogue_animation_view = dialog.findViewById(R.id.alert_dialogue_animation_view);
            alert_dialogue_animation_view.setAnimation(R.raw.nointernet);
            set_diolog_massage.setText(getString(R.string.no_internet));
            TextView btTryAgain = dialog.findViewById(R.id.txt_positive);

            btTryAgain.setOnClickListener(v -> recreate());
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().getAttributes().windowAnimations = R.style.alertDia_custum;
            dialog.getWindow().setGravity(Gravity.CENTER);
            dialog.show();
        } else {
//            ads = new SlotsAdmob();
//         AdSettings.addTestDevice("cd2fac0f-9770-4069-85d8-f46ea8b37242");
            // Check if passcode exists
            // Encry();

            //EU_adsConfigr();
//            OPEN_APP();           // false
//        Encry();
//            Dectipt();          // true
            /*LoadAd interads = new LoadAd();
            interads.interstitialLoad(SplashActivity.this);

            SlotsAdmob ads = new SlotsAdmob();

            ads.preLoadNativeAd(SplashActivity.this);
            ads.preLoadBannerNativeAd(SplashActivity.this);
            ads.preLoadSmallNative2Ad(SplashActivity.this);

            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    OPEN_APP_BEFORE();
//                                ads.showInd(SplashActivity.this, new com.jestgrove.voice.G_ADMob.Adclick() {
//                                    @Override
//                                    public void onAdClick() {
////            OPEN_APP();
//                                    }
//                                });
                }
            }, 8000);*/
            Dectipt();

        }
    }

   /* private void EU_adsConfigr() {
        ConsentDebugSettings debugSettings = new ConsentDebugSettings.Builder(this).setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA).addTestDeviceHashedId("F9415BBF27975DC8DE707E0ED092D0FF").build();
        // Create a ConsentRequestParameters object.
        ConsentRequestParameters params = new ConsentRequestParameters.Builder()
//                .setConsentDebugSettings(debugSettings)
                .build();

        consentInformation = UserMessagingPlatform.getConsentInformation(this);
        consentInformation.requestConsentInfoUpdate(this, params, (ConsentInformation.OnConsentInfoUpdateSuccessListener) () -> {
            UserMessagingPlatform.loadAndShowConsentFormIfRequired(this, (ConsentForm.OnConsentFormDismissedListener) loadAndShowError -> {
                if (loadAndShowError != null) {
                    // Consent gathering failed.
                    Log.w(TAG, String.format("%s: %s", loadAndShowError.getErrorCode(), loadAndShowError.getMessage()));
//                                    initializeMobileAdsSdk();
                }

                // Consent has been gathered.
                if (consentInformation.canRequestAds()) {
                    initializeMobileAdsSdk();
                }
            });
        }, (ConsentInformation.OnConsentInfoUpdateFailureListener) requestConsentError -> {
            // Consent gathering failed.
            Log.w(TAG, String.format("%s: %s", requestConsentError.getErrorCode(), requestConsentError.getMessage()));
        });

        // Check if you can initialize the Google Mobile Ads SDK in parallel
        // while checking for new consent information. Consent obtained in
        // the previous session can be used to request ads.
        if (consentInformation.canRequestAds()) {
            initializeMobileAdsSdk();
        }
    }

    private void initializeMobileAdsSdk() {
        if (isMobileAdsInitializeCalled.getAndSet(true)) {
            return;
        }
        MobileAds.initialize(this);
        AudienceNetworkAds.initialize(this);
        Dectipt();
    }*/

    private void Dectipt() {
        String encrypted = "B5AF0F72E9902E012DE739E79BDDCD42E6A71998CFAE25C4711629D7736FB59923CE1DFF3C487CD2E2ED1252E67437DB6686AADB8DBA422F18BAF888011838F6";
//        String encrypted = "B5AF0F72E9902E012DE739E79BDDCD42E6A71998CFAE25C4711629D7736FB59923CE1DFF3C487CD2E2ED1252E67437DBBB0392AF0012096999EEEDD622B63A82CB6C2B08858369EB3775EB35247C67CB";
        String decrypted = "";
        try {
            decrypted = AESUtils.decrypt(encrypted);
            Log.d("TEST", "decrypted:" + decrypted);
            googleAds(decrypted);
            //OPEN_APP();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void Encry() {
        String encrypted = "";
        String sourceStr = "https://shatars.com/getappdata.php?pkgid=com.jestgrove.voice_demo";
        try {
            encrypted = AESUtils.encrypt(sourceStr);
            Log.d("TEST", "encrypted:" + encrypted);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void googleAds(String URL) {
        HttpsTrustManager.allowAllSSL();
//        String URL = "http://mygalaxy.online/getappdata.php?pkgid=com.mod.game.winzo";
        String AdID = null;
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, URL, response -> {
            //Log.e("Rest Response", response.toString());
            try {
                JSONObject jsonObject = new JSONObject(response);
                JSONArray dataArray = jsonObject.getJSONArray("data");
                for (int i = 0; i < dataArray.length(); i++) {
                    JSONObject itemOBJ = dataArray.getJSONObject(i);
                }
                String message = jsonObject.getString("flag");
                if (message.equals("true")) {
                    JSONArray jsonArray = jsonObject.getJSONArray("data");
                    Gson gson = new Gson();
                    java.lang.reflect.Type listType = new TypeToken<ArrayList<Datum>>() {
                    }.getType();
                    ArrayList<Datum> datumArrayList = gson.fromJson(jsonArray.toString(), listType);
                    Constants.INTERTIALS_AD = datumArrayList.get(0).getAdmobfull();
                    Constants.INTERTIALS_AD1 = datumArrayList.get(0).getAdmobfull1();
                    Constants.INTERTIALS_AD2 = datumArrayList.get(0).getAdmobfull2();
                    Constants.NATIVE_AD = datumArrayList.get(0).getAdmobnative();
                    Constants.NATIVE_AD2 = datumArrayList.get(0).getAdmobnative2();
                    SlotsId.nativeAd = datumArrayList.get(0).getAdmobnative();
                    SlotsId.nativeAd2 = datumArrayList.get(0).getAdmobnative2();
                    SlotsId.nativeAd3 = datumArrayList.get(0).getAdmobnative2();
                    Constants.Qureka2 = datumArrayList.get(0).getStartappfull();
                    Constants.BANNER_AD = datumArrayList.get(0).getAdmobid();
                    Constants.BANNER_AD1 = datumArrayList.get(0).getAdmobid1();
                    Constants.AppOpen = datumArrayList.get(0).getRewardedint();
                    Constants.APP_ID = datumArrayList.get(0).getAppid();
                    Constants.QREKAGAME_ID = datumArrayList.get(0).getQrekagame();
                    Constants.FBINT = datumArrayList.get(0).getFbfull();
                    Constants.FBBANNER = datumArrayList.get(0).getFbid();
                    Constants.FBNAITVE = datumArrayList.get(0).getFbnative();
                    Constants.GameZob = datumArrayList.get(0).getGamezopid();
                    Constants.REWARDEDQU = datumArrayList.get(0).getRewardedint1();

//                    Log.d("this","reward"+Constants.REWARDEDQU);
                    Constants.STARTUPREW = datumArrayList.get(0).getStartapprewarded();

                    Constants.callAdNumber = Integer.parseInt(datumArrayList.get(0).getRewardedint2());

                    LoadAd interads = new LoadAd();
                    interads.interstitialLoad(SplashActivity.this);

                    SlotsAdmob ads = new SlotsAdmob();
                    ads.preLoadNativeAd(SplashActivity.this);
                    ads.preLoadBannerNativeAd(SplashActivity.this);
//                        ads.preLoadSmallNative2Ad(SplashActivity.this);
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            OPEN_APP_BEFORE();

                        }
                    }, 5000);
                    //OPEN_APP();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, error -> Log.e("Rest Response", error.toString()));
        requestQueue.add(stringRequest);
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(DefaultRetryPolicy.DEFAULT_TIMEOUT_MS * 48, 2, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
    }

    //    private void OPEN_APP_BEFORE() {
////        OPEN_APP();
//        if (Common.noads == 0) {
//            OPEN_APP();
//        } else {
//            LoadAd ads = new LoadAd();
//            if (Constants.BANNER_AD1.equals("1")) {
//                MyApp myApp = (MyApp) getApplicationContext();
//                myApp.showAdIfAvailable(this, new MyApp.OnShowAdCompleteListener() {
//                    @Override
//                    public void onShowAdComplete() {
//                        OPEN_APP();
//                    }
//
//                });
////                fetchAd();
//                android.app.Application application = getApplication();
//                ((MyApplication) application).showAdIfAvailable(SplashActivity.this, () -> {
//                    OPEN_APP();
//                });
//            } else if (Constants.BANNER_AD1.equals("0")) {
//                ads.showInd(this, new Adclick() {
//                    @Override
//                    public void onAdClick() {
//                        OPEN_APP();
//                    }
//                });
//            } else {
//                OPEN_APP();
//            }
//        }
//
//        if (Common.noads == 0) {
//            OPEN_APP();
//        } else {
//            LoadAd ads = new LoadAd();
//            if (Constants.BANNER_AD1.equals("1")) {
//                android.app.Application application = getApplication();
//                ((MyApplication) application).showAdIfAvailable(SplashActivity.this, this::OPEN_APP);
//            } else if (Constants.BANNER_AD1.equals("0")) {
//                ads.showInd(this, this::OPEN_APP);
//            } else {
//                OPEN_APP();
//            }
//        }
//    }
//
//    /************************* AppOpenAd ************************************/
//    public static AppOpenAd openAd = null;
//    public static FullScreenContentCallback fullScreenContentCallback;
//    public static AppOpenAd.AppOpenAdLoadCallback loadCallback;
//
//    private AdRequest getAdRequest() {
//        return new AdRequest.Builder().build();
//    }
//
//    public boolean isAdAvailable() {
//        return this.openAd != null;
//    }
//
//
//    public void fetchAd() {
////        if (!isAdAvailable()) {
//
//        this.fullScreenContentCallback = new FullScreenContentCallback() {
//            public void onAdDismissedFullScreenContent() {
//                OPEN_APP();
//            }
//
//            public void onAdFailedToShowFullScreenContent(AdError adError) {
//                OPEN_APP();
//            }
//
//            public void onAdShowedFullScreenContent() {
//
//            }
//        };
//        this.loadCallback = new AppOpenAd.AppOpenAdLoadCallback() {
//            public void onAdLoaded(final AppOpenAd appOpenAd) {
//                super.onAdLoaded(appOpenAd);
//                new Handler().postDelayed(new Runnable() {
//                    public void run() {
//                        appOpenAd.show(SplashActivity.this);
//                        appOpenAd.setFullScreenContentCallback(fullScreenContentCallback);
//                        openAd = appOpenAd;
//                    }
//                }, 2000);
//            }
//
//            public void onAdFailedToLoad(LoadAdError loadAdError) {
//                super.onAdFailedToLoad(loadAdError);
//
//                OPEN_APP();
//
//            }
//        };
//
//        AppOpenAd.load((Context) this, Constants.AppOpen, getAdRequest(), 1, this.loadCallback);
//    }
//    private void OPEN_APP_BEFORE() {
//        android.app.Application application = getApplication();
//        ((MyApplication) application).showAdIfAvailable(SplashActivity.this, () -> {
//            OPEN_APP();
//        });
//        /*if (Common.noads == 0) {
//            OPEN_APP();
//        } else {
//            LoadAd ads = new LoadAd();
//            if (Constants.BANNER_AD1.equals("1")) {
//                android.app.Application application = getApplication();
//                ((MyApplication) application).showAdIfAvailable(SplashActivity.this, this::OPEN_APP);
//            } else if (Constants.BANNER_AD1.equals("0")) {
//                ads.showInd(this, this::OPEN_APP);
//            } else {
//                OPEN_APP();
//            }
//        }*/
//    }
    private void OPEN_APP_BEFORE() {
        if (Common.noads == 0) {
            OPEN_APP();
        } else {
            LoadAd ads = new LoadAd();
            if (Constants.BANNER_AD1.equals("1")) {
                android.app.Application application = getApplication();
                ((MyApplication) application).showAdIfAvailable(SplashActivity.this, () -> {
                   OPEN_APP();
                });
            } else if (Constants.BANNER_AD1.equals("0")) {
//                ads.showInd(this, this::OPEN_APP);
                ads.showInd(this, new Adclick() {
                    @Override
                    public void onAdClick() {
                        OPEN_APP();
                    }
                });
            } else {
                OPEN_APP();
            }
        }
    }

    private void OPEN_APP() {
        SharedPreferences preferences = getSharedPreferences("PasscodePrefs", MODE_PRIVATE);
        passcode = preferences.getString("passcode", "");

        SharedPreferences sh = getSharedPreferences("CURRENCY", MODE_PRIVATE);
        Common.currency = sh.getString("CurrencySymbol", "$");
//        preferences = getSharedPreferences("CURRENCY", MODE_PRIVATE);
//        Common.currency = preferences.getString("CurrencySymbol", "$");
//        preferences = getSharedPreferences("PasscodePrefs", MODE_PRIVATE);

        // Initialize SharedPreferences
        preferences = getSharedPreferences("AppLockPrefs", MODE_PRIVATE);
        // Check if app lock is enabled
        boolean isAppLockEnabled = preferences.getBoolean("isAppLockEnabled", false); // Default is true (enabled)

        if (isAppLockEnabled) {
            // Trigger phone's screen lock if enabled
            showLockScreen();
        }
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        SharedPreferences prefs = getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE);
        Common.EMAIL = prefs.getString("LOGIN_EMAIL", "");
        Common.USER_TYPE = prefs.getInt("USER_TYPE", 0);
        Common.INTRO = prefs.getInt("INTRO", 0);

        if (passcode.isEmpty()) {
            // Proceed if passcode is not set
            new Handler().postDelayed(() -> {
                if (!Common.EMAIL.equals("")) {
                    Common.AndroidId = "";
                    Intent intent = new Intent(SplashActivity.this, HomeActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    if (Common.INTRO == 1) {
                        Intent intent = new Intent(SplashActivity.this, ChooseLanguagesActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        SharedPreferences.Editor editor = getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE).edit();
                        editor.putInt("INTRO", 1);
                        editor.apply();
                        startActivity(new Intent(SplashActivity.this, ChooseLanguagesActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
                        finish();
                    }
                }
            }, 1000);
        } else {
            // Launch PasscodeActivity before MainActivity
            Intent intent = new Intent(SplashActivity.this, PasscodeActivity.class);
            intent.putExtra("action", "set");
            startActivity(intent);
            finish();
        }
    }

    private void showLockScreen() {
        KeyguardManager keyguardManager = (KeyguardManager) getSystemService(KEYGUARD_SERVICE);
        if (keyguardManager.isKeyguardSecure()) {
            Intent intent = keyguardManager.createConfirmDeviceCredentialIntent("Authentication Required", "Please enter your screen lock credentials.");
            if (intent != null) {
                startActivityForResult(intent, LOCK_REQUEST_CODE);
            }
        } else {
            Toast.makeText(this, "Device does not have a lock screen set up.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == LOCK_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                // Authentication successful, allow access to the app
                Toast.makeText(this, "Authentication successful", Toast.LENGTH_SHORT).show();
            } else {
                // Authentication failed, close the app or restrict access
                Toast.makeText(this, "Authentication failed", Toast.LENGTH_SHORT).show();
                finish(); // Close the app or restrict access
            }
        }
    }

    private final PurchasesUpdatedListener purchasesUpdatedListener = (billingResult, purchases) -> {
        // To be implemented in a later section.
    };

    private void query_purchase() {
        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    // The BillingClient is ready. You can query purchases here.
                    ExecutorService executorService = Executors.newSingleThreadExecutor();
                    executorService.execute(() -> {
                        try {
                            billingClient.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.SUBS).build(), (billingResult1, purchaselist) -> {
                                for (Purchase purchase : purchaselist) {
                                    if (purchase != null && purchase.isAcknowledged()) {
                                        ispremium = true;
                                    }
                                }
                            });
                        } catch (Exception e) {
                            ispremium = false;
                        }
                        runOnUiThread(() -> {
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            if (ispremium) {
                                ConnectionClass.premium = true;
                                ConnectionClass.locked = false;
                                Common.noads = 0;
                            } else {
                                ConnectionClass.premium = false;
                                Common.noads = 1;
                            }
                        });
                    });
                }
            }

            @Override
            public void onBillingServiceDisconnected() {
                // Try to restart the connection on the next request to
                // Google Play by calling the startConnection() method.
            }
        });
    }
}