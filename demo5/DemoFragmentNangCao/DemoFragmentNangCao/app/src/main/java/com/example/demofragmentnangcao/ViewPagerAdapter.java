package com.example.demofragmentnangcao;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

public class ViewPagerAdapter extends FragmentStatePagerAdapter {
    // Add a constructor that matches the FragmentPagerAdapter API
    public ViewPagerAdapter(FragmentManager fm, int behaviorResumeOnlyCurrentFragment) {
        super(fm, FragmentStatePagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @Override
    @NonNull
    public Fragment getItem(int position) {
        switch (position){
            case 0:
                return new FirstFragment();
            case 1:
                return new SecondFragment();
            case 2:
                return new ThirdFragment();
            default:
                throw new IndexOutOfBoundsException("Invalid page position: " + position);
        }
    }

    @Override
    public int getCount() {
        return 3;
    }

}
