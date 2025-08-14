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

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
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

public class AccountTransactionListActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(AccountTransactionListActivity.this);
    RecyclerView rcv_account_transaction_list;
    TransactionAdapter transactionAdapter;
    JSONArray jsonArray;
    TextView txt_title;
    ImageView img_back;
    String payment_id;

    @Override
    protected void onResume() {
        super.onResume();
        getAccountTransactions();
        check_internet.check_internet();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_account_transaction_list);
        String account_name = getIntent().getStringExtra("account_name");
        payment_id = getIntent().getStringExtra("payment_id");

        rcv_account_transaction_list = findViewById(R.id.rcv_account_transaction_list);
        txt_title = findViewById(R.id.txt_title);
        img_back = findViewById(R.id.img_back);
        txt_title.setText(account_name);

        getAccountTransactions();

        img_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void getAccountTransactions() {
        JSONObject categoryData = new JSONObject();
        try {
//            categoryData.put("group_by", "payment");
            categoryData.put("payment_id", payment_id);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "transactions", categoryData, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                // Handle the successful response here
                try {
                    String success = response.getString("success");
                    if (success.equals("true")) {
                        jsonArray = response.getJSONArray("data");
                        Log.d("API Response", "Success: " + success);
                        rcv_account_transaction_list.setLayoutManager(new LinearLayoutManager(AccountTransactionListActivity.this));
                        rcv_account_transaction_list.setHasFixedSize(true);
                        transactionAdapter = new TransactionAdapter(AccountTransactionListActivity.this, jsonArray);
                        rcv_account_transaction_list.setAdapter(transactionAdapter);
                    } else {
                        Toast.makeText(AccountTransactionListActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                // Handle the error here
//                Toast.makeText(AccountTransactionListActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }) {
            // Add the Authorization header
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        // Add the request to the Volley request queue
        RequestQueue requestQueue = Volley.newRequestQueue(AccountTransactionListActivity.this);
        requestQueue.add(jsonObjectRequest);
    }
}