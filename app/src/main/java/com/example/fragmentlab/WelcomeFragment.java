package com.example.fragmentlab;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class WelcomeFragment extends Fragment {

    private TextView welcomeText;
    private Button actionButton;

    public WelcomeFragment() {
        super(R.layout.fragment_welcome);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        welcomeText = view.findViewById(R.id.welcomeText);
        actionButton = view.findViewById(R.id.actionButton);

        actionButton.setOnClickListener(v -> welcomeText.setText("Bienvenue dans la nouvelle interface !"));
    }
}