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
import com.jestgrove.voice.AddNoteActivity;
import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AdapterNoteList extends RecyclerView.Adapter<AdapterNoteList.ViewHolder> {
    Activity activity;
    JSONArray jsonArray;

    public AdapterNoteList(Activity activity, JSONArray jsonArray) {
        this.activity = activity;
        this.jsonArray = jsonArray;
    }

    @NonNull
    @Override
    public AdapterNoteList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.note_list_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterNoteList.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) jsonArray.get(position);
            int note_id = jsonObject.getInt("note_id");
            String title = jsonObject.getString("title");
            String description = jsonObject.getString("description");
            String note_date = jsonObject.getString("note_date");
            String note_time = jsonObject.getString("note_time");

            holder.txt_title.setText(title);
            holder.txt_description.setText(description);
            holder.txt_date.setText(note_date);
            holder.txt_time.setText(note_time);
            if (Common.USER_TYPE != 1) {
                holder.note_layout.setOnClickListener(v -> {
                    Intent intent = new Intent(activity, AddNoteActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    intent.putExtra("type", "update");
                    intent.putExtra("note_id", note_id);
                    intent.putExtra("title", title);
                    intent.putExtra("description", description);
                    intent.putExtra("note_date", note_date);
                    intent.putExtra("note_time", note_time);
                    activity.startActivity(intent);
                });
                holder.note_layout.setOnLongClickListener(v -> {
                    String url = BASE_URL + "note/" + note_id;
                    AlertDeleteNote(url);
                    return false;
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

    public static class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout note_layout;
        TextView txt_date;
        TextView txt_time;
        TextView txt_title;
        TextView txt_description;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            note_layout = itemView.findViewById(R.id.note_layout);
            txt_date = itemView.findViewById(R.id.txt_date);
            txt_time = itemView.findViewById(R.id.txt_time);
            txt_title = itemView.findViewById(R.id.txt_title);
            txt_description = itemView.findViewById(R.id.txt_description);
        }
    }

    @SuppressLint("SetTextI18n")
    private void AlertDeleteNote(String url) {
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
        set_diolog_massage.setText(R.string.delete + " " + R.string.note);
//        positive_btn.setVisibility(View.GONE);
        txt_positive.setText(R.string.alert_dialogue_yes);
        txt_negative.setText(R.string.alert_dialogue_no);

        positive_btn.setOnClickListener(v -> {
            deleteNote(url);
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

    private void deleteNote(String url) {
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, url, null, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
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
