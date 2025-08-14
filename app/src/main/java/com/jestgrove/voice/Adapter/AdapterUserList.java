package com.jestgrove.voice.Adapter;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.R;
import com.jestgrove.voice.SubuserActivity;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AdapterUserList extends RecyclerView.Adapter<AdapterUserList.ViewHolder> {

    Activity activity;
    JSONArray arrayList;

    public AdapterUserList(Activity activity, JSONArray arrayList) {
        this.activity = activity;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public AdapterUserList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.user_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterUserList.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            int user_id = jsonObject.getInt("user_id");
            String userName = jsonObject.getString("name");
            String UserEmail = jsonObject.getString("email");
            holder.userName.setText(userName);
            holder.userEmail.setText(UserEmail);
            holder.user_delete.setOnClickListener(v -> {
                String url = BASE_URL + "user/delete/" + user_id;
                AlertDeleteUser(url);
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
        TextView userName;
        TextView userEmail;
        ImageView user_delete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            userName = itemView.findViewById(R.id.user_name);
            userEmail = itemView.findViewById(R.id.user_email);
            user_delete = itemView.findViewById(R.id.user_delete);
        }
    }

    @SuppressLint("SetTextI18n")
    private void AlertDeleteUser(String url) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.custum_diolog_alert);

        TextView set_diolog_massage = dialog.findViewById(R.id.set_massage);
        LinearLayout positive_btn = dialog.findViewById(R.id.positive_btn);
        LinearLayout nagative_btn = dialog.findViewById(R.id.nagative_btn);
        LottieAnimationView alert_dialogue_animation_view = dialog.findViewById(R.id.alert_dialogue_animation_view);
        TextView txt_positive = dialog.findViewById(R.id.txt_positive);
        TextView txt_negative = dialog.findViewById(R.id.txt_negative);
        alert_dialogue_animation_view.setAnimation(R.raw.alert_warning);
        set_diolog_massage.setText("Delete User !");
//        positive_btn.setVisibility(View.GONE);
        txt_positive.setText("Yes");
        txt_negative.setText("No");

        positive_btn.setOnClickListener(v -> {
            deleteUser(url);
            dialog.dismiss();
        });
        nagative_btn.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.alertDia_custum;
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCancelable(true);
    }

    private void deleteUser(String url) {
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, url, null, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    Intent intent = new Intent(activity, SubuserActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    activity.startActivity(intent);
                    Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
                Toast.makeText(activity, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(activity, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
        }) {
            // Add Authorization header
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        // Add the request to the Volley request queue
        RequestQueue requestQueue = Volley.newRequestQueue(activity);
        requestQueue.add(jsonObjectRequest);
    }
}