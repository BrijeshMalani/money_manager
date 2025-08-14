package com.jestgrove.voice.Adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.jestgrove.voice.ExpensesFragment;
import com.jestgrove.voice.IncomeFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            return new IncomeFragment(); // First tab for Income
        } else {
            return new ExpensesFragment(); // Second tab for Expenses
        }
    }

    @Override
    public int getItemCount() {
        return 2; // Two tabs: Income and Expenses
    }
}