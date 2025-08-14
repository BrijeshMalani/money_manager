package com.jestgrove.voice.Adapter;

import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.HomeActivity;
import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Common;

import java.util.List;

public class AdapterCurrencyList extends RecyclerView.Adapter<AdapterCurrencyList.ViewHolder> {
    Activity activity;
    List<String> countryName;
    List<String> countrySymbol;
    Drawable selectedDrawable;
    Drawable defaultDrawable;
    // Store the currently selected position
    private int selectedPosition = -1;

    public AdapterCurrencyList(Activity activity1, List<String> countryName, List<String> countrySymbol) {
        this.activity = activity1;
        this.countryName = countryName;
        this.countrySymbol = countrySymbol;
        this.selectedDrawable = ContextCompat.getDrawable(activity, R.drawable.rounded_corners_red);
        this.defaultDrawable = ContextCompat.getDrawable(activity, R.drawable.rounded_corners_night); // Create a default drawable
    }

    @NonNull
    @Override
    public AdapterCurrencyList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.currency_list_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterCurrencyList.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        String cname = countryName.get(position);
        String csymbol = countrySymbol.get(position);
        holder.countryName.setText(cname);
        //holder.countrySymbol.setText(csymbol);
        if (position == selectedPosition) {
            holder.countries.setBackground(selectedDrawable);
        } else {
            holder.countries.setBackground(defaultDrawable);
        }
        holder.countries.setOnClickListener(v -> {
            // Update the selected position
            int previousPosition = selectedPosition;
            selectedPosition = position;
            // Notify changes to update the views
            notifyItemChanged(previousPosition); // Reset the old selection
            notifyItemChanged(selectedPosition); // Highlight the new selection

            SharedPreferences sharedPreferences = activity.getSharedPreferences("CURRENCY", MODE_PRIVATE);
            SharedPreferences.Editor myEdit = sharedPreferences.edit();
            myEdit.putString("CurrencySymbol", csymbol);
            myEdit.apply();

            SharedPreferences sh = activity.getSharedPreferences("CURRENCY", MODE_PRIVATE);
            Common.currency = sh.getString("CurrencySymbol", "$");

            Intent intent = new Intent(activity, HomeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            activity.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return countryName.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout countries;
        TextView countryName, countrySymbol;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            countries = itemView.findViewById(R.id.countries);
            countryName = itemView.findViewById(R.id.countryName);
            countrySymbol = itemView.findViewById(R.id.countrySymbol);
        }
    }
}