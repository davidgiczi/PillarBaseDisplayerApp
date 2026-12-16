package com.david.giczi.pillarbasedisplayerapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.david.giczi.pillarbasedisplayerapp.MainActivity;
import com.david.giczi.pillarbasedisplayerapp.R;
import com.david.giczi.pillarbasedisplayerapp.databinding.FragmentControlledStkPointBinding;
import com.david.giczi.pillarbasedisplayerapp.service.ControllingSTKPointData;

public class ControlledStkPointFragment extends Fragment {


    private FragmentControlledStkPointBinding fragmentControlledStkPointBinding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        fragmentControlledStkPointBinding = FragmentControlledStkPointBinding.inflate(inflater, container, false);
            MainActivity.MENU.findItem(R.id.controlling_stk_option).setEnabled(false);
            MainActivity.PAGE_COUNTER = 5;
       ControllingSTKPointData controlling = new ControllingSTKPointData();
        return fragmentControlledStkPointBinding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

}
