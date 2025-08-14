package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.utils.Check_Internet;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

public class ForgotPasswordActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(ForgotPasswordActivity.this);
    private EditText emailInput;
    private Button resetPasswordButton;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_forgot_password);
        emailInput = findViewById(R.id.emailInput);
        resetPasswordButton = findViewById(R.id.resetPasswordButton);

        resetPasswordButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString();
            // Handle login logic here (e.g., authentication)
            if (email.isEmpty()) {
                Toast.makeText(ForgotPasswordActivity.this, "Please enter both email and password", Toast.LENGTH_SHORT).show();
            } else {
                resetPasswordButton.setVisibility(View.GONE);
                forgot(email);
            }
        });
    }

    public void forgot(String email) {
        RequestQueue queue = Volley.newRequestQueue(this);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("email", email);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, BASE_URL + "auth/forgot-password", jsonObject, response -> {
            // Handle API response
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    Toast.makeText(ForgotPasswordActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    resetPasswordButton.setVisibility(View.VISIBLE);
                    Toast.makeText(ForgotPasswordActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                resetPasswordButton.setVisibility(View.VISIBLE);
                Toast.makeText(ForgotPasswordActivity.this, "Forgot Failed, Try Again Later", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }, error -> {
            // Handle API error
            resetPasswordButton.setVisibility(View.VISIBLE);
            Toast.makeText(ForgotPasswordActivity.this, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            Log.e("API Error", error.getMessage());
        });
        queue.add(request);
    }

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