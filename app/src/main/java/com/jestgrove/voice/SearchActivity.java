package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.Adapter.TransactionAdapter;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class SearchActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(SearchActivity.this);
    ImageView img_back;
    RecyclerView rcv_search;
    EditText search_input;
    TransactionAdapter transactionAdapter;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads = new SlotsAdmob();
    RelativeLayout bottomNative1;

    @Override
    protected void onResume() {
        super.onResume();
        check_internet.check_internet();
        String search = search_input.getText().toString();
        getSearchTransactions(search);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Objects.requireNonNull(getSupportActionBar()).hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);
        img_back = findViewById(R.id.img_back);
        search_input = findViewById(R.id.search_input);
        rcv_search = findViewById(R.id.rcv_search);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);
        if (Common.noads == 1) {
            ads.bannerNativeAds(SearchActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        search_input.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String search = search_input.getText().toString();
                getSearchTransactions(search);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        img_back.setOnClickListener(v -> finish());

    }

    private void getSearchTransactions(String search) {
        JSONObject searchData = new JSONObject();
        try {
            searchData.put("search_txt", search);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "transactions", searchData, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    JSONArray jarray_api_data = response.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    rcv_search.setLayoutManager(new LinearLayoutManager(SearchActivity.this));
                    rcv_search.setHasFixedSize(true);
                    transactionAdapter = new TransactionAdapter(SearchActivity.this, jarray_api_data);
                    rcv_search.setAdapter(transactionAdapter);
                } else {
                    Toast.makeText(SearchActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(SearchActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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
        RequestQueue requestQueue = Volley.newRequestQueue(SearchActivity.this);
        requestQueue.add(jsonObjectRequest);
    }
}