package com.example.androidproject;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class SliderAdapter extends FragmentStateAdapter {

    public SliderAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Sirf ek hi fragment return karega: HomeFragment (Doctors ke liye)
        return new HomeFragment();
    }

    @Override
    public int getItemCount() {
        return 1; // sirf ek hi page/slide
    }
}
