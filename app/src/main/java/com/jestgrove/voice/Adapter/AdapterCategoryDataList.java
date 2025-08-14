package com.jestgrove.voice.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.CategoryTransactionListActivity;
import com.jestgrove.voice.R;
import com.github.mikephil.charting.data.BarEntry;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class AdapterCategoryDataList extends RecyclerView.Adapter<AdapterCategoryDataList.ViewHolder> {

    Activity activity;
    private final JSONArray arrayList;
    int type;
    ArrayList<BarEntry> visitors;
    String action;
    String month;
    String year;
    String date;
    String date2;

    public AdapterCategoryDataList(Activity activity, JSONArray arrayList, int type, ArrayList<BarEntry> visitors, String action, String month, String year, String date, String date2) {
        this.activity = activity;
        this.arrayList = arrayList;
        this.type = type;
        this.visitors = visitors;
        this.action = action;
        this.month = month;
        this.year = year;
        this.date = date;
        this.date2 = date2;
    }

    @NonNull
    @Override
    public AdapterCategoryDataList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.category_name_data_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull AdapterCategoryDataList.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            String transaction_income = jsonObject.getString("transaction_income");
            String transaction_expense = jsonObject.getString("transaction_expense");
            String category_name = jsonObject.getString("category_name");
            String category_id = jsonObject.getString("category_id");
            String in_tranjection_per = jsonObject.getString("transaction_income_p");
            String ex_tranjection_per =jsonObject.getString("transaction_expense_p");
            holder.category_name.setText(category_name);
            if (type == 1) {
                holder.category_total_amount.setText(Common.currency + " " +transaction_income);
                holder.category_total_amount.setTextColor(ContextCompat.getColor(activity, R.color.blue));
                holder.category_per.setText(in_tranjection_per+"%");
            } else if (type == 2) {
                holder.category_total_amount.setText(Common.currency + " " +transaction_expense);
                holder.category_total_amount.setTextColor(ContextCompat.getColor(activity, R.color.red));
                holder.category_per.setText(ex_tranjection_per+"%");
            }
            holder.card_category_view.setOnClickListener(v -> {
                Intent intent = new Intent(activity, CategoryTransactionListActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                JSONArray jsonArray1;
                try {
                    jsonArray1 = jsonObject.getJSONArray("transaction_data");
                    intent.putExtra("jsonArray", jsonArray1.toString());
                    intent.putExtra("category_name", category_name);
                    intent.putExtra("category_id", category_id);
                    intent.putExtra("action", action);
                    intent.putExtra("month", month);
                    intent.putExtra("year", year);
                    intent.putExtra("date", date);
                    intent.putExtra("date2", date2);
                    intent.putExtra("type", type);
                    activity.startActivity(intent);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return arrayList.length();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView card_category_view;
        TextView category_name;
        TextView category_total_amount;
        TextView category_per;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            category_name = itemView.findViewById(R.id.category_name);
            category_total_amount = itemView.findViewById(R.id.category_total_amount);
            card_category_view = itemView.findViewById(R.id.card_category_view);
            category_per = itemView.findViewById(R.id.category_per);
        }
    }
}
