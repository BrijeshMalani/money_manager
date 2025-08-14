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

public class CategoryAddActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(CategoryAddActivity.this);
    EditText edt_add_category;
    TextView btn_save_add_category, text_transaction;
    String AddCategory;
    String Categorytype;
    int CategoryId, tran_type;
    String CategoryName;
    String url;
    ImageView img_back;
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
        setContentView(R.layout.activity_category_add);
        ads = new SlotsAdmob();
        img_back = findViewById(R.id.img_back);
        edt_add_category = findViewById(R.id.edt_add_category);
        btn_save_add_category = findViewById(R.id.btn_save_add_category);
        text_transaction = findViewById(R.id.text_transaction);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);

        Categorytype = getIntent().getStringExtra("categoryaction");
        CategoryId = getIntent().getIntExtra("category_id", 0);
        CategoryName = getIntent().getStringExtra("category_name");
        tran_type = getIntent().getIntExtra("tran_type", 0);
        text_transaction.setText(Categorytype);
        if (Common.noads == 1) {
            ads.bannerNativeAds(CategoryAddActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        url = BASE_URL + "category";

        edt_add_category.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                AddCategory = edt_add_category.getText().toString().trim();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        btn_save_add_category.setOnClickListener(v -> {
            AddCategory = edt_add_category.getText().toString().trim();
            if (Common.noads == 0) {
                if (AddCategory.equals("")) {
                    Toast.makeText(CategoryAddActivity.this, "Empty Category Name", Toast.LENGTH_SHORT).show();
                } else {
                    addCategoryData(tran_type);
                }
            } else {
                loadGoogleAds.showInd(CategoryAddActivity.this, () -> {
                    if (AddCategory.equals("")) {
                        Toast.makeText(CategoryAddActivity.this, "Empty Category Name", Toast.LENGTH_SHORT).show();
                    } else {
                        addCategoryData(tran_type);
                    }
                });
            }
        });
        img_back.setOnClickListener(v -> finish());
    }

    private void addCategoryData(int tran_type) {
        // Create JSON payload
        JSONObject jsonPayload = new JSONObject();
        try {
            jsonPayload.put("category_name", AddCategory);
            jsonPayload.put("type_id", tran_type);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, jsonPayload, response -> {
            // Handle the successful response here
            Toast.makeText(CategoryAddActivity.this, "Category added: ", Toast.LENGTH_SHORT).show();
            finish();
        }, error -> {
            // Handle the error here
//                Toast.makeText(CategoryAddActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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