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
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.AccountTransactionListActivity;
import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AdapterAccountDataList extends RecyclerView.Adapter<AdapterAccountDataList.ViewHolder> {

    Activity activity;
    private final JSONArray arrayList;

    public AdapterAccountDataList(Activity activity, JSONArray arrayList) {
        this.activity = activity;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public AdapterAccountDataList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.account_name_data_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull AdapterAccountDataList.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            String transaction_income = jsonObject.getString("transaction_income");
            String transaction_expense = jsonObject.getString("transaction_expense");
            String account_name = jsonObject.getString("payment_name");
            String payment_id = jsonObject.getString("payment_id");
            holder.account_income_amount.setText(Common.currency + " " +transaction_income);
            holder.account_expense_amount.setText(Common.currency + " " +transaction_expense);
            holder.account_name.setText(account_name);
            holder.card_account_view.setOnClickListener(v -> {
                Intent intent = new Intent(activity, AccountTransactionListActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                JSONArray jsonArray1;
                try {
                    jsonArray1 = jsonObject.getJSONArray("transaction_data");
                    intent.putExtra("jsonArray", jsonArray1.toString());
                    intent.putExtra("account_name", account_name);
                    intent.putExtra("payment_id", payment_id);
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
        CardView card_account_view;
        TextView account_name;
        TextView account_expense_amount;
        TextView account_income_amount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            account_name = itemView.findViewById(R.id.account_name);
            account_expense_amount = itemView.findViewById(R.id.account_expense_amount);
            account_income_amount = itemView.findViewById(R.id.account_income_amount);
            card_account_view = itemView.findViewById(R.id.card_account_view);
        }
    }
}
