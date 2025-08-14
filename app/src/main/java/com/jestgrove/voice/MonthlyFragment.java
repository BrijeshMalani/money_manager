package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.MonthlyTransactionAdapter;
import com.jestgrove.voice.utils.Common;
import com.jestgrove.voice.utils.OnSwipeTouchListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class MonthlyFragment extends Fragment {
    LinearLayout layout;
    TextView number;
    private Calendar calendar;
    TextView total_income;
    TextView total_expenses;
    TextView final_total;
    RecyclerView rcv_monthly_transaction_list;
    MonthlyTransactionAdapter monthlyTransactionAdapter;
    String formattedDate;
    ImageView back_slide, forword_slide;

    @Override
    public void onResume() {
        super.onResume();
        getMonthlyTransactions(formattedDate);
    }

    public MonthlyFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_monthly, container, false);

        back_slide = view.findViewById(R.id.back_slide);
        forword_slide = view.findViewById(R.id.forword_slide);
        number = view.findViewById(R.id.number);
        layout = view.findViewById(R.id.relativeLayout);
        total_income = view.findViewById(R.id.total_income);
        total_expenses = view.findViewById(R.id.total_expenses);
        final_total = view.findViewById(R.id.final_total);
        rcv_monthly_transaction_list = view.findViewById(R.id.rcv_monthly_transaction_list);
        calendar = Calendar.getInstance();
        updateDate();
        back_slide.setOnClickListener(v -> {
            calendar.add(Calendar.YEAR, -1);
            updateDate();
        });
        forword_slide.setOnClickListener(v -> {
            calendar.add(Calendar.YEAR, 1);
            updateDate();
        });

        rcv_monthly_transaction_list.setOnTouchListener(new OnSwipeTouchListener(getActivity()) {
            @Override
            public void onSwipeLeft() {
                super.onSwipeLeft();
                calendar.add(Calendar.YEAR, 1);
                updateDate();
//                Toast.makeText(getActivity(), "Swipe Left gesture detected" + no, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onSwipeRight() {
                super.onSwipeRight();
                calendar.add(Calendar.YEAR, -1);
                updateDate();
//                Toast.makeText(getActivity(), "Swipe Right gesture detected" + no, Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void updateDate() {
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy");
        formattedDate = dateFormat.format(calendar.getTime());
        number.setText(formattedDate);
        getMonthlyTransactions(formattedDate);
    }

    private void getMonthlyTransactions(String formattedDate) {
        RequestQueue queue = Volley.newRequestQueue(requireActivity());
        StringRequest request = new StringRequest(Request.Method.POST, BASE_URL + "transactions/month/" + formattedDate, response -> {
            try {
                JSONObject jsonResponse = new JSONObject(response);
                String success = jsonResponse.getString("success");
                if (success.equals("true")) {
                    total_income.setText(jsonResponse.getString("totalIncome"));
                    total_expenses.setText(jsonResponse.getString("totalExpense"));
                    final_total.setText(jsonResponse.getString("finalTotal"));

                    JSONArray jarray_api_data = jsonResponse.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    rcv_monthly_transaction_list.setLayoutManager(new LinearLayoutManager(getActivity()));
                    rcv_monthly_transaction_list.setHasFixedSize(true);
                    monthlyTransactionAdapter = new MonthlyTransactionAdapter(getActivity(), jarray_api_data);
                    rcv_monthly_transaction_list.setAdapter(monthlyTransactionAdapter);
                } else {
                    Toast.makeText(getActivity(), "Something went wrong !", Toast.LENGTH_SHORT).show();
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