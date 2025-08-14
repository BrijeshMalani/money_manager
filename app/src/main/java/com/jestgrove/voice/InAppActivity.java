package com.jestgrove.voice;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.collect.ImmutableList;
import com.jestgrove.voice.subscription.ConnectionClass;
import com.jestgrove.voice.subscription.Security;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InAppActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(InAppActivity.this);
    private BillingClient billingClient;
    String subName, phases, des, dur;
    boolean isSuccess = false;
    ImageView back_btn;
    TextView tv_substs, tv_subid, tv_benifit, txtprice, tv_substs_y, tv_subid_y, tv_benifit_y, txtprice_y, month_price, year_price;
    Button btn_price_monthly, btn_price_yearly, btn_sub_Monthly, btn_sub_yearly;
    LinearLayout ll_monthly_subscription, ll_yearly_subscription;
    Button cancelSubscriptionButton;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_in_app);
        Window window = getWindow();
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(R.color.shadowthemebgcolor)); // Replace "your_color" with your color resource
        back_btn = findViewById(R.id.back_btn);
        tv_substs = findViewById(R.id.tv_substs);
        tv_subid = findViewById(R.id.tv_subid);
        tv_benifit = findViewById(R.id.tv_benifit);
        txtprice = findViewById(R.id.txtprice);
        tv_substs_y = findViewById(R.id.tv_substs_y);
        tv_subid_y = findViewById(R.id.tv_subid_y);
        tv_benifit_y = findViewById(R.id.tv_benifit_y);
        txtprice_y = findViewById(R.id.txtprice_y);
        month_price = findViewById(R.id.month_price);
        year_price = findViewById(R.id.year_price);
        btn_price_monthly = findViewById(R.id.btn_price_monthly);
        btn_price_yearly = findViewById(R.id.btn_price_yearly);
        btn_sub_Monthly = findViewById(R.id.btn_sub_Monthly);
        btn_sub_yearly = findViewById(R.id.btn_sub_yearly);
        ll_monthly_subscription = findViewById(R.id.ll_monthly_subscription);
        ll_yearly_subscription = findViewById(R.id.ll_yearly_subscription);
        cancelSubscriptionButton = findViewById(R.id.btn_cancel_subscription);

        billingClient = BillingClient.newBuilder(this)
                .setListener(purchasesUpdatedListener)
                .enablePendingPurchases()
                .build();

        getPriceYearly();
        getPriceMonthly();

        if (ConnectionClass.premium) {
            tv_substs.setText("Already Subscribed");
            tv_substs.setVisibility(View.GONE);
        } else {
            tv_substs.setText("Not Subscribed");
        }
        if (Common.noads == 0) {
            cancelSubscriptionButton.setVisibility(View.VISIBLE);
        } else {
            cancelSubscriptionButton.setVisibility(View.GONE);
        }
        ll_monthly_subscription.setOnClickListener(v -> {
            if (ConnectionClass.premium) {
                Toast.makeText(InAppActivity.this, "You are already subcribed !", Toast.LENGTH_SHORT).show();
            } else {
                btn_sub_monthly_click();
            }
        });
        ll_yearly_subscription.setOnClickListener(v -> {
            if (ConnectionClass.premium) {
                Toast.makeText(InAppActivity.this, "You are already subcribed !", Toast.LENGTH_SHORT).show();
            } else {
                btn_sub_yearly_click();
            }
        });
        cancelSubscriptionButton.setOnClickListener(v -> {
            String packageName = getPackageName(); // Your app's package name
            Uri uri = Uri.parse("https://play.google.com/store/account/subscriptions?package=" + packageName);
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(intent);
        });
        back_btn.setOnClickListener(v -> onBackPressed());

    }

    private final PurchasesUpdatedListener purchasesUpdatedListener = new PurchasesUpdatedListener() {
        @SuppressLint("SetTextI18n")
        @Override
        public void onPurchasesUpdated(BillingResult billingResult, List<Purchase> purchases) {
            // To be implemented in a later section.
            if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK && purchases != null) {
                for (Purchase purchase : purchases) {
                    handlePurchases(purchase);
                }
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.BILLING_UNAVAILABLE) {
                Toast.makeText(InAppActivity.this, "BILLING_UNAVAILABLE", Toast.LENGTH_SHORT).show();
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED) {
                tv_substs.setText("Already Subscribed");
                isSuccess = true;
                ConnectionClass.premium = true;
                ConnectionClass.locked = false;
                btn_sub_Monthly.setVisibility(View.GONE);
                // Toast.makeText(Subs.this, "ITEM_ALREADY_OWNED", Toast.LENGTH_SHORT).show();
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.DEVELOPER_ERROR) {
                Toast.makeText(InAppActivity.this, "DEVELOPER_ERROR", Toast.LENGTH_SHORT).show();
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.NETWORK_ERROR) {
                tv_substs.setText("NETWORK_ERROR");
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.SERVICE_DISCONNECTED) {
                tv_substs.setText("SERVICE_DISCONNECTED");
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.FEATURE_NOT_SUPPORTED) {
                tv_substs.setText("FEATURE_NOT_SUPPORTED");
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.USER_CANCELED) {
                tv_substs.setText("USER_CANCELED");
            } else if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.ITEM_NOT_OWNED) {
                tv_substs.setText("ITEM_NOT_OWNED");
            } else {
                Toast.makeText(InAppActivity.this, "Error" + billingResult.getDebugMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    };

    @SuppressLint("SetTextI18n")
    void handlePurchases(final Purchase purchase) {
        ConsumeParams consumeParams =
                ConsumeParams.newBuilder()
                        .setPurchaseToken(purchase.getPurchaseToken())
                        .build();

        ConsumeResponseListener listener = (billingResult, purchaseToken) -> {
            // Handle the success of the consume operation.
        };

        billingClient.consumeAsync(consumeParams, listener);

        if (purchase.getPurchaseState() == Purchase.PurchaseState.PURCHASED) {
            if (!verifyValidSignature(purchase.getOriginalJson(), purchase.getSignature())) {
                Toast.makeText(getApplicationContext(), "Error : invalied purchase", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!purchase.isAcknowledged()) {
                AcknowledgePurchaseParams acknowledgePurchaseParams = AcknowledgePurchaseParams.newBuilder()
                        .setPurchaseToken(purchase.getPurchaseToken())
                        .build();
                billingClient.acknowledgePurchase(acknowledgePurchaseParams, acknowledgePurchaseResponseListener);
                tv_substs.setText("Subscribed");
                isSuccess = true;
                restartApp();
            } else {
                tv_substs.setText("Already Subscribed");
            }
            ConnectionClass.premium = true;
            ConnectionClass.locked = false;
            btn_sub_Monthly.setVisibility(View.GONE);
        } else if (purchase.getPurchaseState() == Purchase.PurchaseState.PENDING) {
            tv_substs.setText("Subscription Pending");
        } else if (purchase.getPurchaseState() == Purchase.PurchaseState.UNSPECIFIED_STATE) {
            tv_substs.setText("UNSPECIFIED STATE");
        }
    }

    AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener = new AcknowledgePurchaseResponseListener() {
        @SuppressLint("SetTextI18n")
        @Override
        public void onAcknowledgePurchaseResponse(@NonNull BillingResult billingResult) {
            if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                // Handle the success of the consume operation.
                tv_substs.setText("Subscribed");
                isSuccess = true;
                ConnectionClass.premium = true;
                ConnectionClass.locked = false;
            }
        }
    };

    private boolean verifyValidSignature(String signData, String signature) {
        try {
            String base64key = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwjS7D4/aa8OVDWz402ACISUvRs3S5o2PdCGelPm1jLEsDCFIu5hSxkt31Qm28B+yDrUQvo8L82IvnpNG+Vb7dWb8SGrp3CnPYaUGnb0BO57RnNNlsoa/YHemRvPoBt+i7m8hLpfNHhjVvxvZH81vahsQN/4E3X4HJVEZJiAVJKCAJ6id+STTOlgY2C/fD8ghL9SVn1fP7zHLiAMK/QUND2s1hi4nwCzDkDVEYNv/s9LeYybfMR4LTh3g3g0VgubxWK4DWJ6WrS2nee631dOtzLdE0zRqpPfG2O67ajQb0VFb7ncTB5aj+/AbgyradsOwjNRvjyaKdwqGfa3DsZcWhQIDAQAB";
            return Security.verifyPurchase(base64key, signData, signature);
        } catch (IOException e) {
            return false;
        }
    }

    private void getPriceMonthly() {
        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    ExecutorService executorService = Executors.newSingleThreadExecutor();
                    executorService.execute(() -> {
                        QueryProductDetailsParams queryProductDetailsParams =
                                QueryProductDetailsParams.newBuilder()
                                        .setProductList(
                                                ImmutableList.of(
                                                        QueryProductDetailsParams.Product.newBuilder()
                                                                .setProductId("adapty.monthly")
                                                                .setProductType(BillingClient.ProductType.SUBS)
                                                                .build()))
                                        .build();
                        billingClient.queryProductDetailsAsync(
                                queryProductDetailsParams,
                                (billingResult1, productDetailsList) -> {
                                    // check billingResult
                                    // process returned productDetailsList
                                    for (ProductDetails productDetails : productDetailsList) {

                                        subName = productDetails.getName();
                                        des = productDetails.getDescription();
                                        assert productDetails.getSubscriptionOfferDetails() != null;
                                        String formattedPrice = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                                                .getPricingPhaseList().get(0).getFormattedPrice();
                                        String billingPeriod = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                                                .getPricingPhaseList().get(0).getBillingPeriod();
                                        int recurrenceMode = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                                                .getPricingPhaseList().get(0).getRecurrenceMode();

                                        String n, duration, bp;
                                        bp = billingPeriod;
                                        n = billingPeriod.substring(1, 2);
                                        duration = billingPeriod.substring(2, 3);
                                        if (recurrenceMode == 2) {
                                            switch (duration) {
                                                case "M":
                                                    dur = "For " + n + "Month";
                                                    break;
                                                case "Y":
                                                    dur = "For " + n + "Year";
                                                    break;
                                                case "W":
                                                    dur = "For " + n + "Week";
                                                    break;
                                                case "D":
                                                    dur = "For " + n + "Days";
                                                    break;
                                            }
                                        } else {
                                            switch (bp) {
                                                case "P1M":
                                                    dur = "/Monthly";
                                                    break;
                                                case "P6M":
                                                    dur = "/Every 6 month";
                                                    break;
                                                case "P1Y":
                                                    dur = "/Yearly";
                                                    break;
                                                case "P1W":
                                                    dur = "/Weekly";
                                                    break;
                                                case "P3W":
                                                    dur = "/Every /3 Week";
                                                    break;
                                            }
                                        }
                                        phases = formattedPrice + " " + dur;

                                        for (int i = 0; i <= (productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases().getPricingPhaseList().size()); i++) {
                                            if (i > 0) {
                                                String price = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                                                        .getPricingPhaseList().get(i).getFormattedPrice();
                                                switch (bp) {
                                                    case "P1M":
                                                        dur = "/Monthly";
                                                        break;
                                                    case "P6M":
                                                        dur = "/Every 6 month";
                                                        break;
                                                    case "P1Y":
                                                        dur = "/Yearly";
                                                        break;
                                                    case "P1W":
                                                        dur = "/Weekly";
                                                        break;
                                                    case "P3W":
                                                        dur = "/Every /3 Week";
                                                        break;
                                                }
                                                phases += "\n" + price + dur;
                                            }
                                        }
                                    }
                                }
                        );
                    });
                    runOnUiThread(() -> {
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        tv_subid.setText(subName);
                        month_price.setText(phases);
                        tv_benifit.setText(des);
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

    private void getPriceYearly() {
        billingClient.startConnection(new BillingClientStateListener() {
            private void onProductDetailsResponse(BillingResult billingResult1, List<ProductDetails> productDetailsList) {
// check billingResult
// process returned productDetailsList
                for (ProductDetails productDetails : productDetailsList) {
                    assert productDetails.getSubscriptionOfferDetails() != null;

                    subName = productDetails.getName();
                    des = productDetails.getDescription();
                    String formattedPrice = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                            .getPricingPhaseList().get(0).getFormattedPrice();
                    String billingPeriod = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                            .getPricingPhaseList().get(0).getBillingPeriod();
                    int recurrenceMode = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                            .getPricingPhaseList().get(0).getRecurrenceMode();

                    String n, duration, bp;
                    bp = billingPeriod;
                    n = billingPeriod.substring(1, 2);
                    duration = billingPeriod.substring(2, 3);
                    if (recurrenceMode == 2) {
                        switch (duration) {
                            case "M":
                                dur = "For " + n + "Month";
                                break;
                            case "Y":
                                dur = "For " + n + "Year";
                                break;
                            case "W":
                                dur = "For " + n + "Week";
                                break;
                            case "D":
                                dur = "For " + n + "Days";
                                break;
                        }
                    } else {
                        switch (bp) {
                            case "P1M":
                                dur = "/Monthly";
                                break;
                            case "P6M":
                                dur = "/Every 6 month";
                                break;
                            case "P1Y":
                                dur = "/Yearly";
                                break;
                            case "P1W":
                                dur = "/Weekly";
                                break;
                            case "P3W":
                                dur = "/Every /3 Week";
                                break;
                        }

                    }
                    phases = formattedPrice + " " + dur;

                    for (int i = 0; i <= (productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases().getPricingPhaseList().size()); i++) {
                        if (i > 0) {
                            String price = productDetails.getSubscriptionOfferDetails().get(0).getPricingPhases()
                                    .getPricingPhaseList().get(i).getFormattedPrice();
                            switch (bp) {
                                case "P1M":
                                    dur = "/Monthly";
                                    break;
                                case "P6M":
                                    dur = "/Every 6 month";
                                    break;
                                case "P1Y":
                                    dur = "/Yearly";
                                    break;
                                case "P1W":
                                    dur = "/Weekly";
                                    break;
                                case "P3W":
                                    dur = "/Every /3 Week";
                                    break;
                            }
                            phases += "\n" + price + dur;
                        }
                    }
                }
            }

            @Override
            public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
                if (billingResult.getResponseCode() == BillingClient.BillingResponseCode.OK) {
                    ExecutorService executorService = Executors.newSingleThreadExecutor();
                    executorService.execute(() -> {
                        QueryProductDetailsParams queryProductDetailsParams =
                                QueryProductDetailsParams.newBuilder()
                                        .setProductList(
                                                ImmutableList.of(
                                                        QueryProductDetailsParams.Product.newBuilder()
                                                                .setProductId("adapty.yearly")
                                                                .setProductType(BillingClient.ProductType.SUBS)
                                                                .build()))
                                        .build();

                        billingClient.queryProductDetailsAsync(
                                queryProductDetailsParams,
                                this::onProductDetailsResponse
                        );
                    });
                    runOnUiThread(() -> {
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        tv_subid_y.setText(subName);
                        year_price.setText(phases);
                        tv_benifit_y.setText(des);
                        getPriceMonthly();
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

    public void getPriceMonthly_click(View view) {
        getPriceMonthly();
    }

    public void getPriceYearly_click(View view) {
        getPriceYearly();
    }

    public void btn_sub_monthly_click() {
        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingServiceDisconnected() {

            }

            @Override
            public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
                QueryProductDetailsParams queryProductDetailsParams =
                        QueryProductDetailsParams.newBuilder().setProductList(
                                        ImmutableList.of(QueryProductDetailsParams.Product.newBuilder()
                                                .setProductId("adapty.monthly")
                                                .setProductType(BillingClient.ProductType.SUBS)
                                                .build()))
                                .build();
                billingClient.queryProductDetailsAsync(
                        queryProductDetailsParams,
                        (billingResult1, productDetailsList) -> {
                            // check billingResult
                            // process returned productDetailsList
                            for (ProductDetails productDetails : Objects.requireNonNull(productDetailsList)) {
                                assert productDetails.getSubscriptionOfferDetails() != null;
                                String ofertocken = productDetails.getSubscriptionOfferDetails().get(0).getOfferToken();
                                ImmutableList<BillingFlowParams.ProductDetailsParams> productDetailsParamsList =
                                        ImmutableList.of(
                                                BillingFlowParams.ProductDetailsParams.newBuilder()
                                                        // retrieve a value for "productDetails" by calling queryProductDetailsAsync()
                                                        .setProductDetails(productDetails)
                                                        // For one-time products, "setOfferToken" method shouldn't be called.
                                                        // For subscriptions, to get an offer token, call
                                                        // ProductDetails.subscriptionOfferDetails() for a list of offers
                                                        // that are available to the user.
                                                        .setOfferToken(ofertocken)
                                                        .build()
                                        );

                                BillingFlowParams billingFlowParams = BillingFlowParams.newBuilder()
                                        .setProductDetailsParamsList(productDetailsParamsList)
                                        .build();
// Launch the billing flow
                                billingClient.launchBillingFlow(InAppActivity.this, billingFlowParams);
                            }
                        }
                );
            }
        });
    }

    public void btn_sub_yearly_click() {
        billingClient.startConnection(new BillingClientStateListener() {
            @Override
            public void onBillingServiceDisconnected() {

            }

            @Override
            public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
                QueryProductDetailsParams queryProductDetailsParams =
                        QueryProductDetailsParams.newBuilder().setProductList(
                                        ImmutableList.of(QueryProductDetailsParams.Product.newBuilder()
                                                .setProductId("adapty.yearly")
                                                .setProductType(BillingClient.ProductType.SUBS)
                                                .build()))
                                .build();
                billingClient.queryProductDetailsAsync(
                        queryProductDetailsParams,
                        (billingResult1, productDetailsList) -> {
                            // check billingResult
                            // process returned productDetailsList
                            for (ProductDetails productDetails : productDetailsList) {
                                assert productDetails.getSubscriptionOfferDetails() != null;
                                String ofertocken = productDetails.getSubscriptionOfferDetails().get(0).getOfferToken();
                                ImmutableList<BillingFlowParams.ProductDetailsParams> productDetailsParamsList =
                                        ImmutableList.of(
                                                BillingFlowParams.ProductDetailsParams.newBuilder()
                                                        // retrieve a value for "productDetails" by calling queryProductDetailsAsync()
                                                        .setProductDetails(productDetails)
                                                        // For one-time products, "setOfferToken" method shouldn't be called.
                                                        // For subscriptions, to get an offer token, call
                                                        // ProductDetails.subscriptionOfferDetails() for a list of offers
                                                        // that are available to the user.
                                                        .setOfferToken(ofertocken)
                                                        .build()
                                        );

                                BillingFlowParams billingFlowParams = BillingFlowParams.newBuilder()
                                        .setProductDetailsParamsList(productDetailsParamsList)
                                        .build();
// Launch the billing flow
                                billingClient.launchBillingFlow(InAppActivity.this, billingFlowParams);
                            }
                        }
                );
            }
        });
    }

    public void restartApp() {
        // Get the base context and the package manager to launch the main activity
        Intent intent = getBaseContext().getPackageManager()
                .getLaunchIntentForPackage(getBaseContext().getPackageName());

        if (intent != null) {
            // Clear the back stack and create a new task
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        }

        // Kill the current process
        Process.killProcess(Process.myPid());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (billingClient != null) {
            billingClient.endConnection();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}