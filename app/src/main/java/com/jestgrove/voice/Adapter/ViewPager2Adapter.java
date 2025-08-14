package com.jestgrove.voice.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.jestgrove.voice.CalendarFragment;
import com.jestgrove.voice.DailyFragment;
import com.jestgrove.voice.MonthlyFragment;
import com.jestgrove.voice.NoteFragment;

public class ViewPager2Adapter extends FragmentStateAdapter {

    public ViewPager2Adapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 1:
                return new CalendarFragment();
            case 2:
                return new MonthlyFragment();
            case 3:
                return new NoteFragment();
            default:
                return new DailyFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;  // Four tabs
    }
}
