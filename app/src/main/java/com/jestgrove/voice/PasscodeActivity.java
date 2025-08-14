package com.jestgrove.voice;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Objects;

public class PasscodeActivity extends AppCompatActivity {
    private EditText passcodeInput;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_passcode);
        String action = getIntent().getStringExtra("action");
        setupUI(findViewById(R.id.total_layout));
        Button deletePasscodeButton = findViewById(R.id.deletePasscodeButton);
        passcodeInput = findViewById(R.id.passcodeInput);
        Button submitButton = findViewById(R.id.submitButton);
        preferences = getSharedPreferences("PasscodePrefs", MODE_PRIVATE);

        if (action.equals("set")) {
            deletePasscodeButton.setVisibility(View.GONE);
        } else if (action.equals("delete")) {
            submitButton.setVisibility(View.GONE);
        }

        deletePasscodeButton.setOnClickListener(v -> deletePasscode());
        // Check if the passcode is already set
        if (isPasscodeSet()) {
            submitButton.setOnClickListener(v -> validatePasscode());
        } else {
            submitButton.setText(R.string.set_passcode);
            submitButton.setOnClickListener(v -> setPasscode());
        }
        passcodeInput.clearFocus();
    }

    private boolean isPasscodeSet() {
        return preferences.contains("passcode");
    }

    private void validatePasscode() {
        String savedPasscode = preferences.getString("passcode", "");
        String enteredPasscode = passcodeInput.getText().toString();

        if (enteredPasscode.equals(savedPasscode)) {
            // Passcode is correct, continue to main activity
            Intent intent = new Intent(PasscodeActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        } else {
            // Incorrect passcode, show error
            Toast.makeText(this, "Incorrect Passcode", Toast.LENGTH_SHORT).show();
        }
    }

    private void setPasscode() {
        String newPasscode = passcodeInput.getText().toString();

        if (newPasscode.length() >= 4) {
            // Save passcode in SharedPreferences
            SharedPreferences.Editor editor = preferences.edit();
            editor.putString("passcode", newPasscode);
            editor.apply();
            finish();
        } else {
            // Passcode too short
            Toast.makeText(this, "Passcode must be at least 4 digits", Toast.LENGTH_SHORT).show();
        }
    }

    private void deletePasscode() {
        String savedPasscode = preferences.getString("passcode", "");
        String enteredPasscode = passcodeInput.getText().toString();
        if (savedPasscode.equals(enteredPasscode)) {
            SharedPreferences preferences = getSharedPreferences("PasscodePrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();
            // Remove the saved passcode
//            editor.remove("passcode");
            editor.putString("passcode", "");
            editor.apply();
            finish();
            Toast.makeText(this, "Passcode has been deleted", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Wrong Passcode", Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    public void setupUI(View view) {
        // Set up touch listener for non-text box views to hide the keyboard.
        if (!(view instanceof EditText)) {
            view.setOnTouchListener((v, event) -> {
                hideKeyboardFromActivity(this);
                return false;
            });
        }

        // If a layout container, iterate over children and set up touch listeners.
        if (view instanceof ViewGroup) {
            for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {
                View innerView = ((ViewGroup) view).getChildAt(i);
                setupUI(innerView);
            }
        }
    }

    public static void hideKeyboardFromActivity(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        // Check if no view has focus
        View view = activity.getCurrentFocus();
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}