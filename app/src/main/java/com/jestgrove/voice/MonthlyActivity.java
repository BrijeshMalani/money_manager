package com.jestgrove.voice;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.Adapter.TransactionSubAdapter;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.Objects;

public class MonthlyActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(MonthlyActivity.this);
    ImageView img_back;
    TextView title;
    RecyclerView rcv_transaction_sublist;
    JSONArray jsonArray;
    TransactionSubAdapter transactionSubAdapter;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads = new SlotsAdmob();
    RelativeLayout bottomNative1;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Objects.requireNonNull(getSupportActionBar()).hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monthly);
        String jsonArrayString = getIntent().getStringExtra("transaction_data");
        String month_name = getIntent().getStringExtra("month_name");
        try {
            jsonArray = new JSONArray(jsonArrayString);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        img_back = findViewById(R.id.img_back);
        title = findViewById(R.id.title);
        rcv_transaction_sublist = findViewById(R.id.rcv_transaction_sublist);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);
        if (Common.noads == 1) {
            ads.loadNativeAd(MonthlyActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        rcv_transaction_sublist.setLayoutManager(new LinearLayoutManager(MonthlyActivity.this));
        rcv_transaction_sublist.setHasFixedSize(true);
        transactionSubAdapter = new TransactionSubAdapter(MonthlyActivity.this, jsonArray);
        rcv_transaction_sublist.setAdapter(transactionSubAdapter);
        title.setText(month_name);
        img_back.setOnClickListener(v -> finish());
    }
}