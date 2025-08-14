package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.TransactionAdapter;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CategoryTransactionListActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(CategoryTransactionListActivity.this);
    ImageView img_back;
    RecyclerView rcv_category_transaction_list;
    TransactionAdapter transactionAdapter;
    JSONArray jsonArray;
    TextView txt_title;
    String action;
    String month;
    String year;
    String date;
    String date2;
    int type;
    String category_id;

    @Override
    protected void onResume() {
        super.onResume();
        getCategoryTransactions(type, month, year);
        check_internet.check_internet();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_category_transaction_list);
        String category_name = getIntent().getStringExtra("category_name");
        category_id = getIntent().getStringExtra("category_id");
        action = getIntent().getStringExtra("action");
        month = getIntent().getStringExtra("month");
        year = getIntent().getStringExtra("year");
        date = getIntent().getStringExtra("date");
        date2 = getIntent().getStringExtra("date2");
        type = getIntent().getIntExtra("type", 0);
        img_back = findViewById(R.id.img_back);
        rcv_category_transaction_list = findViewById(R.id.rcv_category_transaction_list);
        txt_title = findViewById(R.id.txt_title);
        txt_title.setText(category_name);

        getCategoryTransactions(type, month, year);

        img_back.setOnClickListener(v -> finish());
    }

    private void getCategoryTransactions(int type, String month, String year) {
        JSONObject categoryData = new JSONObject();
        try {
            if (action.equals("0")) {
//                categoryData.put("group_by", "category");
                categoryData.put("category_id", category_id);
                categoryData.put("type_id", type);
                categoryData.put("search_byweek", date);
            }
            if (action.equals("1")) {
//                categoryData.put("group_by", "category");
                categoryData.put("category_id", category_id);
                categoryData.put("type_id", type);
                categoryData.put("search_bymonth", month);
                categoryData.put("search_byyear", year);
            }
            if (action.equals("2")) {
//                categoryData.put("group_by", "category");
                categoryData.put("category_id", category_id);
                categoryData.put("type_id", type);
                categoryData.put("search_byyear", year);
            }
            if (action.equals("3")) {
//                categoryData.put("group_by", "category");
                categoryData.put("category_id", category_id);
                categoryData.put("type_id", type);
                categoryData.put("start_date", date);
                categoryData.put("end_date", date2);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "transactions", categoryData, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                jsonArray = response.getJSONArray("data");
                if (success.equals("true")) {
                    Log.d("API Response", "Success: " + success);
                    rcv_category_transaction_list.setLayoutManager(new LinearLayoutManager(CategoryTransactionListActivity.this));
                    rcv_category_transaction_list.setHasFixedSize(true);
                    transactionAdapter = new TransactionAdapter(CategoryTransactionListActivity.this, jsonArray);
                    rcv_category_transaction_list.setAdapter(transactionAdapter);
                } else {
                    Toast.makeText(CategoryTransactionListActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(CategoryTransactionListActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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
        RequestQueue requestQueue = Volley.newRequestQueue(CategoryTransactionListActivity.this);
        requestQueue.add(jsonObjectRequest);
    }
}