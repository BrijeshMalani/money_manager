package com.jestgrove.voice;

import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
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

import java.util.Objects;

public class RegistrationActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(RegistrationActivity.this);
    private EditText nameInput, emailInput, edt_otp, passwordInput;
    ImageView show;
    private boolean isPasswordVisible = false;
    private Button send_otp;
    private Button verify_otp;
    LinearLayout form, show_password, show_otp;
    String name, email, otp, password;
    private TextView signIn;
    public static JSONObject jarray_api_data;
    SharedPreferences.Editor editor;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_registration);
        editor = getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE).edit();
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        edt_otp = findViewById(R.id.edt_otp);
        passwordInput = findViewById(R.id.passwordInput);
        show = findViewById(R.id.show);
        form = findViewById(R.id.form);
        show_password = findViewById(R.id.show_password);
        show_otp = findViewById(R.id.show_otp);
        send_otp = findViewById(R.id.send_otp);
        verify_otp = findViewById(R.id.verify_otp);
        Button registrationButton = findViewById(R.id.registrationButton);
        signIn = findViewById(R.id.signIn);
        show_otp.setVisibility(View.GONE);
        show_password.setVisibility(View.GONE);
        send_otp.setOnClickListener(v -> {
            name = nameInput.getText().toString().trim();
            email = emailInput.getText().toString().trim();

            // Handle login logic here (e.g., authentication)
            if (name.isEmpty() || email.isEmpty()) {
                Toast.makeText(RegistrationActivity.this, "Please enter name and email", Toast.LENGTH_SHORT).show();
            } else {
                // Authentication logic can be added here
                signIn.setEnabled(false);
                send_otp.setEnabled(false);
                nameInput.setEnabled(false);
                emailInput.setEnabled(false);
                sendotp(email);
            }
        });
        verify_otp.setOnClickListener(v -> {
            otp = edt_otp.getText().toString().trim();
            if (otp.isEmpty()) {
                Toast.makeText(RegistrationActivity.this, "Please enter otp", Toast.LENGTH_SHORT).show();
            } else {
                verifyotp();
            }
        });
        registrationButton.setOnClickListener(v -> {
            password = passwordInput.getText().toString().trim();
            if (password.isEmpty()) {
                Toast.makeText(RegistrationActivity.this, "Please enter password", Toast.LENGTH_SHORT).show();
            } else if (password.length() < 6) {
                Toast.makeText(RegistrationActivity.this, "password must at least 6 charactor", Toast.LENGTH_SHORT).show();
            } else {
                Registration(password);
            }
        });

        show.setOnClickListener(v -> togglePasswordVisibility());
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

    // Sign Up Click
    public void onSignInClick(View view) {
        startActivity(new Intent(RegistrationActivity.this, LoginActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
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

    public void sendotp(String email) {
        RequestQueue queue = Volley.newRequestQueue(this);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("email", email);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        @SuppressLint("UseCompatLoadingForDrawables") JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, BASE_URL + "auth/sendotp", jsonObject, response -> {
            // Handle API response
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    String verification_key = response.getString("verification_key");
                    Log.d("API Response", "Success: " + success + ", Message: " + message + ", Token: " + verification_key);
                    signIn.setEnabled(false);
                    send_otp.setEnabled(false);
                    nameInput.setEnabled(false);
                    emailInput.setEnabled(false);
                    editor.putString("LOGIN_EMAIL", email);
                    editor.putString("LOGIN_TOKEN", verification_key);
                    editor.apply();
                    Common.TOKEN = verification_key;
                    show_otp.setVisibility(View.VISIBLE);
                    form.setVisibility(View.GONE);
                    signIn.setVisibility(View.GONE);
                    send_otp.setBackground(getResources().getDrawable(R.drawable.rounded_background));
                } else {
                    signIn.setEnabled(true);
                    send_otp.setEnabled(true);
                    nameInput.setEnabled(true);
                    emailInput.setEnabled(true);
                    Toast.makeText(RegistrationActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                signIn.setEnabled(true);
                send_otp.setEnabled(true);
                nameInput.setEnabled(true);
                emailInput.setEnabled(true);
                Toast.makeText(RegistrationActivity.this, "Login Failed, Try Again Later", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }, error -> {
            signIn.setEnabled(true);
            send_otp.setEnabled(true);
            nameInput.setEnabled(true);
            emailInput.setEnabled(true);
            Toast.makeText(RegistrationActivity.this, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            Log.e("API Error", error.getMessage());
        });
        queue.add(request);
    }

    public void verifyotp() {
        otp = edt_otp.getText().toString().trim();
        RequestQueue queue = Volley.newRequestQueue(this);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("verification_key", Common.TOKEN);
            jsonObject.put("otp", otp);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        @SuppressLint("UseCompatLoadingForDrawables") JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, BASE_URL + "auth/verifyotp", jsonObject, response -> {
            // Handle API response
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    Log.d("API Response", message);
                    edt_otp.setEnabled(false);
                    verify_otp.setEnabled(false);
                    show_password.setVisibility(View.VISIBLE);
                    show_otp.setVisibility(View.GONE);
                    verify_otp.setBackground(getResources().getDrawable(R.drawable.rounded_background));
                } else {
                    edt_otp.setEnabled(true);
                    verify_otp.setEnabled(true);
                    Toast.makeText(RegistrationActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                edt_otp.setEnabled(true);
                verify_otp.setEnabled(true);
                Toast.makeText(RegistrationActivity.this, "Login Failed, Try Again Later", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }, error -> {
            edt_otp.setEnabled(true);
            verify_otp.setEnabled(true);
            Toast.makeText(RegistrationActivity.this, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            Log.e("API Error", error.getMessage());
        });
        queue.add(request);
    }

    public void Registration(String password) {
        RequestQueue queue = Volley.newRequestQueue(this);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("name", name);
            jsonObject.put("email", email);
            jsonObject.put("password", password);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, BASE_URL + "auth/signup", jsonObject, response -> {
            // Handle API response
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                jarray_api_data = response.getJSONObject("data");
                if (success.equals("true")) {
                    Common.TOKEN = jarray_api_data.getString("token");
                    Common.USER_TYPE = jarray_api_data.getInt("user_type");
                    Log.d("API Response", message);
                    editor.putString("LOGIN_TOKEN", Common.TOKEN);
                    editor.putInt("USER_TYPE", Common.USER_TYPE);
                    editor.apply();
                    edt_otp.setEnabled(false);
                    verify_otp.setEnabled(false);
                    Toast.makeText(RegistrationActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(RegistrationActivity.this, HomeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent);
                    finishAffinity();
                } else {
                    Toast.makeText(RegistrationActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                Toast.makeText(RegistrationActivity.this, "Login Failed, Try Again Later", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }, error -> {
            Toast.makeText(RegistrationActivity.this, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            Log.e("API Error", error.getMessage());
        });
        queue.add(request);
    }

}