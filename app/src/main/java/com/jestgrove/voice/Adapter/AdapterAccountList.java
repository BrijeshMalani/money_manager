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

import java.util.Objects;

public class AdapterAccountList extends RecyclerView.Adapter<AdapterAccountList.ViewHolder> {

    Activity activity;
    private final JSONArray arrayList;
    EditText edt_account;
    EditText edt_to_account;
    String accounttype;

    public AdapterAccountList(Activity activity, JSONArray arrayList, EditText edt_account, EditText edt_to_account, String accounttype) {
        this.activity = activity;
        this.arrayList = arrayList;
        this.edt_account = edt_account;
        this.edt_to_account = edt_to_account;
        this.accounttype = accounttype;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.account_list_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            String payment_name = jsonObject.getString("payment_name");
            int payment_id = jsonObject.getInt("payment_id");
            holder.txt_name.setText(payment_name);

            holder.txt_name.setOnClickListener(v -> {
                if (Objects.equals(accounttype, "from")) {
                    Common.ACCOUNT = payment_id;
                    edt_account.setText(payment_name);
                } else if (Objects.equals(accounttype, "to")) {
                    Common.ToACCOUNT = payment_id;
                    edt_to_account.setText(payment_name);
                }
//                    Toast.makeText(activity, "" + payment_name, Toast.LENGTH_SHORT).show();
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
