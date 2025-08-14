package com.jestgrove.voice.Adapter;

import static com.jestgrove.voice.utils.Common.BASE_URL;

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
import com.jestgrove.voice.ReminderActivity;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AdapterReminderList extends RecyclerView.Adapter<AdapterReminderList.ViewHolder> {

    Activity activity;
    JSONArray arrayList;

    public AdapterReminderList(Activity activity, JSONArray arrayList) {
        this.activity = activity;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public AdapterReminderList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.reminder_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterReminderList.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            int reminder_id = jsonObject.getInt("reminder_id");
            String title = jsonObject.getString("title");
            String description = jsonObject.getString("description");
            String reminder_date = jsonObject.getString("reminder_date");
            String reminder_time = jsonObject.getString("reminder_time");
            holder.reminderTitle.setText(title);
            holder.reminderContent.setText(description);
            holder.reminderTime.setText(reminder_date);
            holder.reminderDate.setText(reminder_time);
            holder.itemLayout.setOnClickListener(v -> {
                String url = BASE_URL + "reminder/" + reminder_id;
                AlertDeleteReminder(url);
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
        LinearLayout itemLayout;
        TextView reminderTitle;
        TextView reminderContent;
        TextView reminderTime;
        TextView reminderDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            itemLayout = itemView.findViewById(R.id.itemLayout);
            reminderTitle = itemView.findViewById(R.id.reminderTitle);
            reminderContent = itemView.findViewById(R.id.reminderContent);
            reminderTime = itemView.findViewById(R.id.reminderTime);
            reminderDate = itemView.findViewById(R.id.reminderDate);
        }
    }

    private void AlertDeleteReminder(String url) {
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
        set_diolog_massage.setText(R.string.delete_reminder);
//        positive_btn.setVisibility(View.GONE);
        txt_positive.setText(R.string.alert_dialogue_yes);
        txt_negative.setText(R.string.alert_dialogue_no);

        positive_btn.setOnClickListener(v -> {
            deleteReminder(url);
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

    private void deleteReminder(String url) {
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, url, null, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    Intent intent = new Intent(activity, ReminderActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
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
