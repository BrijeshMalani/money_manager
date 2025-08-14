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

import com.jestgrove.voice.R;
import com.jestgrove.voice.TransactionActivity;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TransactionSubAdapter extends RecyclerView.Adapter<TransactionSubAdapter.TransactionSubViewHolder> {
    Activity activity;
    private final JSONArray jsonArray;
    int to_account_id;
    int category_id;

    public TransactionSubAdapter(Activity activity, JSONArray jsonArray) {
        this.activity = activity;
        this.jsonArray = jsonArray;
    }

    @NonNull
    @Override
    public TransactionSubAdapter.TransactionSubViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(activity).inflate(R.layout.transaction_list_subitem, parent, false);
        return new TransactionSubViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull TransactionSubAdapter.TransactionSubViewHolder holder, int position) {
        try {
            JSONObject jsonObject = (JSONObject) jsonArray.get(position);
            // Get color from colors.xml
            int blueColor = ContextCompat.getColor(activity, R.color.blue);
            int redColor = ContextCompat.getColor(activity, R.color.red);
            int blackColor = ContextCompat.getColor(activity, R.color.black);
//             Set data to views
            int transaction_id = jsonObject.getInt("transaction_id");
            String amount = jsonObject.getString("amount");
            String description = jsonObject.getString("description");
            String transaction_date = jsonObject.getString("transaction_date");
            int type = jsonObject.getInt("type_id");
            if (type == 3) {
                to_account_id = jsonObject.getInt("to_payment_id");
            } else {
                category_id = jsonObject.getInt("category_id");
            }
            int account_id = jsonObject.getInt("payment_id");
            String category = jsonObject.getString("category_name");
            String account = jsonObject.getString("payment_name");
            String to_account = jsonObject.getString("to_payment_name");

            holder.textAmount.setText(Common.currency + " " + amount);
            if (type == 1) {
                holder.textAmount.setTextColor(blueColor);
            } else if (type == 2) {
                holder.textAmount.setTextColor(redColor);
            } else {
                holder.textAmount.setTextColor(blackColor);
            }
            if (type == 3) {
                holder.textCategory.setText("Transafer");
                holder.textAccount.setText(account + "~" + to_account);
            } else {
                holder.textCategory.setText(category);
                holder.textAccount.setText(account);
            }
            if (description.equals("null")) {
                holder.textDescription.setText("");
            } else {
                holder.textDescription.setText(description);
            }
            if (Common.USER_TYPE != 1) {
                holder.transaction_entry.setOnClickListener(v -> {
                    Intent intent = new Intent(activity, TransactionActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent.putExtra("edit", "edit");
                    intent.putExtra("type", type);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("transactionDate", transaction_date);
                    intent.putExtra("amount", amount);
                    intent.putExtra("category_id", category_id);
                    intent.putExtra("category", category);
                    intent.putExtra("account_id", account_id);
                    intent.putExtra("account", account);
                    intent.putExtra("to_account_id", to_account_id);
                    intent.putExtra("to_account", to_account);
                    intent.putExtra("description", description);
                    activity.startActivity(intent);
                });
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return jsonArray.length();
    }

    public static class TransactionSubViewHolder extends RecyclerView.ViewHolder {
        CardView transaction_entry;
        TextView textDate;
        TextView textAmount;
        TextView textCategory;
        TextView textAccount;
        TextView textDescription;

        public TransactionSubViewHolder(@NonNull View itemView) {
            super(itemView);
            // Get views
            transaction_entry = itemView.findViewById(R.id.transaction_entry);
            textDate = itemView.findViewById(R.id.textDate);
            textAmount = itemView.findViewById(R.id.textAmount);
            textCategory = itemView.findViewById(R.id.textCategory);
            textAccount = itemView.findViewById(R.id.textAccount);
            textDescription = itemView.findViewById(R.id.textDescription);
        }
    }
}
