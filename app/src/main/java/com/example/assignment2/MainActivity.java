package com.example.assignment2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.widget.Button;

import com.example.assignment2.fragments.ProfileFragment;
import com.example.assignment2.fragments.SettingsFragment;

public class MainActivity extends AppCompatActivity {

    Button btnSettings, btnProfile;
    Fragment activeFragment;   // Track currently active fragment

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSettings = findViewById(R.id.btnSettings);
        btnProfile = findViewById(R.id.btnProfile);

        // Load default fragment only once
        activeFragment = new SettingsFragment();
        loadFragment(activeFragment);

        // When Settings button is clicked
        btnSettings.setOnClickListener(v -> {
            if (!(activeFragment instanceof SettingsFragment)) {
                activeFragment = new SettingsFragment();
                loadFragment(activeFragment);
            }
        });

        // When Profile button is clicked
        btnProfile.setOnClickListener(v -> {
            if (!(activeFragment instanceof ProfileFragment)) {
                activeFragment = new ProfileFragment();
                loadFragment(activeFragment);
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
