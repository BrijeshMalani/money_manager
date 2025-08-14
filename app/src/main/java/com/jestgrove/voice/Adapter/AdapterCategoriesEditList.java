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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.CategoryAddActivity;
import com.jestgrove.voice.CategoryEditActivity;
import com.jestgrove.voice.R;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class AdapterCategoriesEditList extends RecyclerView.Adapter<AdapterCategoriesEditList.ViewHolder> {
    Activity activity;
    private final JSONArray arrayList;
    int tran_type;

    public AdapterCategoriesEditList(Activity activity, JSONArray arrayList, int tran_type) {
        this.activity = activity;
        this.arrayList = arrayList;
        this.tran_type = tran_type;
    }

    private static void onErrorResponse(VolleyError error) {
        // Handle the error here
//                Toast.makeText(activity, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
    }

    @NonNull
    @Override
    public AdapterCategoriesEditList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.category_edit_list_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterCategoriesEditList.ViewHolder holder, int position) {
        // Get the current item
        try {
            JSONObject jsonObject = (JSONObject) arrayList.get(position);
            String category_name = jsonObject.getString("category_name");
            int category_id = jsonObject.getInt("category_id");
            holder.txt_name.setText(category_name);

            holder.img_category.setOnClickListener(v -> {
                Intent intent = new Intent(activity, CategoryAddActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                intent.putExtra("categoryaction", activity.getString(R.string.edit_category));
                intent.putExtra("category_id", category_id);
                intent.putExtra("category_name", category_name);
                intent.putExtra("tran_type", tran_type);
                activity.startActivity(intent);
                Toast.makeText(activity, "edit category", Toast.LENGTH_SHORT).show();
            });

            holder.img_delete.setOnClickListener(v -> AlertDeleteDialogue(category_id));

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
        LinearLayout img_category;
        ImageView img_delete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txt_name = itemView.findViewById(R.id.txt_name);
            img_category = itemView.findViewById(R.id.img_category);
            img_delete = itemView.findViewById(R.id.img_delete);
        }
    }

    private void AlertDeleteDialogue(int category_id) {
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.custum_diolog_alert);

        TextView set_diolog_massage = dialog.findViewById(R.id.set_massage);
        LinearLayout positive_btn = dialog.findViewById(R.id.positive_btn);
        LinearLayout nagative_btn = dialog.findViewById(R.id.nagative_btn);
        LottieAnimationView alert_dialogue_animation_view = dialog.findViewById(R.id.alert_dialogue_animation_view);
        TextView txt_negative = dialog.findViewById(R.id.txt_negative);
        alert_dialogue_animation_view.setAnimation(R.raw.alert_warning);
        set_diolog_massage.setText(R.string.alert_delete_category);
        positive_btn.setVisibility(View.GONE);
        txt_negative.setText(R.string.alert_dialogue_ok);

        String url = BASE_URL + "category/" + category_id;

        positive_btn.setOnClickListener(v -> dialog.dismiss());
        nagative_btn.setOnClickListener(v -> {
            deleteCategory(url);
            dialog.dismiss();
        });
        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.alertDia_custum;
        dialog.getWindow().setGravity(Gravity.CENTER);
        dialog.setCancelable(true);
    }

    private void deleteCategory(String url) {
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, url, null, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    Intent intent = new Intent(activity, CategoryEditActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    activity.startActivity(intent);
                    Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, AdapterCategoriesEditList::onErrorResponse) {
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