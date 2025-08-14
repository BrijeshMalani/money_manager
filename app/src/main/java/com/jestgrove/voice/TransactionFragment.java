package com.jestgrove.voice;

import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.jestgrove.voice.Adapter.ViewPager2Adapter;
import com.jestgrove.voice.ads.Constants;
import com.jestgrove.voice.utils.Common;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Objects;

public class TransactionFragment extends Fragment {
    LinearLayout drawer, layout;
    CardView card_logout, privacy_policy, login;
    TextView header_user_name, text_note;
    public static String fragmentBackPressed = "0";

    public TransactionFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_transaction, container, false);
        StatsFragment.fragmentBackPressed = "0";
        AccountsFragment.fragmentBackPressed = "0";
        MoreFragment.fragmentBackPressed = "0";
        TransactionFragment.fragmentBackPressed = "1";
        ImageView img_search = view.findViewById(R.id.img_search);
        ImageView img_bookmark = view.findViewById(R.id.img_bookmark);
        ImageView img_reminder = view.findViewById(R.id.img_reminder);
        TabLayout tabLayout = view.findViewById(R.id.tabLayout);
        ViewPager2 viewPager = view.findViewById(R.id.viewPager);
        drawer = view.findViewById(R.id.drawer);
        layout = view.findViewById(R.id.layout);
        ImageView open_drawer_button = view.findViewById(R.id.open_drawer_button);
        ImageView close = view.findViewById(R.id.close);
        ImageView removeAds = view.findViewById(R.id.removeAds);
        card_logout = view.findViewById(R.id.card_logout);
        privacy_policy = view.findViewById(R.id.privacy_policy);
        login = view.findViewById(R.id.login);
        header_user_name = view.findViewById(R.id.header_user_name);
        text_note = view.findViewById(R.id.text_note);

        header_user_name.setText(Common.EMAIL);

        Common.back = 0;
        drawer.setVisibility(View.GONE);
        layout.setVisibility(View.VISIBLE);

        if (Objects.equals(Common.AndroidId, "")) {
            text_note.setVisibility(View.GONE);
            login.setVisibility(View.GONE);
            card_logout.setVisibility(View.VISIBLE);
        } else {
            text_note.setVisibility(View.VISIBLE);
            login.setVisibility(View.VISIBLE);
            card_logout.setVisibility(View.GONE);
        }

        if (Constants.GameZob.equals("")) {
            removeAds.setVisibility(View.GONE);
        } else {
            removeAds.setVisibility(View.VISIBLE);
        }

        if (Common.USER_TYPE == 1) {
            img_reminder.setVisibility(View.GONE);
            removeAds.setVisibility(View.GONE);
        }
        // Set up ViewPager and Adapter
        ViewPager2Adapter adapter = new ViewPager2Adapter(requireActivity());
        viewPager.setAdapter(adapter);

        // Attach the ViewPager to TabLayout
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText(getString(R.string.daily));
                    break;
                case 1:
                    tab.setText(getString(R.string.calendar));
                    break;
                case 2:
                    tab.setText(getString(R.string.monthly));
                    break;
                case 3:
                    tab.setText(getString(R.string.note_));
                    break;
            }
        }).attach();

        TextView dayNumber = view.findViewById(R.id.dayNumber);
        TextView dayOfWeek = view.findViewById(R.id.dayOfWeek);
        TextView monthYear = view.findViewById(R.id.monthYear);

        // Get the current date
        Calendar calendar = Calendar.getInstance();

        // Format day number
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dayFormat = new SimpleDateFormat("d");
        dayNumber.setText(dayFormat.format(calendar.getTime()));

        // Format day of the week
        @SuppressLint("SimpleDateFormat") SimpleDateFormat dayOfWeekFormat = new SimpleDateFormat("E");
        dayOfWeek.setText(dayOfWeekFormat.format(calendar.getTime()));

        // Format month and year
        @SuppressLint("SimpleDateFormat") SimpleDateFormat monthYearFormat = new SimpleDateFormat("MM.yyyy");
        monthYear.setText(monthYearFormat.format(calendar.getTime()));
        open_drawer_button.setOnClickListener(v -> {
            Common.back = 1;
            drawer.setVisibility(View.VISIBLE);
            layout.setVisibility(View.GONE);
        });

        close.setOnClickListener(v -> {
            Common.back = 0;
            drawer.setVisibility(View.GONE);
            layout.setVisibility(View.VISIBLE);
        });

        img_search.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), SearchActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        img_reminder.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), ReminderActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        img_bookmark.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), BookmarkActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        card_logout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = requireActivity().getSharedPreferences("LOGIN_DATA_PREFS", MODE_PRIVATE).edit();
            editor.putString("LOGIN_EMAIL", "");
            editor.putString("LOGIN_PASSWORD", "");
            editor.apply();
            Common.AndroidId = "";
            Intent intent = new Intent(getActivity(), LoginActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        privacy_policy.setOnClickListener(v -> {
            String url = "https://psequredeveloperpolicy.blogspot.com/2024/11/privacy-policy-money-expense-budget.html";
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
        login.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), LoginActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        removeAds.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), InAppActivity.class).setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Handle the back button event
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(requireActivity(), callback);

        return view;
    }
}