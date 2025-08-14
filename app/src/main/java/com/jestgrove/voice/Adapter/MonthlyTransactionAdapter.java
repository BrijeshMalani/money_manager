package com.jestgrove.voice.Adapter;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.MonthlyActivity;
import com.jestgrove.voice.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MonthlyTransactionAdapter extends RecyclerView.Adapter<MonthlyTransactionAdapter.ViewHolder> {

    Activity activity;
    private final JSONArray arrayList;

    public MonthlyTransactionAdapter(Activity activity, JSONArray arrayList) {
        this.activity = activity;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public MonthlyTransactionAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(activity).inflate(R.layout.monthly_transaction_list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MonthlyTransactionAdapter.ViewHolder holder, int position) {
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            int transaction_count = jsonObject.getInt("transaction_count");
            String month_name = jsonObject.getString("month_name");
            String date_range = jsonObject.getString("date_range");
            String total_income = jsonObject.getString("total_income");
            String total_expenses = jsonObject.getString("total_expense");
            JSONArray jsonArray = jsonObject.getJSONArray("transaction_data");

            holder.month_name.setText(month_name);
            holder.total_income.setText(total_income);
            holder.total_expenses.setText(total_expenses);
            holder.date_range.setText(date_range);
            holder.monthly_enry.setOnClickListener(v -> {
                if (transaction_count == 0) {
                    Toast.makeText(activity, "No Data Available", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(activity, MonthlyActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent.putExtra("transaction_data", jsonArray.toString());
                    intent.putExtra("month_name", month_name);
                    activity.startActivity(intent);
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
        LinearLayout monthly_enry;
        TextView month_name;
        TextView total_income;
        TextView total_expenses;
        TextView date_range;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            monthly_enry = itemView.findViewById(R.id.monthly_enry);
            month_name = itemView.findViewById(R.id.month_name);
            total_income = itemView.findViewById(R.id.total_income);
            total_expenses = itemView.findViewById(R.id.total_expenses);
            date_range = itemView.findViewById(R.id.date_range);
        }
    }
}
