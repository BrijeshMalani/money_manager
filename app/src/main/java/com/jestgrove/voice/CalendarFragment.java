package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.TransactionAdapter;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class CalendarFragment extends Fragment {
    JSONArray jarray_api_data;
    RecyclerView rcv_date_transaction_list;
    private CalendarView calendarView;
    TransactionAdapter transactionAdapter;
    TextView total_income, total_expenses, final_total;
    androidx.appcompat.widget.LinearLayoutCompat show_data;
    String selectedDate;

    @Override
    public void onResume() {
        super.onResume();
        getDateWiseTransactionData(selectedDate);
    }

    public CalendarFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calendar, container, false);
        rcv_date_transaction_list = view.findViewById(R.id.rcv_date_transaction_list);
        calendarView = view.findViewById(R.id.calendarView);
        total_income = view.findViewById(R.id.total_income);
        total_expenses = view.findViewById(R.id.total_expenses);
        final_total = view.findViewById(R.id.final_total);
        show_data = view.findViewById(R.id.show_data);

        // Set a date change listener
        calendarView.setOnDateChangeListener((view1, year, month, dayOfMonth) -> {
            selectedDate = String.format(Locale.getDefault(), "%02d-%02d-%d", dayOfMonth, month + 1, year);
            if (selectedDate != null) {
                show_data.setVisibility(View.VISIBLE);
                getDateWiseTransactionData(selectedDate);
            } else {
                Toast.makeText(getActivity(), "No Data Found !", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void getDateWiseTransactionData(String description) {
        JSONObject dateWiseData = new JSONObject();
        try {
            dateWiseData.put("search_bydate", description);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "transactions", dateWiseData, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                try {
                    String success = response.getString("success");
                    if (success.equals("true")) {
                        jarray_api_data = response.getJSONArray("data");
                        String totalIncome = response.getString("totalIncome");
                        String totalExpense = response.getString("totalExpense");
                        String finalTotal = response.getString("finalTotal");

                        total_income.setText(totalIncome);
                        total_expenses.setText(totalExpense);
                        final_total.setText(finalTotal);

                        Log.d("API Response", "Success: " + success);
                        // Use GridLayoutManager with 3 columns0
                        rcv_date_transaction_list.setLayoutManager(new LinearLayoutManager(getContext()));
                        rcv_date_transaction_list.setHasFixedSize(true);
                        transactionAdapter = new TransactionAdapter((FragmentActivity) getContext(), jarray_api_data);
                        rcv_date_transaction_list.setAdapter(transactionAdapter);
                    } else {
                        Toast.makeText(getActivity(), "Category Data not Found !", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                // Handle the error here
//                Toast.makeText(getActivity(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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
        RequestQueue requestQueue = Volley.newRequestQueue(getActivity());
        requestQueue.add(jsonObjectRequest);
    }
}