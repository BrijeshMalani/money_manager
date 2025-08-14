package com.jestgrove.voice;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.jestgrove.voice.ads.LoadAd;
import com.jestgrove.voice.changeBhasha.Constants;
import com.jestgrove.voice.changeBhasha.GI_Language;
import com.jestgrove.voice.changeBhasha.GI_LanguageSelectionAdapter;
import com.jestgrove.voice.changeBhasha.PreferenceHelper;
import com.jestgrove.voice.changeBhasha.Utils;
import com.jestgrove.voice.utils.Check_Internet;
import com.jestgrove.voice.utils.Common;

import java.util.ArrayList;
import java.util.Objects;

public class ChooseLanguagesActivity extends AppCompatActivity {
    Check_Internet check_internet = new Check_Internet(ChooseLanguagesActivity.this);
    ImageView iv_back;
    private boolean isFromSetting = false;
    private String languageCode = "";

    @Override
    protected void onResume() {
        check_internet.check_internet();
        super.onResume();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        Utils.updateLanguage(this);
        setContentView(R.layout.activity_choose_languages);
        if (com.jestgrove.voice.ads.Constants.Qureka2.equals("")) {
            if (Common.noads == 1) {
                LoadAd.googlebanner(this, findViewById(R.id.rel_banr));
            }
        }

        SharedPreferences sh = getSharedPreferences("LANGUAGE", MODE_PRIVATE);
        Common.language = sh.getInt("language", 0);

        this.isFromSetting = getIntent().getBooleanExtra(Constants.IS_FROM_SETTINGS, false);
        this.iv_back = findViewById(R.id.iv_back);
        String str = "";
        this.languageCode = PreferenceHelper.getStringValue(this, PreferenceHelper.LANGUAGE_CODE, "");
        String str2 = this.languageCode;
        if (str2 == null || str2.trim().isEmpty()) {
            try {
                this.languageCode = getResources().getConfiguration().locale.getLanguage();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        ArrayList<GI_Language> arrayList = new ArrayList();
        arrayList.add(new GI_Language("English", "en", R.drawable.ic_language_english));
        arrayList.add(new GI_Language("Hindi", "hi", R.drawable.ic_india_flag));
        arrayList.add(new GI_Language("Urdu", "ur", R.drawable.pakistan));
        arrayList.add(new GI_Language("French", "fr", R.drawable.franch));
        arrayList.add(new GI_Language("Korean", "kr", R.drawable.koria));
        arrayList.add(new GI_Language("German", "gr", R.drawable.grman));
        arrayList.add(new GI_Language("Japanese", "jp", R.drawable.japanese));
        arrayList.add(new GI_Language("Spanish", "sp", R.drawable.spanish));
        arrayList.add(new GI_Language("Thai", "th", R.drawable.thailand));
        arrayList.add(new GI_Language("Italian", "it", R.drawable.itly));
        arrayList.add(new GI_Language("Portuguese", "por", R.drawable.portuguese));
        String str3 = this.languageCode;
        if (str3 != null && !str3.trim().isEmpty()) {
            str = this.languageCode;
            for (GI_Language language : arrayList) {
                language.setSelected(this.languageCode.equals(language.getLanguageCode()));
            }
        }
        RecyclerView recyclerView = findViewById(R.id.listLanguages);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
        final GI_LanguageSelectionAdapter languageSelectionAdapter = new GI_LanguageSelectionAdapter(this, arrayList, str);
        recyclerView.setAdapter(languageSelectionAdapter);
        findViewById(R.id.imgRight).setOnClickListener(view -> {
            GI_Language selectedItem = languageSelectionAdapter.getSelectedItem();
            if (selectedItem != null) {
                PreferenceHelper.setStringValue(ChooseLanguagesActivity.this, PreferenceHelper.LANGUAGE_CODE, selectedItem.getLanguageCode());
            } else {
                PreferenceHelper.setStringValue(ChooseLanguagesActivity.this, PreferenceHelper.LANGUAGE_CODE, "");
            }
            Utils.updateLanguage(ChooseLanguagesActivity.this);
            gotoFinalActivity();
        });
        this.iv_back.setOnClickListener(view -> ChooseLanguagesActivity.this.onBackPressed());
    }

    private void gotoFinalActivity() {
        if (!this.isFromSetting) {
            if (Common.language == 0) {
                Intent intent = new Intent(ChooseLanguagesActivity.this, ChooseCountryCurrencyActivity.class);
                startActivity(intent);
                SharedPreferences sharedPreferences = getSharedPreferences("LANGUAGE", MODE_PRIVATE);
                SharedPreferences.Editor myEdit = sharedPreferences.edit();
                myEdit.putInt("language", 1);
                myEdit.apply();
            } else {
                Intent intent = new Intent(ChooseLanguagesActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        }
        String stringValue = PreferenceHelper.getStringValue(this, PreferenceHelper.LANGUAGE_CODE, "");
        if (stringValue != null && !stringValue.equals(this.languageCode)) {
            Intent intent = new Intent();
            intent.putExtra("languageChanged", true);
            intent.setData(getIntent().getData());
            setResult(-1, intent);
            finish();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }
}