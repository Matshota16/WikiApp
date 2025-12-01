package com.example.wikiver01;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;

import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

public class MapasFragment extends Fragment {

    private SubsamplingScaleImageView mapaView;
    private ImageButton btnIrInicio;

    private Button btnVerItems, btnVerComunidad;

    public MapasFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_mapas, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mapaView = view.findViewById(R.id.mapaView);

        mapaView.setImage(ImageSource.asset("mapaHollow.png"));
        mapaView.setMinimumTileDpi(160);
        mapaView.setPanLimit(SubsamplingScaleImageView.PAN_LIMIT_OUTSIDE);


    }
}