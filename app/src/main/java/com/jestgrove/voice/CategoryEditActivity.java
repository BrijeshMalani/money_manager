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
import com.jestgrove.voice.Adapter.AdapterCategoriesEditList;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CategoryEditActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(CategoryEditActivity.this);
    ImageView add_category;
    JSONArray jarray_api_data;
    RecyclerView rcv_category_edit_list;
    AdapterCategoriesEditList adapterCategoriesEditList;
    int tran_type;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads = new SlotsAdmob();
    RelativeLayout bottomNative1;

    @Override
    protected void onResume() {
        super.onResume();
        getCategoryEditData(tran_type);
        check_internet.check_internet();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_category_edit);
        tran_type = getIntent().getIntExtra("tran_type", 0);

        add_category = findViewById(R.id.add_category);
        rcv_category_edit_list = findViewById(R.id.rcv_category_edit_list);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);

        if (Common.noads == 1) {
            ads.loadNativeAd(CategoryEditActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        getCategoryEditData(tran_type);

        add_category.setOnClickListener(v -> {
            Intent intent = new Intent(CategoryEditActivity.this, CategoryAddActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("categoryaction", getString(R.string.add_category));
            intent.putExtra("category_id", "");
            intent.putExtra("category_name", "");
            intent.putExtra("tran_type", tran_type);
            startActivity(intent);
        });
    }

    private void getCategoryEditData(int tran_type) {
        JSONObject categoryData = new JSONObject();
        try {
            categoryData.put("type_id", tran_type);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "categorys", categoryData, response -> {
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    jarray_api_data = response.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    // Use GridLayoutManager with 3 columns0
                    rcv_category_edit_list.setLayoutManager(new GridLayoutManager(CategoryEditActivity.this, 1));
                    rcv_category_edit_list.setHasFixedSize(true);
                    adapterCategoriesEditList = new AdapterCategoriesEditList(CategoryEditActivity.this, jarray_api_data, tran_type);
                    rcv_category_edit_list.setAdapter(adapterCategoriesEditList);
                } else {
                    Toast.makeText(CategoryEditActivity.this, "Category Data not Found !", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(CategoryEditActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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