package com.sunbeaminfo.app1.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.sunbeaminfo.app1.fragments.CountryFragment;
import com.sunbeaminfo.app1.fragments.EmployeeFragment;

public class FragmentAdapter extends FragmentStateAdapter {
    public FragmentAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position){
            case 0:
                return new CountryFragment();
            case 1:
                return  new EmployeeFragment();
        }
        return null;
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
