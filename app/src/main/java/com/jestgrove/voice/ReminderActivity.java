package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.jestgrove.voice.Adapter.AdapterReminderList;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.utils.Common;
import com.jestgrove.voice.utils.ReminderReceiver;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ReminderActivity extends AppCompatActivity {
    JSONObject jarray_api_data;
    EditText reminderTitle, reminderContent, tvDate, tvTime;
    Button btnSetReminder, btnPickDate, btnPickTime;
    Calendar calendar;
    RecyclerView rcv_reminder_list;
    AdapterReminderList adapterReminderList;
    ImageView img_back;
    // You can use any unique integer
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads;
    RelativeLayout bottomNative1;
    LoadAd loadGoogleAds = new LoadAd();

    @Override
    protected void onResume() {
        super.onResume();
        getReminderList();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_reminder);
        ads = new SlotsAdmob();
        img_back = findViewById(R.id.img_back);
        reminderTitle = findViewById(R.id.reminderTitle);
        reminderContent = findViewById(R.id.reminderContent);
        tvDate = findViewById(R.id.tvDate);
        tvTime = findViewById(R.id.tvTime);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnPickTime = findViewById(R.id.btnPickTime);
        btnSetReminder = findViewById(R.id.btnSetReminder);
        rcv_reminder_list = findViewById(R.id.rcv_reminder_list);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);

        tvDate.setFocusable(false);
        tvDate.setClickable(false);
        tvTime.setFocusable(false);
        tvTime.setClickable(false);
        if (Common.noads == 1) {
            ads.bannerNativeAds(ReminderActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        calendar = Calendar.getInstance();
        getReminderList();

        img_back.setOnClickListener(v -> finish());
        // Pick Date
        btnPickDate.setOnClickListener(v -> {
            hideKeyboard();
            @SuppressLint("SetTextI18n") DatePickerDialog datePickerDialog = new DatePickerDialog(ReminderActivity.this, (view, year, month, dayOfMonth) -> {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, month);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                tvDate.setText(year + "/" + (month + 1) + "/" + dayOfMonth);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
            datePickerDialog.show();
        });
        // Pick Date
        tvDate.setOnClickListener(v -> {
            hideKeyboard();
            @SuppressLint("SetTextI18n") DatePickerDialog datePickerDialog = new DatePickerDialog(ReminderActivity.this, (view, year, month, dayOfMonth) -> {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, month);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                tvDate.setText(year + "/" + (month + 1) + "/" + dayOfMonth);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
            datePickerDialog.show();
        });
        // Pick Time
        btnPickTime.setOnClickListener(v -> {
            hideKeyboard();
            @SuppressLint("SetTextI18n") TimePickerDialog timePickerDialog = new TimePickerDialog(ReminderActivity.this, (view, hourOfDay, minute) -> {
                calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                calendar.set(Calendar.MINUTE, minute);
                tvTime.setText(hourOfDay + ":" + minute);
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true);
            timePickerDialog.show();
        });
        // Pick Time
        tvTime.setOnClickListener(v -> {
            hideKeyboard();
            @SuppressLint("SetTextI18n") TimePickerDialog timePickerDialog = new TimePickerDialog(ReminderActivity.this, (view, hourOfDay, minute) -> {
                calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                calendar.set(Calendar.MINUTE, minute);
                tvTime.setText(hourOfDay + ":" + minute);
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true);
            timePickerDialog.show();
        });

        // Set Reminder
        btnSetReminder.setOnClickListener(v -> reminderEligible());
    }

    private void reminderEligible() {
        String title = reminderTitle.getText().toString();
        String content = reminderContent.getText().toString();
        String Date = tvDate.getText().toString();
        String Time = tvTime.getText().toString();

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Please enter title and content", Toast.LENGTH_SHORT).show();
            return;
        }
        if (Date.isEmpty() || Time.isEmpty()) {
            Toast.makeText(this, "Please Select Date and Time", Toast.LENGTH_SHORT).show();
            return;
        }
        if (Common.noads == 0) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) { // Android 12
                addReminder(title, content, Date, Time);
            } else {
                // For Android versions below 12, you can set the reminder directly
                addReminder(title, content, Date, Time);
            }
        } else {
            loadGoogleAds.showInd(ReminderActivity.this, () -> {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) { // Android 12
                    addReminder(title, content, Date, Time);
                } else {
                    // For Android versions below 12, you can set the reminder directly
                    addReminder(title, content, Date, Time);
                }
            });
        }

    }

    private void setReminder(String title, String content) {
        hideKeyboard();
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(this, ReminderReceiver.class);
        intent.putExtra("title", title);
        intent.putExtra("content", content);
        intent.putExtra("reminderId", Common.REMINDER_ID);

        // Create a unique PendingIntent for each reminder
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, Common.REMINDER_ID, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);

        reminderTitle.setText("");
        reminderContent.setText("");
        tvDate.setText("");
        tvTime.setText("");
    }

    private void getReminderList() {
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest request = new StringRequest(Request.Method.GET, BASE_URL + "reminder", response -> {
            try {
                JSONObject jsonResponse = new JSONObject(response);
                String success = jsonResponse.getString("success");
                if (success.equals("true")) {
                    JSONArray jarray_api_data = jsonResponse.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    rcv_reminder_list.setLayoutManager(new LinearLayoutManager(ReminderActivity.this));
                    rcv_reminder_list.setHasFixedSize(true);
                    adapterReminderList = new AdapterReminderList(ReminderActivity.this, jarray_api_data);
                    rcv_reminder_list.setAdapter(adapterReminderList);
                } else {
                    Toast.makeText(ReminderActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, Throwable::printStackTrace) {
            // Add the Authorization header
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        queue.add(request);
    }

    private void addReminder(String title, String content, String Date, String Time) {
        JSONObject reminderData = new JSONObject();
        try {
            reminderData.put("title", title);
            reminderData.put("description", content);
            reminderData.put("reminder_date", Date);
            reminderData.put("reminder_time", Time);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "reminder", reminderData, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    jarray_api_data = response.getJSONObject("data");
                    Common.REMINDER_ID = jarray_api_data.getInt("reminder_id");
                    getReminderList();
                    setReminder(title, content);
                } else {
                    Toast.makeText(ReminderActivity.this, "Something Went Wrong" + response, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(ReminderActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
        }) {
            // Add the Authorization header
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        // Add the request to the Volley request queue
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(jsonObjectRequest);
    }

    // Method to hide the keyboard
    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}