package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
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
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.jestgrove.voice.Adapter.AdapterCategoryDataList;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IncomeFragment extends Fragment {
    LinearLayout select_period;
    private Calendar calendar;
    TextView no_data_chart1, txt_month, txt_year;
    Spinner spinner;
    BarChart barChart;
    ArrayList<BarEntry> visitors;
    List<String> labels;
    RecyclerView rcv_category_list;
    ImageView back_slide, forword_slide;
    AdapterCategoryDataList adapterCategoryDataList;
    String formattedDate, formattedDate1, formattedDate01;
    EditText edt_date_picker, edt_date_picker2;
    int type = 1;
    String action = "1";
    String date, date2;

    @Override
    public void onResume() {
        super.onResume();
        getCategoryTransactions(type, formattedDate1, formattedDate);
    }

    public IncomeFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_income, container, false);
        calendar = Calendar.getInstance();
        select_period = view.findViewById(R.id.select_period);
        no_data_chart1 = view.findViewById(R.id.no_data_chart1);
        spinner = view.findViewById(R.id.spinner);
        back_slide = view.findViewById(R.id.back_slide);
        txt_month = view.findViewById(R.id.txt_month);
        txt_year = view.findViewById(R.id.txt_year);
        forword_slide = view.findViewById(R.id.forword_slide);
        barChart = view.findViewById(R.id.barChart);
        rcv_category_list = view.findViewById(R.id.rcv_category_list);
        edt_date_picker = view.findViewById(R.id.edt_date_picker);
        edt_date_picker2 = view.findViewById(R.id.edt_date_picker2);
        Spinner spinner = view.findViewById(R.id.spinner);
        edt_date_picker.setFocusable(false);
        edt_date_picker2.setFocusable(false);
        Date currentDate = calendar.getTime();
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        date = dateFormat.format(currentDate);
        edt_date_picker.setText(date);
        edt_date_picker2.setText(date);

        updateDate();
        getCategoryTransactions(type, formattedDate1, formattedDate);
        back_slide.setOnClickListener(v -> {
            switch (action) {
                case "0":
                case "3":
                    break;
                case "1":
                    calendar.add(Calendar.MONTH, -1);
                    break;
                case "2":
                    calendar.add(Calendar.YEAR, -1);
                    break;
            }
            updateDate();
        });
        forword_slide.setOnClickListener(v -> {
            switch (action) {
                case "0":
                    break;
                case "1":
                    calendar.add(Calendar.MONTH, 1);
                    break;
                case "2":
                    calendar.add(Calendar.YEAR, 1);
                    break;
            }
            updateDate();
        });

        edt_date_picker.setOnClickListener(v -> pickDateTime());
        edt_date_picker2.setOnClickListener(v -> pickDateTime2());

        ArrayAdapter<CharSequence> dataAdapter = ArrayAdapter.createFromResource(getActivity(), R.array.spinner_items, android.R.layout.simple_spinner_item);
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(dataAdapter);
        // Set "Monthly" as the default selection
        int defaultPosition = 1;  // "Monthly" is at index 1
        spinner.setSelection(defaultPosition);

        // Set up item selected listener
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                ((TextView) view).setTextColor(Color.parseColor("#000000")); // Change to your desired color
                if (selectedItem.equals(getString(R.string.weekly_))) {
                    action = "0";
                    back_slide.setVisibility(View.GONE);
                    txt_month.setVisibility(View.GONE);
                    txt_year.setVisibility(View.GONE);
                    forword_slide.setVisibility(View.GONE);
                    edt_date_picker.setVisibility(View.VISIBLE);
                    edt_date_picker2.setVisibility(View.GONE);
                }
                if (selectedItem.equals(getString(R.string.monthly_))) {
                    action = "1";
                    back_slide.setVisibility(View.VISIBLE);
                    txt_month.setVisibility(View.VISIBLE);
                    txt_year.setVisibility(View.VISIBLE);
                    forword_slide.setVisibility(View.VISIBLE);
                    edt_date_picker.setVisibility(View.GONE);
                    edt_date_picker2.setVisibility(View.GONE);
                }
                if (selectedItem.equals(getString(R.string.anually_))) {
                    action = "2";
                    back_slide.setVisibility(View.VISIBLE);
                    txt_month.setVisibility(View.GONE);
                    txt_year.setVisibility(View.VISIBLE);
                    forword_slide.setVisibility(View.VISIBLE);
                    edt_date_picker.setVisibility(View.GONE);
                    edt_date_picker2.setVisibility(View.GONE);
                }
                if (selectedItem.equals(getString(R.string.period_))) {
                    action = "3";
                    back_slide.setVisibility(View.GONE);
                    txt_month.setVisibility(View.GONE);
                    txt_year.setVisibility(View.GONE);
                    forword_slide.setVisibility(View.GONE);
                    edt_date_picker.setVisibility(View.VISIBLE);
                    edt_date_picker2.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No action needed here
            }
        });

        return view;
    }

    private void pickDateTime() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), (view, year, monthOfYear, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, monthOfYear);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Format the date and time
            Date currentDate = calendar.getTime();
            @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");  //"dd/MM/yyyy HH:mm:ss"
            date = dateFormat.format(currentDate);
            edt_date_picker.setText(date);
            if (action.equals("0")) {
                getCategoryTransactions(type, date, date2);
            } else if (action.equals("3")) {
                getCategoryTransactions(type, date, date2);
            }
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void pickDateTime2() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), (view, year, monthOfYear, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, monthOfYear);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Format the date and time
            Date currentDate = calendar.getTime();
            @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");  //"dd/MM/yyyy HH:mm:ss"
            date2 = dateFormat.format(currentDate);
            edt_date_picker2.setText(date2);
            getCategoryTransactions(type, date, date2);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void updateDate() {
        switch (action) {
            case "0": {
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat1 = new SimpleDateFormat("MM");
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat01 = new SimpleDateFormat("MMM");
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy");
                formattedDate1 = dateFormat1.format(calendar.getTime());
                formattedDate01 = dateFormat01.format(calendar.getTime());
                formattedDate = dateFormat.format(calendar.getTime());
                txt_month.setText(formattedDate01);
                txt_year.setText(formattedDate);
                getCategoryTransactions(type, date, date2);
                break;
            }
            case "1":
            case "3": {
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat1 = new SimpleDateFormat("MM");
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat01 = new SimpleDateFormat("MMM");
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy");
                formattedDate1 = dateFormat1.format(calendar.getTime());
                formattedDate01 = dateFormat01.format(calendar.getTime());
                formattedDate = dateFormat.format(calendar.getTime());
                txt_month.setText(formattedDate01);
                txt_year.setText(formattedDate);
                getCategoryTransactions(type, formattedDate1, formattedDate);
                break;
            }
            case "2": {
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat1 = new SimpleDateFormat("MM");
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat01 = new SimpleDateFormat("MMM");
                @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy");
                formattedDate1 = dateFormat1.format(calendar.getTime());
                formattedDate01 = dateFormat01.format(calendar.getTime());
                formattedDate = dateFormat.format(calendar.getTime());
                txt_year.setText(formattedDate);
                getCategoryTransactions(type, "", formattedDate);
                break;
            }
        }
    }

    private void setupPieChart() {
        String[] labelArray = labels.toArray(new String[0]);
        // Set the text color for the X-axis
        XAxis xAxis = barChart.getXAxis();
        xAxis.setTextColor(getResources().getColor(R.color.black));
        YAxis leftAxis = barChart.getAxisLeft();
        leftAxis.setTextColor(getResources().getColor(R.color.black));
        YAxis rightAxis = barChart.getAxisRight();
        rightAxis.setTextColor(getResources().getColor(R.color.black));
        Legend legend = barChart.getLegend();
        legend.setTextColor(getResources().getColor(R.color.black));

        xAxis.setValueFormatter(new IndexAxisValueFormatter(labelArray));
        xAxis.setGranularity(1f); // Restricts interval to 1 (for each label)
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);

        BarDataSet barDataSet = new BarDataSet(visitors, "Visitors");
        barDataSet.setColors(ColorTemplate.MATERIAL_COLORS);
        barDataSet.setValueTextColor(getResources().getColor(R.color.black));
        barDataSet.setValueTextSize(16f);
        BarData barData = new BarData(barDataSet);
        barChart.setFitBars(true);
        barChart.setData(barData);
        barChart.getDescription().setText("Income");
        barChart.getDescription().setTextColor(getResources().getColor(R.color.black));
        barChart.animateY(500);
    }

    private void getCategoryTransactions(int type, String month, String year) {
        JSONObject categoryData = new JSONObject();
        try {
            if (action.equals("0")) {
                categoryData.put("group_by", "category");
                categoryData.put("type_id", type);
                categoryData.put("search_byweek", date);
            }
            if (action.equals("1")) {
                categoryData.put("group_by", "category");
                categoryData.put("type_id", type);
                categoryData.put("search_bymonth", month);
                categoryData.put("search_byyear", year);
            }
            if (action.equals("2")) {
                categoryData.put("group_by", "category");
                categoryData.put("type_id", type);
                categoryData.put("search_byyear", year);
            }
            if (action.equals("3")) {
                categoryData.put("group_by", "category");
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
                if (success.equals("true")) {
                    String total_income = response.getString("finalTotal");
                    if (total_income.equals("0.00")) {
                        no_data_chart1.setVisibility(View.VISIBLE);
                        barChart.setVisibility(View.GONE);
                    } else {
                        no_data_chart1.setVisibility(View.GONE);
                        barChart.setVisibility(View.VISIBLE);
                    }
                    JSONArray jarray_api_data = response.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    rcv_category_list.setLayoutManager(new LinearLayoutManager(getContext()));
                    rcv_category_list.setHasFixedSize(true);
                    adapterCategoryDataList = new AdapterCategoryDataList((FragmentActivity) getContext(), jarray_api_data, type, visitors, action, month, year, date, date2);
                    rcv_category_list.setAdapter(adapterCategoryDataList);

                    visitors = new ArrayList<>();
                    labels = new ArrayList<>();
                    for (int i = 0; i < jarray_api_data.length(); i++) {
                        JSONObject jsonObject = (JSONObject) jarray_api_data.get(i);
                        String category_name = jsonObject.getString("category_name");
                        String transaction_income_p = jsonObject.getString("transaction_income_p");
                        String transaction_expense_p = jsonObject.getString("transaction_expense_p");

                        BarDataSet barDataSet = new BarDataSet(visitors, "Category Expenses");
                        BarData barData = new BarData(barDataSet);
                        barChart.setData(barData);
                        barChart.invalidate(); // Refresh the chart

                        if (type == 1) {
                            float expenseAmount = Float.parseFloat(transaction_income_p);      // change by kush  * 100
                            float index = (float) i;
                            visitors.add(new BarEntry(index, expenseAmount));
                            labels.add(category_name + "%");
                        } else if (type == 2) {
                            float expenseAmount = Float.parseFloat(transaction_expense_p);      // change by kush  * 100
                            float index = (float) i;
                            visitors.add(new BarEntry(index, expenseAmount));
                            labels.add(category_name + "%");
                        }
                    }
                    setupPieChart();
                } else {
                    Toast.makeText(getActivity(), "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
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