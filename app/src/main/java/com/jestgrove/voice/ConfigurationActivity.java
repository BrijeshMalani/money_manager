package com.jestgrove.voice;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import java.util.Objects;

public class ConfigurationActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(ConfigurationActivity.this);
    ImageView img_back;
    TextView txt_income_category_setting, txt_expense_category_setting, txt_Income_Expense_color, txt_passcode, txt_Reminder, currency_change, currency_language;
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
        setContentView(R.layout.activity_configuration);
        ads = new SlotsAdmob();
        img_back = findViewById(R.id.img_back);
        txt_income_category_setting = findViewById(R.id.txt_income_category_setting);
        txt_expense_category_setting = findViewById(R.id.txt_expense_category_setting);
        txt_Income_Expense_color = findViewById(R.id.txt_Income_Expense_color);
        txt_passcode = findViewById(R.id.txt_passcode);
        txt_Reminder = findViewById(R.id.txt_Reminder);
        currency_change = findViewById(R.id.currency_change);
        currency_language = findViewById(R.id.currency_language);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);

        img_back.setOnClickListener(v -> finish());
        txt_income_category_setting.setOnClickListener(v -> {
            Intent intent = new Intent(ConfigurationActivity.this, CategoryEditActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("tran_type", 1);
            startActivity(intent);
        });
        txt_expense_category_setting.setOnClickListener(v -> {
            Intent intent = new Intent(ConfigurationActivity.this, CategoryEditActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("tran_type", 2);
            startActivity(intent);
        });
        txt_Income_Expense_color.setOnClickListener(v -> AlertDeleteDialogue());
        txt_passcode.setOnClickListener(v -> {
            Intent intent = new Intent(ConfigurationActivity.this, PasscodeSettingActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        txt_Reminder.setOnClickListener(v -> {
            Intent intent = new Intent(ConfigurationActivity.this, ReminderActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        currency_change.setOnClickListener(v -> startActivity(new Intent(ConfigurationActivity.this, CurrencyChangeActiviy.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        currency_language.setOnClickListener(v -> startActivity(new Intent(ConfigurationActivity.this, ChooseLanguagesActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
        if (Common.noads == 1) {
            ads.loadNativeAd(ConfigurationActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
    }

    private void AlertDeleteDialogue() {
        final Dialog dialog = new Dialog(ConfigurationActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.custom_dialog_info);

        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.alertDia_custum;
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCancelable(true);
    }
}