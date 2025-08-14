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
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;
import com.jestgrove.voice.G_ADMob.SlotsAdmob;
import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

public class LoginActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(LoginActivity.this);
    private EditText emailInput, passwordInput;
    ImageView show;
    private boolean isPasswordVisible = false;
    private Button loginButton;
    private TextView forgotPassword, signUp;
    public static JSONObject jarray_api_data;

    SignInButton btSignIn;
    GoogleSignInClient googleSignInClient;
    FirebaseAuth firebaseAuth;

    ShimmerFrameLayout simulatorSimmer1;
    FrameLayout simulatorNative1;
    SlotsAdmob ads;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Objects.requireNonNull(getSupportActionBar()).hide();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        FirebaseApp.initializeApp(this);

        ads = new SlotsAdmob();

        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        show = findViewById(R.id.show);
        loginButton = findViewById(R.id.loginButton);
        forgotPassword = findViewById(R.id.forgotPassword);
        signUp = findViewById(R.id.signUp);

        btSignIn = findViewById(R.id.sign_in_button);
        simulatorNative1 = findViewById(R.id.simulatorNative1);
        simulatorSimmer1 = findViewById(R.id.simulatorSimmer1);
        if (Common.noads == 0) {
            simulatorSimmer1.setVisibility(View.GONE);
        } else {
            ads.loadNativeAd(this, simulatorNative1, simulatorSimmer1);
        }

        for (int i = 0; i < btSignIn.getChildCount(); i++) {
            View v = btSignIn.getChildAt(i);
            if (v instanceof TextView) {
                ((TextView) v).setText("Sign In with Google");
                break;
            }
        }

        GoogleSignInOptions googleSignInOptions = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(getString(R.string.GoogleClientId)).requestEmail().build();

        googleSignInClient = GoogleSignIn.getClient(LoginActivity.this, googleSignInOptions);

        btSignIn.setOnClickListener(view -> {
            Intent intent = googleSignInClient.getSignInIntent();
            startActivityForResult(intent, 100);
        });

        firebaseAuth = FirebaseAuth.getInstance();

        show.setOnClickListener(v -> togglePasswordVisibility());

        loginButton.setOnClickListener(v -> {
            String email = emailInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();
            // Handle login logic here (e.g., authentication)
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Please enter both email and password", Toast.LENGTH_SHORT).show();
            } else {
                // Authentication logic can be added here
                forgotPassword.setEnabled(false);
                signUp.setEnabled(false);
                //loginButton.setVisibility(View.GONE);
                login(email, password);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        LoadAd.LoadLogin(this);
        if (requestCode == 100) {
            Task<GoogleSignInAccount> signInAccountTask = GoogleSignIn.getSignedInAccountFromIntent(data);
            if (signInAccountTask.isSuccessful()) {
                try {
                    GoogleSignInAccount googleSignInAccount = signInAccountTask.getResult(ApiException.class);
                    String displayName = googleSignInAccount.getDisplayName();
                    String email = googleSignInAccount.getEmail();
                    String idToken = googleSignInAccount.getIdToken();
                    Log.d("GoogleSignIn", "Name: " + displayName + ", Email: " + email);
                    AuthCredential authCredential = GoogleAuthProvider.getCredential(googleSignInAccount.getIdToken(), null);
                    firebaseAuth.signInWithCredential(authCredential).addOnCompleteListener(this, task -> {
                        if (task.isSuccessful()) {
                            LoadAd.LoadLoginhideinterDialog();
                            loginWithGoogle(displayName, email, idToken, "GMAIL");
                        } else {
                            LoadAd.LoadLoginhideinterDialog();
                            Toast.makeText(LoginActivity.this, "Authentication Failed :" + Objects.requireNonNull(task.getException()).getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (ApiException e) {
                    LoadAd.LoadLoginhideinterDialog();
                    e.printStackTrace();
                }
            }
        }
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

    // Forgot Password Click
    public void onForgotPasswordClick(View view) {
        startActivity(new Intent(LoginActivity.this, ForgotPasswordActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
    }

    // Sign Up Click
    public void onSignUpClick(View view) {
        startActivity(new Intent(LoginActivity.this, RegistrationActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP));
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

    public void login(String email, String password) {
        LoadAd.LoadLogin(LoginActivity.this);
        RequestQueue queue = Volley.newRequestQueue(this);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("email", email);
            jsonObject.put("password", password);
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
                    SharedPreferences.Editor editor = getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE).edit();
                    editor.putString("LOGIN_EMAIL", email);
                    editor.putString("LOGIN_PASSWORD", password);
                    editor.putString("LOGIN_TOKEN", token);
                    editor.putInt("USER_TYPE", Common.USER_TYPE);
                    Common.TOKEN = token;
                    Common.AndroidId = "";
                    Common.EMAIL = email;
                    editor.apply();
                    Toast.makeText(LoginActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, HomeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent);
                    finishAffinity();
                } else {
                    //loginButton.setVisibility(View.VISIBLE);
                    LoadAd.LoadLoginhideinterDialog();
                    Toast.makeText(LoginActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                }
                forgotPassword.setEnabled(true);
                signUp.setEnabled(true);
            } catch (JSONException e) {
                LoadAd.LoadLoginhideinterDialog();
                forgotPassword.setEnabled(true);
                signUp.setEnabled(true);
                loginButton.setVisibility(View.VISIBLE);
                Toast.makeText(LoginActivity.this, "Login Failed, Try Again Later", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }, error -> {
            // Handle API error
            forgotPassword.setEnabled(true);
            signUp.setEnabled(true);
            loginButton.setVisibility(View.VISIBLE);
            Toast.makeText(LoginActivity.this, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            Log.e("API Error", error.getMessage());
        });
        queue.add(request);
    }

    public void loginWithGoogle(String name, String email, String id_token, String login_type) {
        RequestQueue queue = Volley.newRequestQueue(this);
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("name", name);
            jsonObject.put("email", email);
            jsonObject.put("id_token", id_token);
            jsonObject.put("login_type", login_type);
            jsonObject.put("device_id", Common.DeviceId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, BASE_URL + "auth/loginwithgmail", jsonObject, response -> {
            // Handle API response
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    jarray_api_data = response.getJSONObject("data");
                    String token = jarray_api_data.getString("token");
                    Common.USER_TYPE = jarray_api_data.getInt("user_type");
                    Log.d("API Response", "Success: " + success + ", Message: " + message + ", Token: " + token);
                    SharedPreferences.Editor editor = getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE).edit();
                    editor.putString("LOGIN_EMAIL", email);
                    editor.putString("LOGIN_PASSWORD", name);
                    editor.putString("LOGIN_TOKEN", token);
                    editor.putInt("USER_TYPE", Common.USER_TYPE);
                    Common.TOKEN = token;
                    Common.AndroidId = "";
                    Common.EMAIL = email;
                    editor.apply();
                    Toast.makeText(LoginActivity.this, "User Login Successfull", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, HomeActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent);
                    finishAffinity();
                } else {
                    loginButton.setVisibility(View.VISIBLE);
                    Toast.makeText(LoginActivity.this, "" + message, Toast.LENGTH_SHORT).show();
                }
                forgotPassword.setEnabled(true);
                signUp.setEnabled(true);
            } catch (JSONException e) {
                forgotPassword.setEnabled(true);
                signUp.setEnabled(true);
                loginButton.setVisibility(View.VISIBLE);
                Toast.makeText(LoginActivity.this, "Login Failed, Try Again Later", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }, error -> {
            // Handle API error
            forgotPassword.setEnabled(true);
            signUp.setEnabled(true);
            loginButton.setVisibility(View.VISIBLE);
            Toast.makeText(LoginActivity.this, "Something Went Wrong !", Toast.LENGTH_SHORT).show();
            Log.e("API Error", error.getMessage());
        });
        queue.add(request);
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
//        super.onBackPressed();
        final BottomSheetDialog dialogSortBy = new BottomSheetDialog(LoginActivity.this, R.style.SheetDialog);
        dialogSortBy.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialogSortBy.setContentView(R.layout.exit_dialogue);
        final CardView tv_cancel = dialogSortBy.findViewById(R.id.tv_cancel);
        FrameLayout adNative = dialogSortBy.findViewById(R.id.native_ad_container);
        ShimmerFrameLayout shimmer_view_container = dialogSortBy.findViewById(R.id.shimmer_view_container);
        dialogSortBy.show();
        if (Common.noads == 0) {
            simulatorSimmer1.setVisibility(View.GONE);
        } else {
            ads.loadNativeAd(this, adNative, shimmer_view_container);
        }
        assert tv_cancel != null;
        tv_cancel.setOnClickListener(v -> {
            finishAffinity();
            finish();
            System.exit(0);
        });
//        tv_cancel.setOnClickListener(view -> finishAffinity());
    }
}