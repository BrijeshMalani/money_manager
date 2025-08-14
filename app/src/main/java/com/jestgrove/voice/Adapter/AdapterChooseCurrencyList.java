package com.jestgrove.voice.Adapter;

import static android.content.Context.MODE_PRIVATE;
import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.HomeActivity;
import com.jestgrove.voice.R;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.utils.Common;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class AdapterChooseCurrencyList extends RecyclerView.Adapter<AdapterChooseCurrencyList.ViewHolder> {
    Activity activity;
    List<String> countryName;
    List<String> countrySymbol;
    TextView Name;
    TextView Symbol;
    TextView next;
    FrameLayout unifiedNative;
    ShimmerFrameLayout shimmer_view_container;
    SlotsAdmob ads;
    Drawable selectedDrawable;
    Drawable defaultDrawable;
    // Store the currently selected position
    private int selectedPosition = -1;
    public static JSONObject jarray_api_data;
    String androidId;
    LoadAd loadGoogleAds = new LoadAd();

    public AdapterChooseCurrencyList(Activity activity, List<String> countryName, List<String> countrySymbol, TextView Name, TextView Symbol, TextView next, FrameLayout unifiedNative, ShimmerFrameLayout shimmer_view_container, String androidId) {
        this.activity = activity;
        this.countryName = countryName;
        this.countrySymbol = countrySymbol;
        this.Name = Name;
        this.Symbol = Symbol;
        this.next = next;
        this.unifiedNative = unifiedNative;
        this.shimmer_view_container = shimmer_view_container;
        this.selectedDrawable = ContextCompat.getDrawable(activity, R.drawable.rounded_corners_red);
        this.defaultDrawable = ContextCompat.getDrawable(activity, R.drawable.rounded_corners_night); // Create a default drawable
        this.androidId = androidId; // Create a default drawable
    }

    @NonNull
    @Override
    public AdapterChooseCurrencyList.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View rowItem = LayoutInflater.from(parent.getContext()).inflate(R.layout.choose__currency_list_item, parent, false);
        return new ViewHolder(rowItem);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterChooseCurrencyList.ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        String cname = countryName.get(position);
        String csymbol = countrySymbol.get(position);
        holder.countryName.setText(cname);
        //holder.countrySymbol.setText(csymbol);
        // Update the background based on the selected position
        if (position == selectedPosition) {
            holder.countries.setBackground(selectedDrawable);
            holder.dot.setVisibility(View.VISIBLE);
        } else {
            holder.countries.setBackground(defaultDrawable);
            holder.dot.setVisibility(View.GONE);
        }
        holder.countries.setOnClickListener(v -> {
            // Update the selected position
            int previousPosition = selectedPosition;
            selectedPosition = position;
            // Notify changes to update the views
            notifyItemChanged(previousPosition); // Reset the old selection
            notifyItemChanged(selectedPosition); // Highlight the new selection
            // Update the text fields
            Name.setText(cname);
            Symbol.setText(csymbol);
            Common.currency = csymbol;

            // Load the ad
            if (Common.noads != 0) {
                ads = new SlotsAdmob();
                ads.loadNativeAd(activity, unifiedNative, shimmer_view_container);
            }
        });
        next.setOnClickListener(v -> {
            // Load the ad here
            if (Common.noads == 0) {
                SharedPreferences sharedPreferences = activity.getSharedPreferences("CURRENCY", MODE_PRIVATE);
                SharedPreferences.Editor myEdit = sharedPreferences.edit();
                myEdit.putString("CurrencySymbol", Common.currency);
                myEdit.apply();

                SharedPreferences sh = activity.getSharedPreferences("CURRENCY", MODE_PRIVATE);
                Common.currency = sh.getString("CurrencySymbol", "$");
                login(androidId);
            } else {
                loadGoogleAds.showInd(activity, () -> {
                    SharedPreferences sharedPreferences = activity.getSharedPreferences("CURRENCY", MODE_PRIVATE);
                    SharedPreferences.Editor myEdit = sharedPreferences.edit();
                    myEdit.putString("CurrencySymbol", Common.currency);
                    myEdit.apply();

                    SharedPreferences sh = activity.getSharedPreferences("CURRENCY", MODE_PRIVATE);
                    Common.currency = sh.getString("CurrencySymbol", "$");
                    login(androidId);
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return countryName.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout countries;
        TextView countryName, countrySymbol;
        LinearLayout dot;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            countries = itemView.findViewById(R.id.countries);
            countryName = itemView.findViewById(R.id.countryName);
            countrySymbol = itemView.findViewById(R.id.countrySymbol);
            dot = itemView.findViewById(R.id.dot);
        }
    }

    public void login(String androidId) {
        LoadAd.LoadLogin(activity);
        RequestQueue queue = Volley.newRequestQueue(activity);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("device_id", androidId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, BASE_URL + "auth/login", jsonObject, response -> {
            // Handle API response
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    LoadAd.LoadLoginhideinterDialog();
                    jarray_api_data = response.getJSONObject("data");
                    String token = jarray_api_data.getString("token");
                    Common.USER_TYPE = jarray_api_data.getInt("user_type");
                    Log.d("API Response", "Success: " + success + ", Message: " + message + ", Token: " + token);
                    SharedPreferences.Editor editor = activity.getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE).edit();
                    editor.putString("LOGIN_EMAIL", androidId);
                    editor.putString("LOGIN_TOKEN", token);
                    editor.putInt("USER_TYPE", Common.USER_TYPE);
                    Common.TOKEN = token;
                    Common.AndroidId = androidId;
                    editor.apply();
//                        Toast.makeText(activity, "" + message, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(activity, HomeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    activity.startActivity(intent);
                    activity.finishAffinity();
                } else {
                    //loginButton.setVisibility(View.VISIBLE);
                    LoadAd.LoadLoginhideinterDialog();
                    Toast.makeText(activity, "" + message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                Toast.makeText(activity, "Login Failed, Try Again Later", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }, error -> {
            Toast.makeText(activity, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            Log.e("API Error", error.getMessage());
        });
        queue.add(request);
    }
}