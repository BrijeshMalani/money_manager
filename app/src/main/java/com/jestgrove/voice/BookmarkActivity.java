package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.AdapterBookmark;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class BookmarkActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(BookmarkActivity.this);
    ImageView img_back;
    TextView total_income, total_expenses, final_total;
    RecyclerView rcv_bookmark_list;
    AdapterBookmark adapterBookmark;
    TextView no_data;

    @Override
    protected void onResume() {
        super.onResume();
        rcv_bookmark_list();
        check_internet.check_internet();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_bookmark);
        img_back = findViewById(R.id.img_back);
        total_income = findViewById(R.id.total_income);
        total_expenses = findViewById(R.id.total_expenses);
        final_total = findViewById(R.id.final_total);
        rcv_bookmark_list = findViewById(R.id.rcv_bookmark_list);
        no_data = findViewById(R.id.no_data);
        rcv_bookmark_list();
        img_back.setOnClickListener(v -> finish());
    }

    private void rcv_bookmark_list() {
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest request = new StringRequest(Request.Method.POST, BASE_URL + "bookmarks", response -> {
            try {
                JSONObject jsonResponse = new JSONObject(response);
                String success = jsonResponse.getString("success");
                if (success.equals("true")) {
                    total_income.setText(jsonResponse.getString("totalIncome"));
                    total_expenses.setText(jsonResponse.getString("totalExpense"));
                    final_total.setText(jsonResponse.getString("finalTotal"));
                    if (final_total.equals("0.00")) {
                        no_data.setVisibility(View.VISIBLE);
                        rcv_bookmark_list.setVisibility(View.GONE);
                    } else {
                        no_data.setVisibility(View.GONE);
                        rcv_bookmark_list.setVisibility(View.VISIBLE);
                    }
                    JSONArray jarray_api_data = jsonResponse.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    rcv_bookmark_list.setLayoutManager(new LinearLayoutManager(BookmarkActivity.this));
                    rcv_bookmark_list.setHasFixedSize(true);
                    adapterBookmark = new AdapterBookmark(BookmarkActivity.this, jarray_api_data);
                    rcv_bookmark_list.setAdapter(adapterBookmark);
                } else {
                    Toast.makeText(BookmarkActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, Throwable::printStackTrace) {
            // Add the Authorization header
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        queue.add(request);
    }
}