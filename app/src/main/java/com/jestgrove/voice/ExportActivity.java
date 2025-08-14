package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ExportActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(ExportActivity.this);
    EditText edt_date_picker, edt_date_picker2;
    TextView btn_export_excel;
    Calendar calendar;
    String date, date2;
    ImageView img_back;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Objects.requireNonNull(getSupportActionBar()).hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_export);
        calendar = Calendar.getInstance();
        img_back = findViewById(R.id.img_back);
        edt_date_picker = findViewById(R.id.edt_date_picker);
        edt_date_picker2 = findViewById(R.id.edt_date_picker2);
        btn_export_excel = findViewById(R.id.btn_export_excel);

        edt_date_picker.setFocusable(false);
        edt_date_picker2.setFocusable(false);

        img_back.setOnClickListener(v -> finish());

        edt_date_picker.setOnClickListener(v -> pickDateTime());

        edt_date_picker2.setOnClickListener(v -> pickDateTime2());

        btn_export_excel.setOnClickListener(v -> {
            if (date.equals("") || (date2.equals(""))) {
                Toast.makeText(ExportActivity.this, "Select Time Period", Toast.LENGTH_SHORT).show();
            } else {
                exportExcelApi();
            }
        });
    }

    private void pickDateTime() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(ExportActivity.this, (view, year, monthOfYear, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, monthOfYear);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            // Format the date and time
            Date currentDate = calendar.getTime();
            @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");  //"dd/MM/yyyy HH:mm:ss"
            date = dateFormat.format(currentDate);
            edt_date_picker.setText(date);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void pickDateTime2() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(ExportActivity.this, (view, year, monthOfYear, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, monthOfYear);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            // Format the date and time
            Date currentDate = calendar.getTime();
            @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");  //"dd/MM/yyyy HH:mm:ss"
            date2 = dateFormat.format(currentDate);
            edt_date_picker2.setText(date2);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void exportExcelApi() {
        String url = BASE_URL + "report/export";
        JSONObject exportData = new JSONObject();
        try {
            exportData.put("start_date", date);
            exportData.put("end_date", date2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, exportData, response -> {
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    String downloadurl = response.getString("downloadurl");
                    openInChrome(ExportActivity.this, downloadurl);
                } else {
                    Toast.makeText(ExportActivity.this, "Something Went Wrong", Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
        }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + Common.TOKEN);
                return headers;
            }
        };
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(jsonObjectRequest);
    }

    public static void openInChrome(Context context, String url) {
        try {
            // Create an Intent to open the URL
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            // Ensure there's an app that can handle the intent
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            } else {
                Toast.makeText(context, "No browser found to open this link.", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "Error opening link: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}