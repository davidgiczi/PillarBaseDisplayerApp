package com.david.giczi.pillarbasedisplayerapp.fragments;



import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;

import com.david.giczi.pillarbasedisplayerapp.MainActivity;
import com.david.giczi.pillarbasedisplayerapp.R;
import com.david.giczi.pillarbasedisplayerapp.databinding.FragmentStartBinding;


public class StartFragment extends Fragment {

    private FragmentStartBinding fragmentStartBinding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        fragmentStartBinding = FragmentStartBinding.inflate(inflater, container,false);
        addBackgroundImage();

        MainActivity.PAGE_COUNTER = 0;
        if( MainActivity.northPoleWindow != null ){
            MainActivity.northPoleWindow.dismiss();
        }
        if( MainActivity.gpsDataWindow != null ){
            MainActivity.gpsDataWindow.dismiss();
        }

        return fragmentStartBinding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        fragmentStartBinding = null;
    }

    private void addBackgroundImage(){
        Drawable backgroundImage;
        switch ((int) (Math.random() * 3) + 1){
            case 1 :
                backgroundImage  = AppCompatResources.getDrawable(requireContext(), R.drawable.pillars1);
                break;
            case 2 :
                backgroundImage  = AppCompatResources.getDrawable(requireContext(), R.drawable.pillars2);
                break;
            default:
                backgroundImage  = AppCompatResources.getDrawable(requireContext(), R.drawable.pillars3);
        }
        fragmentStartBinding.startPage.setBackground(backgroundImage);
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        float screenWidthDp = metrics.widthPixels / metrics.density;
        int orientation = getResources().getConfiguration().orientation;
        if( screenWidthDp > 600 && orientation == Configuration.ORIENTATION_PORTRAIT){
        fragmentStartBinding.startPage
                .setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 2300));
        }
        else if( screenWidthDp > 600 && orientation == Configuration.ORIENTATION_LANDSCAPE){
            fragmentStartBinding.startPage
                    .setLayoutParams(new ViewGroup.LayoutParams(2600, ViewGroup.LayoutParams.MATCH_PARENT));
        }
    }

}