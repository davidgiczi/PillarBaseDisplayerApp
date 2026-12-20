package com.david.giczi.pillarbasedisplayerapp.fragments;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.david.giczi.pillarbasedisplayerapp.MainActivity;
import com.david.giczi.pillarbasedisplayerapp.R;
import com.david.giczi.pillarbasedisplayerapp.databinding.FragmentControlledStkPointBinding;
import com.david.giczi.pillarbasedisplayerapp.service.ControllingSTKPointData;
import com.david.giczi.pillarbasedisplayerapp.service.STKPoint;

public class ControlledStkPointFragment extends Fragment {


    private FragmentControlledStkPointBinding fragmentControlledStkPointBinding;
    private ControllingSTKPointData controlling;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        this.fragmentControlledStkPointBinding =
                FragmentControlledStkPointBinding.inflate(inflater, container, false);

            MainActivity.MENU.findItem(R.id.controlling_stk_option).setEnabled(false);
            MainActivity.PAGE_COUNTER = 5;
         try {
             this.controlling = new ControllingSTKPointData(
                     ((MainActivity) requireActivity()).stkPointIdType,
                     ((MainActivity) requireActivity()).stkPointIdValue);
         } catch (Exception e) {
             Toast.makeText(requireActivity(), "Az elméleti és a kitűzött pontok nem párosíthatók.",
                     Toast.LENGTH_LONG).show();
             Navigation.findNavController(requireActivity(), R.id.nav_host_fragment_content_main)
             .navigate(R.id.action_ControlledStkPointFragment_to_DataFragment);

             return fragmentControlledStkPointBinding.getRoot();
         }
         displaySTKData();
        return fragmentControlledStkPointBinding.getRoot();
    }

    private void displaySTKData(){
        for (STKPoint stkPoint : controlling.parsedDataList) {
            LinearLayout stkData = new LinearLayout(getContext());
            stkData.setOrientation(LinearLayout.HORIZONTAL);
            stkData.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT));
            TextView pointId = new TextView(getContext());
            pointId.setTextColor(Color.BLACK);
            pointId.setTextSize(20F);
            pointId.setTypeface(Typeface.create("sans-serif-light", Typeface.BOLD));
            pointId.setWidth(300);
            pointId.setPadding(10, 20, 10, 20);
            pointId.setText(stkPoint.getTeoPoint().getPointID());
            stkData.addView(pointId);
            TextView deltaDistance = new TextView(getContext());
            deltaDistance.setTextColor(Color.BLACK);
            deltaDistance.setTextSize(20F);
            deltaDistance.setTypeface(Typeface.create("sans-serif-light", Typeface.BOLD));
            deltaDistance.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
            deltaDistance.setWidth(300);
            deltaDistance.setPadding(30, 20, 10, 20);
            deltaDistance.setText(controlling.getDeltaDistanceData(stkPoint));
            stkData.addView(deltaDistance);
            TextView linearDifference = new TextView(getContext());
            linearDifference.setTextSize(20F);
            linearDifference.setTypeface(Typeface.create("sans-serif-light", Typeface.BOLD));
            linearDifference.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
            linearDifference.setWidth(400);
            linearDifference.setPadding(10, 20, 0, 20);
            linearDifference.setText(controlling.getLinearDifferenceData(stkPoint));
            if(Math.abs(controlling.valueE) < 0.4){
                linearDifference.setTextColor(ContextCompat.getColor(requireContext(), R.color.green));
            }
            else{
                linearDifference.setTextColor(Color.RED);
            }
            stkData.addView(linearDifference);
            fragmentControlledStkPointBinding.controlledPointStore.addView(stkData);
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        fragmentControlledStkPointBinding = null;
    }

}
