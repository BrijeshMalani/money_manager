package com.jestgrove.voice.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Adapter_Income_List extends RecyclerView.Adapter<Adapter_Income_List.ViewHolder> {
    Activity activity;
    private JSONArray arrayList;

    public Adapter_Income_List(FragmentActivity activity, JSONArray arrayList) {
        this.activity = activity;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public Adapter_Income_List.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.transaction_list_item, parent, false);
        return new Adapter_Income_List.ViewHolder(rowItem);
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public void onBindViewHolder(@NonNull Adapter_Income_List.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            // Get color from colors.xml
            int blueColor = ContextCompat.getColor(activity, R.color.blue);
            int redColor = ContextCompat.getColor(activity, R.color.red);
            // Set data to views
            int type = jsonObject.getInt("type_id");
            String description = (jsonObject.getString("description"));
            holder.textDate.setText(jsonObject.getString("transaction_date"));
            holder.textAmount.setText(jsonObject.getString("amount"));
            if (type == 1) {
                holder.textAmount.setTextColor(blueColor);
            } else {
                holder.textAmount.setTextColor(redColor);
            }
            holder.textCategory.setText(jsonObject.getString("category_name"));
            holder.textAccount.setText(jsonObject.getString("payment_name"));
            if (description.equals("null")) {
                holder.textDescription.setText("");
            } else {
                holder.textDescription.setText(jsonObject.getString("description"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return arrayList.length();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        CardView transaction_entry;
        TextView textDate;
        TextView textAmount;
        TextView textCategory;
        TextView textAccount;
        TextView textDescription;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Get views
            transaction_entry = itemView.findViewById(R.id.transaction_entry);
            textDate = itemView.findViewById(R.id.textDate);
            textAmount = itemView.findViewById(R.id.textAmount);
            textCategory = itemView.findViewById(R.id.textCategory);
            textAccount = itemView.findViewById(R.id.textAccount);
            textDescription = itemView.findViewById(R.id.textDescription);
        }

        @Override
        public void onClick(View v) {
        }
    }
}
