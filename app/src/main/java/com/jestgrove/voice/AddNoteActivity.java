package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.ads.Adclick;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class AddNoteActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(AddNoteActivity.this);
    ImageView img_back, img_delete;
    private EditText etDate, etTime;
    Calendar calendar;
    ImageView btnSaveNote;
    EditText note_tite, note_description;
    String url;
    int note_id;
    LoadAd loadGoogleAds = new LoadAd();

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_add_note);

        img_back = findViewById(R.id.img_back);
        img_delete = findViewById(R.id.img_delete);
        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        calendar = Calendar.getInstance();
        btnSaveNote = findViewById(R.id.btnSaveNote);
        note_tite = findViewById(R.id.note_tite);
        note_description = findViewById(R.id.note_description);

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        String type = getIntent().getStringExtra("type");
        if (type.equals("update")) {
            note_id = getIntent().getIntExtra("note_id", 0);
            String title = getIntent().getStringExtra("title");
            String description = getIntent().getStringExtra("description");
            String note_date = getIntent().getStringExtra("note_date");
            String note_time = getIntent().getStringExtra("note_time");
            note_tite.setText(title);
            note_description.setText(description);
            etDate.setText(note_date);
            etTime.setText(note_time);
            img_delete.setVisibility(View.VISIBLE);
            url = BASE_URL + "note/" + note_id;
        }
        if (type.equals("add")) {
            img_delete.setVisibility(View.GONE);
            // Set current date
            int currentYear = calendar.get(Calendar.YEAR);
            int currentMonth = calendar.get(Calendar.MONTH) + 1; // Month is 0-indexed
            int currentDay = calendar.get(Calendar.DAY_OF_MONTH);
            etDate.setText(currentDay + "/" + currentMonth + "/" + currentYear);

            // Set current time
            int currentHour = calendar.get(Calendar.HOUR_OF_DAY); // Use HOUR for 12-hour format
            int currentMinute = calendar.get(Calendar.MINUTE);
            etTime.setText(currentHour + ":" + String.format("%02d", currentMinute));
            url = BASE_URL + "note";
        }

        img_back.setOnClickListener(v -> noteEligible());

        btnSaveNote.setOnClickListener(v -> saveNoteEligible());

        // Handle Date Picker
        etDate.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(AddNoteActivity.this, (view, selectedYear, selectedMonth, selectedDay) -> {
                selectedMonth += 1; // Month is 0-indexed, so add 1
                etDate.setText(selectedDay + "/" + selectedMonth + "/" + selectedYear);
            }, year, month, day);
            datePickerDialog.show();
        });

        // Handle Time Picker
        etTime.setOnClickListener(v -> {
            TimePickerDialog timePickerDialog = new TimePickerDialog(AddNoteActivity.this, (view, selectedHour, selectedMinute) -> etTime.setText(selectedHour + ":" + String.format("%02d", selectedMinute)), hour, minute, true); // true for 24-hour format, false for AM/PM
            timePickerDialog.show();
        });

        img_delete.setOnClickListener(v -> {
            String url = BASE_URL + "note/" + note_id;
            AlertDeleteNote(url);
        });
    }

    private void noteEligible() {
        String title = note_tite.getText().toString();
        String content = note_description.getText().toString();
        String Date = etDate.getText().toString();
        String Time = etTime.getText().toString();

        if (title.isEmpty() && content.isEmpty()) {
            finish();
            return;
        }
        if (Date.isEmpty() || Time.isEmpty()) {
            Toast.makeText(this, "Please Select Date and Time", Toast.LENGTH_SHORT).show();
            return;
        }
        AlertSaveNote(title, content, Date, Time);
    }

    private void saveNoteEligible() {
        String title = note_tite.getText().toString();
        String content = note_description.getText().toString();
        String Date = etDate.getText().toString();
        String Time = etTime.getText().toString();

        if (title.isEmpty() && content.isEmpty()) {
            finish();
            return;
        }
        if (Date.isEmpty() || Time.isEmpty()) {
            Toast.makeText(this, "Please Select Date and Time", Toast.LENGTH_SHORT).show();
            return;
        }
        if (Common.noads == 0) {
            addNote(title, content, Date, Time);
        } else {
            loadGoogleAds.showInd(AddNoteActivity.this, () -> {
                addNote(title, content, Date, Time);
            });
        }
    }

    private void addNote(String title, String content, String Date, String Time) {
        hideKeyboard();
        JSONObject noteData = new JSONObject();
        try {
            noteData.put("title", title);
            noteData.put("description", content);
            noteData.put("note_date", Date);
            noteData.put("note_time", Time);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, noteData, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    finish();
                } else {
                    Toast.makeText(AddNoteActivity.this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(AddNoteActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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

    @SuppressLint("SetTextI18n")
    private void AlertDeleteNote(String url) {
        final Dialog dialog = new Dialog(AddNoteActivity.this);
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

    @SuppressLint("SetTextI18n")
    private void AlertSaveNote(String title, String content, String Date, String Time) {
        final Dialog dialog = new Dialog(AddNoteActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.custum_diolog_alert);

        TextView set_diolog_massage = dialog.findViewById(R.id.set_massage);
        LinearLayout positive_btn = dialog.findViewById(R.id.positive_btn);
        LinearLayout nagative_btn = dialog.findViewById(R.id.nagative_btn);
        LottieAnimationView alert_dialogue_animation_view = dialog.findViewById(R.id.alert_dialogue_animation_view);
        TextView txt_positive = dialog.findViewById(R.id.txt_positive);
        TextView txt_negative = dialog.findViewById(R.id.txt_negative);
        alert_dialogue_animation_view.setAnimation(R.raw.loader_verify);
        set_diolog_massage.setText("Save note before exiting?");
//        positive_btn.setVisibility(View.GONE);
        txt_positive.setText("Yes");
        txt_negative.setText("No");

        positive_btn.setOnClickListener(v -> {
            addNote(title, content, Date, Time);
            dialog.dismiss();
        });
        nagative_btn.setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });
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
                    finish();
                    Toast.makeText(AddNoteActivity.this, message, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(AddNoteActivity.this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
                Toast.makeText(AddNoteActivity.this, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(AddNoteActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        noteEligible();
    }
}