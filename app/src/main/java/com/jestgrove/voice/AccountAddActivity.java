package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class AccountAddActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(AccountAddActivity.this);
    ImageView img_back;
    EditText edt_add_accoount;
    TextView btn_save_add_account, text_transaction;
    String AddAccount;
    String Accounttype;
    int AccountId;
    String AccountName;
    String url;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads;
    RelativeLayout bottomNative1;
    LoadAd loadGoogleAds = new LoadAd();

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_account_add);
        ads = new SlotsAdmob();
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);
        img_back = findViewById(R.id.img_back);
        edt_add_accoount = findViewById(R.id.edt_add_account);
        btn_save_add_account = findViewById(R.id.btn_save_add_account);
        text_transaction = findViewById(R.id.text_transaction);

        Accounttype = getIntent().getStringExtra("accountaction");
        AccountId = getIntent().getIntExtra("account_id", 0);
        AccountName = getIntent().getStringExtra("account_name");
        text_transaction.setText(Accounttype);
        if (Common.noads == 1) {
            ads.bannerNativeAds(AccountAddActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        if (Accounttype.equals(getString(R.string.edit_account))) {
            edt_add_accoount.setText(AccountName);
            url = BASE_URL + "payment/" + AccountId;
        } else {
            url = BASE_URL + "payment";
        }
        img_back.setOnClickListener(v -> finish());
        edt_add_accoount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                AddAccount = edt_add_accoount.getText().toString().trim();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        btn_save_add_account.setOnClickListener(v -> {
            AddAccount = edt_add_accoount.getText().toString().trim();
            if (Common.noads == 0) {
                if (AddAccount.equals("")) {
                    Toast.makeText(AccountAddActivity.this, "Empty Account Name", Toast.LENGTH_SHORT).show();
                } else {
                    addAccountData();
                }
            } else {
                loadGoogleAds.showInd(AccountAddActivity.this, () -> {
                    if (AddAccount.equals("")) {
                        Toast.makeText(AccountAddActivity.this, "Empty Account Name", Toast.LENGTH_SHORT).show();
                    } else {
                        addAccountData();
                    }
                });
            }

        });
    }

    private void addAccountData() {
        // Create JSON payload
        JSONObject jsonPayload = new JSONObject();
        try {
            jsonPayload.put("payment_name", AddAccount);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, jsonPayload, response -> {
            // Handle the successful response here
            Toast.makeText(AccountAddActivity.this, "Account added: ", Toast.LENGTH_SHORT).show();
            finish();
        }, error -> {
            // Handle the error here
//                Toast.makeText(AccountAddActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
        }) {
            // Add Authorization header
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        // Add the request to the Volley request queue
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(jsonObjectRequest);
    }
}