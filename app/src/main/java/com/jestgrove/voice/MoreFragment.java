package com.jestgrove.voice;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryPurchasesParams;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.ads.Constants;
import com.jestgrove.voice.subscription.ConnectionClass;
import com.jestgrove.voice.utils.Common;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MoreFragment extends Fragment {
    LinearLayout btn_logout, Reminder, calculator, accounts, btnShare, feedback, passcode, help, configuration, Export, subuser, removeads;
    public static String fragmentBackPressed = "0";
    LinearLayout show_subuser, one_row;
    CardView show_reminder;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads;
    private BillingClient billingClient;
    Boolean ispremium = false;
    RelativeLayout bottomNative1;

    public MoreFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_more, container, false);

        ads = new SlotsAdmob();

        fragmentBackPressed = "1";
        final String packageName = requireContext().getPackageName();
        btn_logout = view.findViewById(R.id.btn_logout);
        Reminder = view.findViewById(R.id.Reminder);
        calculator = view.findViewById(R.id.calculator);
        accounts = view.findViewById(R.id.accounts);
        btnShare = view.findViewById(R.id.btnShare);
        feedback = view.findViewById(R.id.feedback);
        passcode = view.findViewById(R.id.passcode);
        help = view.findViewById(R.id.help);
        configuration = view.findViewById(R.id.configuration);
        Export = view.findViewById(R.id.Export);
        subuser = view.findViewById(R.id.subuser);
        removeads = view.findViewById(R.id.removeads);
        shimmer_view_container = view.findViewById(R.id.shimmer_view_container);
        unifiedNative = view.findViewById(R.id.unifiedNative);
        show_subuser = view.findViewById(R.id.show_subuser);
        one_row = view.findViewById(R.id.one_row);
        show_reminder = view.findViewById(R.id.show_reminder);
        bottomNative1 = view.findViewById(R.id.bottomNative1);

        if (Common.noads == 1) {
            ads.loadNativeAd(getActivity(), unifiedNative, shimmer_view_container);
        }

        if (Common.USER_TYPE == 1) {
            show_subuser.setVisibility(View.GONE);
            one_row.setVisibility(View.GONE);
            show_reminder.setVisibility(View.GONE);
        }
        if (Constants.GameZob.equals("")) {
            removeads.setVisibility(View.GONE);
        } else {
            removeads.setVisibility(View.VISIBLE);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        billingClient = BillingClient.newBuilder(requireActivity()).setListener(purchasesUpdatedListener).enablePendingPurchases().build();

        query_purchase();
        btn_logout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = requireActivity().getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE).edit();
            editor.putString("LOGIN_EMAIL", "");
            editor.putString("LOGIN_PASSWORD", "");
            editor.apply();
            Common.AndroidId = "";
            Intent intent = new Intent(getActivity(), LoginActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        Reminder.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ReminderActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        calculator.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), CalculatorActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        accounts.setOnClickListener(v -> startActivity(new Intent(getActivity(), AccountEditActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        // Play Store link
        final String playStoreLink = "https://play.google.com/store/apps/details?id=" + packageName;
        btnShare.setOnClickListener(v -> shareAppLink(playStoreLink));
        feedback.setOnClickListener(v -> startActivity(new Intent(getActivity(), FeedbackActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        passcode.setOnClickListener(v -> startActivity(new Intent(getActivity(), PasscodeSettingActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        help.setOnClickListener(v -> startActivity(new Intent(getActivity(), HelpActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        configuration.setOnClickListener(v -> startActivity(new Intent(getActivity(), ConfigurationActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        Export.setOnClickListener(v -> {
            if (Common.noads == 0) {
                startActivity(new Intent(getActivity(), ExportActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
            } else {
                startActivity(new Intent(getActivity(), InAppActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
            }
        });
        subuser.setOnClickListener(v -> startActivity(new Intent(getActivity(), SubuserActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        removeads.setOnClickListener(v -> startActivity(new Intent(getActivity(), InAppActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        return view;
    }

    // Method to share the app link
    private void shareAppLink(String link) {
        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, "Check out this app: " + link);
        sendIntent.setType("text/plain");

        Intent shareIntent = Intent.createChooser(sendIntent, "Share App Via");
        startActivity(shareIntent);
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

                        requireActivity().runOnUiThread(() -> {
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            if (ispremium) {
                                ConnectionClass.premium = true;
                                ConnectionClass.locked = false;
                                bottomNative1.setVisibility(View.GONE);
                                Common.noads = 0;
                            } else {
                                ConnectionClass.premium = false;
                                bottomNative1.setVisibility(View.VISIBLE);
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