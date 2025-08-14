package com.jestgrove.voice.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {
    Activity activity;
    private final JSONArray arrayList;
    TransactionSubAdapter transactionSubAdapter;

    public TransactionAdapter(FragmentActivity activity, JSONArray arrayList) {
        this.activity = activity;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public TransactionAdapter.TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(activity).inflate(R.layout.transaction_list_item, parent, false);
        return new TransactionViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull TransactionAdapter.TransactionViewHolder holder, int position) {
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            String day = jsonObject.getString("day");
            String month = jsonObject.getString("month");
            String year = jsonObject.getString("year");
            String weekday = jsonObject.getString("weekday");
            String transaction_income = jsonObject.getString("transaction_income");
            String transaction_expense = jsonObject.getString("transaction_expense");
            holder.dayNumber.setText(day);
            holder.dayOfWeek.setText(weekday);
            holder.month.setText(month);
            holder.Year.setText(year);
            holder.transaction_income.setText(Common.currency + " " + transaction_income);
            holder.transaction_expense.setText(Common.currency + " " + transaction_expense);
            JSONArray jsonArray = jsonObject.getJSONArray("transaction_data");

            holder.rcv_transaction_sublist.setLayoutManager(new LinearLayoutManager(activity));
            holder.rcv_transaction_sublist.setHasFixedSize(true);
            transactionSubAdapter = new TransactionSubAdapter(activity, jsonArray);
            holder.rcv_transaction_sublist.setAdapter(transactionSubAdapter);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return arrayList.length();
    }

    public static class TransactionViewHolder extends RecyclerView.ViewHolder {
        CardView transaction_entry;
        TextView dayNumber, dayOfWeek, month, Year, transaction_income, transaction_expense;
        RecyclerView rcv_transaction_sublist;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            // Get views
            transaction_entry = itemView.findViewById(R.id.transaction_entry);
            dayNumber = itemView.findViewById(R.id.dayNumber);
            dayOfWeek = itemView.findViewById(R.id.dayOfWeek);
            month = itemView.findViewById(R.id.month);
            Year = itemView.findViewById(R.id.Year);
            transaction_income = itemView.findViewById(R.id.transaction_income);
            transaction_expense = itemView.findViewById(R.id.transaction_expense);
            rcv_transaction_sublist = itemView.findViewById(R.id.rcv_transaction_sublist);
        }
    }
}
