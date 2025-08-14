package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.TransactionAdapter;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class DailyFragment extends Fragment {
    private Calendar calendar;
    RecyclerView rcv_transaction_list;
    TransactionAdapter transactionAdapter;
    TextView total_income, total_expense, final_total;
    TextView txt_year, txt_month;
    ImageView back_slide, forword_slide;
    String formattedDate, formattedDate1, formattedDate01;

    public DailyFragment() {
    }

    @Override
    public void onResume() {
        getTransactionData(formattedDate1, formattedDate);
        super.onResume();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_daily, container, false);

        calendar = Calendar.getInstance();
        back_slide = view.findViewById(R.id.back_slide);
        forword_slide = view.findViewById(R.id.forword_slide);
        txt_month = view.findViewById(R.id.txt_month);
        txt_year = view.findViewById(R.id.txt_year);
        ImageView fabMain = view.findViewById(R.id.fab_main);
        total_income = view.findViewById(R.id.total_income);
        total_expense = view.findViewById(R.id.total_expenses);
        final_total = view.findViewById(R.id.final_total);
        rcv_transaction_list = view.findViewById(R.id.rcv_transaction_list);
        updateDate();
        getTransactionData(formattedDate1, formattedDate);
        if (Common.USER_TYPE == 1) {
            fabMain.setVisibility(View.GONE);
        }

        back_slide.setOnClickListener(v -> {
            calendar.add(Calendar.MONTH, -1);
            updateDate();
        });
        forword_slide.setOnClickListener(v -> {
            calendar.add(Calendar.MONTH, 1);
            updateDate();
        });
        fabMain.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), TransactionActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("edit", "");
            intent.putExtra("transaction_id", "");
            startActivity(intent);
        });
        return view;
    }

    private void updateDate() {
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat1 = new SimpleDateFormat("MM");
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat01 = new SimpleDateFormat("MMM");
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy");
        formattedDate1 = dateFormat1.format(calendar.getTime());
        formattedDate01 = dateFormat01.format(calendar.getTime());
        formattedDate = dateFormat.format(calendar.getTime());
        txt_month.setText(formattedDate01);
        txt_year.setText(formattedDate);
        getTransactionData(formattedDate1, formattedDate);
    }

    private void getTransactionData(String month, String year) {
        JSONObject dateWiseData = new JSONObject();
        try {
            dateWiseData.put("search_bymonth", month);
            dateWiseData.put("search_byyear", year);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "transactions", dateWiseData, response -> {
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    JSONArray jarray_api_data = response.getJSONArray("data");
                    String totalIncome = response.getString("totalIncome");
                    String totalExpense = response.getString("totalExpense");
                    String finalTotal = response.getString("finalTotal");

                    total_income.setText(totalIncome);
                    total_expense.setText(totalExpense);
                    final_total.setText(finalTotal);

                    Log.d("API Response", "Success: " + success);
                    // Use GridLayoutManager with 3
                    rcv_transaction_list.setLayoutManager(new LinearLayoutManager(getContext()));
                    rcv_transaction_list.setHasFixedSize(true);
                    transactionAdapter = new TransactionAdapter((FragmentActivity) getContext(), jarray_api_data);
                    rcv_transaction_list.setAdapter(transactionAdapter);
                } else {
                    Toast.makeText(getActivity(), "Category Data not Found !", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(getActivity(), "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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
        RequestQueue requestQueue = Volley.newRequestQueue(requireActivity());
        requestQueue.add(jsonObjectRequest);
    }
}