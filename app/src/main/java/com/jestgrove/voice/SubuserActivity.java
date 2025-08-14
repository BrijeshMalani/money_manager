package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.MotionEvent;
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
import com.jestgrove.voice.Adapter.AdapterUserList;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class SubuserActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(SubuserActivity.this);
    private boolean isPasswordVisible = false;
    RecyclerView rcv_user_list;
    EditText nameInput;
    EditText emailInput;
    EditText passwordInput;
    ImageView img_back, show;
    Button loginButton;
    AdapterUserList adapterUserList;
    ShimmerFrameLayout shimmer_view_container;
    FrameLayout unifiedNative;
    SlotsAdmob ads;
    RelativeLayout bottomNative1;

    @Override
    protected void onResume() {
        super.onResume();
        check_internet.check_internet();
        getUserList();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_subuser);
        img_back = findViewById(R.id.img_back);
        rcv_user_list = findViewById(R.id.rcv_user_list);
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        show = findViewById(R.id.show);
        loginButton = findViewById(R.id.loginButton);
        shimmer_view_container = findViewById(R.id.shimmer_view_container);
        unifiedNative = findViewById(R.id.unifiedNative);
        bottomNative1 = findViewById(R.id.bottomNative1);
        ads = new SlotsAdmob();
        if (Common.noads == 1) {
            ads.loadNativeAd(SubuserActivity.this, unifiedNative, shimmer_view_container);
        }
        if (Common.noads == 0) {
            bottomNative1.setVisibility(View.GONE);
        } else {
            bottomNative1.setVisibility(View.VISIBLE);
        }
        img_back.setOnClickListener(v -> finish());
        show.setOnClickListener(v -> togglePasswordVisibility());
        loginButton.setOnClickListener(v -> userEligible());
    }

    private void userEligible() {
        String name = nameInput.getText().toString();
        String email = emailInput.getText().toString();
        String password = passwordInput.getText().toString();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter name, email and password", Toast.LENGTH_SHORT).show();
            return;
        }
        addUser(name, email, password);
    }

    private void getUserList() {
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest request = new StringRequest(Request.Method.GET, BASE_URL + "user", response -> {
            try {
                JSONObject jsonResponse = new JSONObject(response);
                String success = jsonResponse.getString("success");
                if (success.equals("true")) {
                    JSONArray jarray_api_data = jsonResponse.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    rcv_user_list.setLayoutManager(new LinearLayoutManager(SubuserActivity.this));
                    rcv_user_list.setHasFixedSize(true);
                    adapterUserList = new AdapterUserList(SubuserActivity.this, jarray_api_data);
                    rcv_user_list.setAdapter(adapterUserList);
                } else {
                    Toast.makeText(SubuserActivity.this, "Something went wrong !", Toast.LENGTH_SHORT).show();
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

    private void addUser(String name, String email, String password) {
        JSONObject userData = new JSONObject();
        try {
            userData.put("name", name);
            userData.put("email", email);
            userData.put("password", password);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "user/create", userData, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    nameInput.setText("");
                    emailInput.setText("");
                    passwordInput.setText("");
                    getUserList();
                } else {
                    Toast.makeText(SubuserActivity.this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(SubuserActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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

    @SuppressLint("UseCompatLoadingForDrawables")
    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            // Hide password
            passwordInput.setTransformationMethod(PasswordTransformationMethod.getInstance());
            show.setImageDrawable(getDrawable(R.drawable.ic_eye_closed));
            isPasswordVisible = false;
        } else {
            // Show password
            passwordInput.setTransformationMethod(null);
            show.setImageDrawable(getDrawable(R.drawable.ic_eye));
            isPasswordVisible = true;
        }
        // Move the cursor to the end of the text
        passwordInput.setSelection(passwordInput.getText().length());
    }

    // Method to hide the keyboard
    public void hideKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) getSystemService(Activity.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            View view = getCurrentFocus();
            if (view instanceof EditText) {
                Rect outRect = new Rect();
                view.getGlobalVisibleRect(outRect);
                if (!outRect.contains((int) event.getRawX(), (int) event.getRawY())) {
                    view.clearFocus();
                    hideKeyboard(view);
                }
            }
        }
        return super.dispatchTouchEvent(event);
    }
}