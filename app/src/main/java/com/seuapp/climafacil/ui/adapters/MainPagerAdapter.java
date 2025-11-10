package com.seuapp.climafacil.ui.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.seuapp.climafacil.ui.fragments.MapFragment;
import com.seuapp.climafacil.ui.fragments.WeatherListFragment;

public class MainPagerAdapter extends FragmentStateAdapter {
    public MainPagerAdapter(@NonNull FragmentActivity fa) { super(fa); }

    @NonNull @Override public Fragment createFragment(int position) {
        return position == 0 ? new WeatherListFragment() : new MapFragment();
    }

    @Override public int getItemCount() { return 2; }
}
