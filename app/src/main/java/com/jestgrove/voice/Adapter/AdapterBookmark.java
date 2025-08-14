package com.jestgrove.voice.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AdapterBookmark extends RecyclerView.Adapter<AdapterBookmark.ViewHolder> {
    Activity activity;
    private final JSONArray arrayList;
    AdapterBookmarkSub adapterBookmarkSub;

    public AdapterBookmark(Activity activity, JSONArray arrayList) {
        this.activity = activity;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public AdapterBookmark.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(activity).inflate(R.layout.bookmark_list_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterBookmark.ViewHolder holder, int position) {
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            String transactionDate = jsonObject.getString("transaction_date");
            String transaction_income = jsonObject.getString("transaction_income");
            String transaction_expense = jsonObject.getString("transaction_expense");
            holder.textDate.setText(transactionDate);
            holder.transaction_income.setText(transaction_income);
            holder.transaction_expense.setText(transaction_expense);
            JSONArray jsonArray = jsonObject.getJSONArray("transaction_data");

            holder.rcv_transaction_sublist.setLayoutManager(new LinearLayoutManager(activity));
            holder.rcv_transaction_sublist.setHasFixedSize(true);
            adapterBookmarkSub = new AdapterBookmarkSub(activity, jsonArray);
            holder.rcv_transaction_sublist.setAdapter(adapterBookmarkSub);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return arrayList.length();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView transaction_entry;
        TextView textDate, transaction_income, transaction_expense;
        RecyclerView rcv_transaction_sublist;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            transaction_entry = itemView.findViewById(R.id.transaction_entry);
            textDate = itemView.findViewById(R.id.textDate);
            transaction_income = itemView.findViewById(R.id.transaction_income);
            transaction_expense = itemView.findViewById(R.id.transaction_expense);
            rcv_transaction_sublist = itemView.findViewById(R.id.rcv_transaction_sublist);
        }
    }
}
