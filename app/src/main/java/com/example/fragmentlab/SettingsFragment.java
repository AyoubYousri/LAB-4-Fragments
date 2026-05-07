package com.example.fragmentlab;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

public class SettingsFragment extends Fragment {

    private TextView statusLabel;
    private SeekBar intensityBar;
    private int intensityValue = 0;
    private static final String STATE_INTENSITY = "intensity";

    public SettingsFragment() {
        super(R.layout.fragment_settings);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        statusLabel = view.findViewById(R.id.statusLabel);
        intensityBar = view.findViewById(R.id.intensityBar);

        if (savedInstanceState != null) {
            intensityValue = savedInstanceState.getInt(STATE_INTENSITY, 0);
            intensityBar.setProgress(intensityValue);
            statusLabel.setText("Niveau : " + intensityValue + "%");
        }

        intensityBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                intensityValue = progress;
                statusLabel.setText("Niveau : " + progress + "%");
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_INTENSITY, intensityValue);
    }
}