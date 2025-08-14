package com.jestgrove.voice;

import static com.jestgrove.voice.R.drawable.rounded_corners_black;
import static com.jestgrove.voice.utils.Common.BASE_URL;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.MotionEvent;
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
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.jestgrove.voice.Adapter.AdapterAccountList;
import com.jestgrove.voice.Adapter.AdapterCategoriesList;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class BookmarkTraansaactionActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(BookmarkTraansaactionActivity.this);
    JSONArray jarray_api_data;
    TextView txt_account;
    TextView trns_income, trns_expense, trns_transfer, text_transaction, btn_delete, currency;
    LinearLayout total_layout, category_keboard, Account_keboard, update_show, amount_bg, transfer_to, ll_category;
    RecyclerView rcv_categorylist, rcv_account_list;
    AdapterCategoriesList adapterCategoriesList;
    AdapterAccountList adapterAccountList;
    ImageView img_back, category_close, account_close, category_add, account_add, calculator;
    private EditText edt_date_picker, edt_amount, edt_category, edt_account, edt_to_account, edt_note;
    String date, amount, category, account, toaccount, note;
    private Calendar calendar;
    TextView btn_save_transaction;
    int tran_type = 2;
    String edit, url;
    int transaction_id;
    Drawable drawable;
    String accounttype = "from";

    @Override
    protected void onResume() {
        super.onResume();
        getCategoryData(tran_type);
        getAccountData();
        check_internet.check_internet();
    }

    @SuppressLint({"ClickableViewAccessibility", "UseCompatLoadingForDrawables", "SetTextI18n"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_bookmark_traansaaction);
        edit = getIntent().getStringExtra("edit");
        transaction_id = getIntent().getIntExtra("transaction_id", 0);
        drawable = ContextCompat.getDrawable(BookmarkTraansaactionActivity.this, R.drawable.rounded_corners_red);
        img_back = findViewById(R.id.img_back);
        transfer_to = findViewById(R.id.transfer_to);
        ll_category = findViewById(R.id.ll_category);
        total_layout = findViewById(R.id.total_layout);
        amount_bg = findViewById(R.id.amount_bg);
        txt_account = findViewById(R.id.txt_account);
        trns_income = findViewById(R.id.trns_income);
        trns_expense = findViewById(R.id.trns_expense);
        trns_transfer = findViewById(R.id.trns_transfer);
        text_transaction = findViewById(R.id.text_transaction);
        edt_date_picker = findViewById(R.id.edt_date_picker);
        edt_amount = findViewById(R.id.edt_amount);
        currency = findViewById(R.id.currency);
        edt_category = findViewById(R.id.edt_category);
        edt_account = findViewById(R.id.edt_account);
        edt_to_account = findViewById(R.id.edt_to_account);
        edt_note = findViewById(R.id.edt_note);
        btn_save_transaction = findViewById(R.id.btn_save_transaction);
        rcv_categorylist = findViewById(R.id.rcv_categorylist);
        rcv_account_list = findViewById(R.id.rcv_account_list);
        category_keboard = findViewById(R.id.category_keboard);
        Account_keboard = findViewById(R.id.Account_keboard);
        category_keboard = findViewById(R.id.category_keboard);
        Account_keboard = findViewById(R.id.Account_keboard);
        category_close = findViewById(R.id.category_close);
        account_close = findViewById(R.id.account_close);
        category_add = findViewById(R.id.category_add);
        account_add = findViewById(R.id.account_add);
        btn_delete = findViewById(R.id.btn_delete);
        calculator = findViewById(R.id.calculator);
        update_show = findViewById(R.id.update_show);
        setupUI(findViewById(R.id.total_layout));
        btn_save_transaction.setVisibility(View.VISIBLE);
        // Disable keyboard input but allow the cursor to appear
        edt_date_picker.setInputType(InputType.TYPE_NULL); // Disable keyboard input
        edt_category.setInputType(InputType.TYPE_NULL); // Disable keyboard input
        edt_account.setInputType(InputType.TYPE_NULL); // Disable keyboard input
        edt_to_account.setInputType(InputType.TYPE_NULL); // Disable keyboard input
        currency.setText(Common.currency);
        calendar = Calendar.getInstance();
        // Format the date and time
        Date currentDate = calendar.getTime();
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        date = dateFormat.format(currentDate);
        edt_date_picker.setText(date);

        if (edit.equals("edit")) {
            update_show.setVisibility(View.VISIBLE);
            url = BASE_URL + "bookmark/" + transaction_id;
            tran_type = getIntent().getIntExtra("type", 0);
            date = getIntent().getStringExtra("transactionDate");
            amount = getIntent().getStringExtra("amount");
            Common.CATEGORY = getIntent().getIntExtra("category_id", 0);
            category = getIntent().getStringExtra("category");
            Common.ACCOUNT = getIntent().getIntExtra("account_id", 0);
            account = getIntent().getStringExtra("account");
            Common.ToACCOUNT = getIntent().getIntExtra("to_account_id", 0);
            toaccount = getIntent().getStringExtra("to_account");
            note = getIntent().getStringExtra("description");
            edt_date_picker.setText(date);
            edt_amount.setText(amount);
            edt_category.setText(category);
            edt_account.setText(account);
            edt_to_account.setText(toaccount);
            if (note.equals("null")) {
                edt_note.setText("");
            } else {
                edt_note.setText(note);
            }
            if (tran_type == 1) {
                url = BASE_URL + "bookmark/" + transaction_id;
                drawable = ContextCompat.getDrawable(BookmarkTraansaactionActivity.this, R.drawable.rounded_corners_blue);
                trns_expense.setVisibility(View.GONE);
                trns_transfer.setVisibility(View.GONE);
                transfer_to.setVisibility(View.GONE);
                text_transaction.setText("Income");
                trns_income.setBackground(getResources().getDrawable(R.drawable.rounded_corners_blue));
                trns_income.setTextColor(getResources().getColor(R.color.blue));
                btn_save_transaction.setBackground(getResources().getDrawable(R.drawable.bg_blue));
            } else if (tran_type == 2) {
                url = BASE_URL + "bookmark/" + transaction_id;
                drawable = ContextCompat.getDrawable(BookmarkTraansaactionActivity.this, R.drawable.rounded_corners_red);
                transfer_to.setVisibility(View.GONE);
                trns_income.setVisibility(View.GONE);
                trns_transfer.setVisibility(View.GONE);
            } else if (tran_type == 3) {
                url = BASE_URL + "bookmark/" + transaction_id;
                drawable = ContextCompat.getDrawable(BookmarkTraansaactionActivity.this, R.drawable.rounded_corners_blackd);
                txt_account.setText("From");
                ll_category.setVisibility(View.GONE);
                trns_expense.setVisibility(View.GONE);
                trns_income.setVisibility(View.GONE);
            }
        } else {
            update_show.setVisibility(View.GONE);
            url = BASE_URL + "bookmark";
        }

        edt_amount.requestFocus(); // Show the keyboard
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.showSoftInput(edt_amount, InputMethodManager.SHOW_IMPLICIT);

        edt_date_picker.setFocusable(false);
        edt_category.setFocusable(false);
        edt_account.setFocusable(false);
        getCategoryData(tran_type);
        getAccountData();

        img_back.setOnClickListener(v -> finish());

        category_close.setOnClickListener(v -> category_keboard.setVisibility(View.GONE));

        account_close.setOnClickListener(v -> Account_keboard.setVisibility(View.GONE));

        edt_date_picker.setOnClickListener(v -> {
            category_keboard.setVisibility(View.GONE);
            Account_keboard.setVisibility(View.GONE);
            edt_date_picker.setBackground(drawable);
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_to_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
            pickDateTime();
        });

        edt_category.setOnClickListener(v -> {
            category_keboard.setVisibility(View.VISIBLE);
            Account_keboard.setVisibility(View.GONE);
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(R.drawable.rounded_corners_red));
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_to_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
            hideKeyboardFromActivity(BookmarkTraansaactionActivity.this);
        });

        edt_account.setOnClickListener(v -> {
            accounttype = "from";
            category_keboard.setVisibility(View.GONE);
            Account_keboard.setVisibility(View.VISIBLE);
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_account.setBackground(drawable);
            edt_to_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
            hideKeyboardFromActivity(BookmarkTraansaactionActivity.this);
            getAccountData();
        });

        edt_to_account.setOnClickListener(v -> {
            accounttype = "to";
            category_keboard.setVisibility(View.GONE);
            Account_keboard.setVisibility(View.VISIBLE);
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_to_account.setBackground(drawable);
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
            hideKeyboardFromActivity(BookmarkTraansaactionActivity.this);
            getAccountData();
        });

        trns_income.setOnClickListener(v -> {
            text_transaction.setText("Income");
            txt_account.setText("Account");
            transfer_to.setVisibility(View.GONE);
            ll_category.setVisibility(View.VISIBLE);
            btn_save_transaction.setBackground(getResources().getDrawable(R.drawable.bg_blue));
            trns_income.setBackground(getResources().getDrawable(R.drawable.rounded_corners_blue));
            trns_income.setTextColor(getResources().getColor(R.color.blue));
            trns_expense.setBackground(getResources().getDrawable(rounded_corners_black));
            trns_expense.setTextColor(getResources().getColor(R.color.grey));
            trns_transfer.setBackground(getResources().getDrawable(rounded_corners_black));
            trns_transfer.setTextColor(getResources().getColor(R.color.grey));
            tran_type = 1;
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setText("");
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
            getCategoryData(tran_type);
        });

        trns_expense.setOnClickListener(v -> {
            text_transaction.setText("Expense");
            txt_account.setText("Account");
            transfer_to.setVisibility(View.GONE);
            ll_category.setVisibility(View.VISIBLE);
            btn_save_transaction.setBackground(getResources().getDrawable(R.drawable.bg_red));
            trns_income.setBackground(getResources().getDrawable(rounded_corners_black));
            trns_income.setTextColor(getResources().getColor(R.color.grey));
            trns_expense.setBackground(drawable);
            trns_expense.setTextColor(getResources().getColor(R.color.red));
            trns_transfer.setBackground(getResources().getDrawable(rounded_corners_black));
            trns_transfer.setTextColor(getResources().getColor(R.color.grey));
            tran_type = 2;
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setText("");
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
            getCategoryData(tran_type);
        });

        trns_transfer.setOnClickListener(v -> {
            text_transaction.setText("Expense");
            txt_account.setText("From");
            transfer_to.setVisibility(View.VISIBLE);
            ll_category.setVisibility(View.GONE);
            btn_save_transaction.setBackground(getResources().getDrawable(R.drawable.bg_blackd));
            trns_income.setBackground(getResources().getDrawable(rounded_corners_black));
            trns_income.setTextColor(getResources().getColor(R.color.grey));
            trns_expense.setBackground(getResources().getDrawable(rounded_corners_black));
            trns_expense.setTextColor(getResources().getColor(R.color.grey));
            trns_transfer.setBackground(drawable);
            trns_transfer.setTextColor(getResources().getColor(R.color.black));
            tran_type = 2;
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setText("");
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
            getCategoryData(tran_type);
        });

        edt_amount.setOnClickListener(v -> {
            category_keboard.setVisibility(View.GONE);
            Account_keboard.setVisibility(View.GONE);
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(drawable);
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_to_account.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_note.setBackground(getResources().getDrawable(rounded_corners_black));
        });

        edt_amount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                amount = edt_amount.getText().toString().trim();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        edt_note.setOnClickListener(v -> {
            category_keboard.setVisibility(View.GONE);
            Account_keboard.setVisibility(View.GONE);
            edt_note.setBackground(drawable);
            edt_date_picker.setBackground(getResources().getDrawable(rounded_corners_black));
            amount_bg.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_category.setBackground(getResources().getDrawable(rounded_corners_black));
            edt_account.setBackground(getResources().getDrawable(rounded_corners_black));
        });

        edt_note.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Show the clear button when there is text, hide it when there is no text
                setClearButtonVisibility(s.length() > 0);
                note = edt_note.getText().toString().trim();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Add touch listener to detect when the clear button is pressed
        edt_note.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                Drawable clearButton = edt_note.getCompoundDrawables()[2]; // The drawable on the right side
                if (clearButton != null) {
                    if (event.getRawX() >= (edt_note.getRight() - clearButton.getBounds().width())) {
                        // Clear the text
                        edt_note.setText("");
                        return true;
                    }
                }
            }
            return false;
        });

        btn_save_transaction.setOnClickListener(v -> checkValidationTransaction(url));

        btn_delete.setOnClickListener(v -> AlertDeleteTransactionDialogue(url));

        calculator.setOnClickListener(v -> {
            Intent intent = new Intent(BookmarkTraansaactionActivity.this, CalculatorActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        category_add.setOnClickListener(v -> {
            Intent intent = new Intent(BookmarkTraansaactionActivity.this, CategoryEditActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            intent.putExtra("tran_type", tran_type);
            startActivity(intent);
        });

        account_add.setOnClickListener(v -> startActivity(new Intent(BookmarkTraansaactionActivity.this, AccountEditActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)));
    }

    private void checkValidationTransaction(String url) {
        amount = edt_amount.getText().toString().trim();
        category = edt_category.getText().toString().trim();
        account = edt_account.getText().toString().trim();
        toaccount = edt_to_account.getText().toString().trim();
        if (tran_type == 3) {
            if (amount.equals("")) {
                btn_save_transaction.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Enter Amount", Toast.LENGTH_SHORT).show();
                edt_amount.requestFocus(1);
            } else if (account.equals("")) {
                btn_save_transaction.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Select Transaction Type", Toast.LENGTH_SHORT).show();
            } else if (toaccount.equals("")) {
                btn_save_transaction.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Select Transaction To Type", Toast.LENGTH_SHORT).show();
            } else {
                createTransaction(url);
            }
        } else {
            if (amount.equals("")) {
                btn_save_transaction.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Enter Amount", Toast.LENGTH_SHORT).show();
                edt_amount.requestFocus(1);
            } else if (category.equals("")) {
                btn_save_transaction.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Select Category", Toast.LENGTH_SHORT).show();
            } else if (account.equals("")) {
                btn_save_transaction.setVisibility(View.VISIBLE);
                Toast.makeText(this, "Select Transaction Type", Toast.LENGTH_SHORT).show();
            } else {
                createTransaction(url);
            }
        }
    }

    private void pickDateTime() {
        // Show DatePickerDialog first
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year, monthOfYear, dayOfMonth) -> {
            // Update calendar with selected date
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, monthOfYear);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Format the date and time
            Date currentDate = calendar.getTime();
//            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");  //"dd/MM/yyyy HH:mm:ss"
            date = dateFormat.format(currentDate);
            edt_date_picker.setText(date);
//            showTimePicker();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.show();
    }

    // Function to show or hide the clear button
    @SuppressLint("UseCompatLoadingForDrawables")
    private void setClearButtonVisibility(boolean visible) {
        if (visible) {
            edt_note.setCompoundDrawablesWithIntrinsicBounds(null, null, getResources().getDrawable(R.drawable.ic_baseline_clear_24), null);
        } else {
            edt_note.setCompoundDrawablesWithIntrinsicBounds(null, null, null, null);
        }
    }

    private void createTransaction(String url) {
        JSONObject transactionData = new JSONObject();
        try {
            if (tran_type == 3) {
                transactionData.put("type_id", tran_type);
                transactionData.put("payment_id", Common.ACCOUNT);
                transactionData.put("to_payment_id", Common.ToACCOUNT);
                transactionData.put("amount", amount);
                transactionData.put("description", note);
                transactionData.put("transaction_date", date);
            } else {
                transactionData.put("type_id", tran_type);
                transactionData.put("category_id", Common.CATEGORY);
                transactionData.put("payment_id", Common.ACCOUNT);
                transactionData.put("amount", amount);
                transactionData.put("description", note);
                transactionData.put("transaction_date", date);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, transactionData, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    finish();
                } else {
                    btn_save_transaction.setVisibility(View.VISIBLE);
                    Toast.makeText(BookmarkTraansaactionActivity.this, "Something Went Wrong" + response, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                btn_save_transaction.setVisibility(View.VISIBLE);
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
            btn_save_transaction.setVisibility(View.VISIBLE);
//                Toast.makeText(BookmarkTraansaactionActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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

    private void getCategoryData(int tran_type) {
        JSONObject categoryData = new JSONObject();
        try {
            categoryData.put("type_id", tran_type);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, BASE_URL + "categorys", categoryData, response -> {
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    jarray_api_data = response.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    // Use GridLayoutManager with 3 columns0
                    rcv_categorylist.setLayoutManager(new GridLayoutManager(BookmarkTraansaactionActivity.this, 3));
                    rcv_categorylist.setHasFixedSize(true);
                    adapterCategoriesList = new AdapterCategoriesList(BookmarkTraansaactionActivity.this, jarray_api_data, edt_category);
                    rcv_categorylist.setAdapter(adapterCategoriesList);
                } else {
                    Toast.makeText(BookmarkTraansaactionActivity.this, "Category Data not Found !", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(BookmarkTraansaactionActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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

    private void getAccountData() {
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, BASE_URL + "payment", null, response -> {
            try {
                String success = response.getString("success");
                if (success.equals("true")) {
                    jarray_api_data = response.getJSONArray("data");
                    Log.d("API Response", "Success: " + success);
                    // Use GridLayoutManager with 3 columns0
                    rcv_account_list.setLayoutManager(new GridLayoutManager(BookmarkTraansaactionActivity.this, 3));
                    rcv_account_list.setHasFixedSize(true);
                    adapterAccountList = new AdapterAccountList(BookmarkTraansaactionActivity.this, jarray_api_data, edt_account, edt_to_account, accounttype);
                    rcv_account_list.setAdapter(adapterAccountList);
                } else {
                    Toast.makeText(BookmarkTraansaactionActivity.this, "Category Data not Found !", Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(BookmarkTraansaactionActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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

    private void AlertDeleteTransactionDialogue(String url) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.custum_diolog_alert);

        TextView set_diolog_massage = dialog.findViewById(R.id.set_massage);
        LinearLayout positive_btn = dialog.findViewById(R.id.positive_btn);
        LinearLayout nagative_btn = dialog.findViewById(R.id.nagative_btn);
        LottieAnimationView alert_dialogue_animation_view = dialog.findViewById(R.id.alert_dialogue_animation_view);
        TextView txt_positive = dialog.findViewById(R.id.txt_positive);
        TextView txt_negative = dialog.findViewById(R.id.txt_negative);
        alert_dialogue_animation_view.setAnimation(R.raw.alert_warning);
        set_diolog_massage.setText(R.string.alert_delete_transaction);
//        positive_btn.setVisibility(View.GONE);
        txt_negative.setText(R.string.alert_dialogue_no);
        txt_positive.setText(R.string.alert_dialogue_yes);

        positive_btn.setOnClickListener(v -> {
            deleteTransaction(url);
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

    private void deleteTransaction(String url) {
        // Create a new request using Volley
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, url, null, response -> {
            // Handle the successful response here
            try {
                String success = response.getString("success");
                String message = response.getString("message");
                if (success.equals("true")) {
                    finish();
                    Toast.makeText(BookmarkTraansaactionActivity.this, message, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(BookmarkTraansaactionActivity.this, message, Toast.LENGTH_SHORT).show();
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }, error -> {
            // Handle the error here
//                Toast.makeText(BookmarkTraansaactionActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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