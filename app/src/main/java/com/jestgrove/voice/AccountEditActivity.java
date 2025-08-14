package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.Adapter.AdapterAccountEditList;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class AccountEditActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(AccountEditActivity.this);
    ImageView add_account;
    JSONArray jarray_api_data;
    RecyclerView rcv_account_edit_list;
    AdapterAccountEditList adapterAccountEditList;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads = new SlotsAdmob();
    RelativeLayout bottomNative1;

    @Override
    protected void onResume() {
        super.onResume();
        getAccountEditData();
        check_internet.check_internet();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_account_edit);

        add_account = findViewById(R.id.add_account);
        rcv_account_edit_list = findViewById(R.id.rcv_account_edit_list);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);
        getAccountEditData();

        add_account.setOnClickListener(v -> {
            Intent intent = new Intent(AccountEditActivity.this, AccountAddActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("accountaction", getString(R.string.add_account));
            intent.putExtra("account_id", "");
            intent.putExtra("account_name", "");
            startActivity(intent);
        });
        if (Common.noads == 1) {
            ads.loadNativeAd(AccountEditActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
    }

    private void getAccountEditData() {
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, BASE_URL + "payment", null, response -> {
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    jarray_api_data = response.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    // Use GridLayoutManager with 3 columns0
                    rcv_account_edit_list.setLayoutManager(new GridLayoutManager(AccountEditActivity.this, 1));
                    rcv_account_edit_list.setHasFixedSize(true);
                    adapterAccountEditList = new AdapterAccountEditList(AccountEditActivity.this, jarray_api_data);
                    rcv_account_edit_list.setAdapter(adapterAccountEditList);
                } else {
                    Toast.makeText(AccountEditActivity.this, "Account Data not Found !", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(AccountEditActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
        }) {
            // Add the Authorization header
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