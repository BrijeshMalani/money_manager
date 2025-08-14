package com.jestgrove.voice;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.jestgrove.voice.utils.Check_Internet;

import java.util.Objects;

public class ResetPasscodeActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(ResetPasscodeActivity.this);
    private EditText oldPasscodeInput, newPasscodeInput;
    private SharedPreferences preferences;

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_reset_passcode);
        setupUI(findViewById(R.id.total_layout));
        oldPasscodeInput = findViewById(R.id.oldPasscodeInput);
        newPasscodeInput = findViewById(R.id.newPasscodeInput);
        Button resetButton = findViewById(R.id.resetButton);
        preferences = getSharedPreferences("PasscodePrefs", MODE_PRIVATE);

        resetButton.setOnClickListener(v -> resetPasscode());
    }

    private void resetPasscode() {
        String savedPasscode = preferences.getString("passcode", "");
        String enteredOldPasscode = oldPasscodeInput.getText().toString();
        String newPasscode = newPasscodeInput.getText().toString();

        // Verify the old passcode
        if (enteredOldPasscode.equals(savedPasscode)) {
            // Check if the new passcode is valid (length, etc.)
            if (newPasscode.length() >= 4) {
                // Save the new passcode
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("passcode", newPasscode);
                editor.apply();

                Toast.makeText(this, "Passcode has been reset", Toast.LENGTH_SHORT).show();

                // Redirect to main activity or passcode screen
                finish();
            } else {
                Toast.makeText(this, "New passcode must be at least 4 digits", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Old passcode is incorrect", Toast.LENGTH_SHORT).show();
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