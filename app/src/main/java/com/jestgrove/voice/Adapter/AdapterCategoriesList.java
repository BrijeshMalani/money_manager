package com.jestgrove.voice.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AdapterCategoriesList extends RecyclerView.Adapter<AdapterCategoriesList.ViewHolder> {

    Activity activity;
    private final JSONArray arrayList;
    EditText edt_category;

    public AdapterCategoriesList(Activity activity, JSONArray arrayList, EditText edt_category) {
        this.activity = activity;
        this.arrayList = arrayList;
        this.edt_category = edt_category;
    }

    @NonNull
    @Override
    public AdapterCategoriesList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.category_list_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterCategoriesList.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            String category_name = jsonObject.getString("category_name");
            int category_id = jsonObject.getInt("category_id");
            holder.txt_name.setText(category_name);

            holder.txt_name.setOnClickListener(v -> {
                Common.CATEGORY = category_id;
                edt_category.setText(category_name);
//                    Toast.makeText(activity, "" + category_name, Toast.LENGTH_SHORT).show();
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
        TextView txt_name;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txt_name = itemView.findViewById(R.id.txt_name);
        }
    }
}
