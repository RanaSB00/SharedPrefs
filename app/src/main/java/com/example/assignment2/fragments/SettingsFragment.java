package com.example.assignment2.fragments;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.assignment2.R;
import com.example.assignment2.utils.PrefsHelper;

public class SettingsFragment extends Fragment {

    EditText etUsername, etEmail, etPassword;
    Button btnSave, btnReset;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        etUsername = view.findViewById(R.id.etUsername);
        etEmail = view.findViewById(R.id.etEmail);
        etPassword = view.findViewById(R.id.etPassword);
        btnSave = view.findViewById(R.id.btnSave);
        btnReset = view.findViewById(R.id.btnReset);

        // load data
        etUsername.setText(PrefsHelper.getData(getContext(), "username"));
        etEmail.setText(PrefsHelper.getData(getContext(), "email"));
        etPassword.setText(PrefsHelper.getData(getContext(), "password"));

        btnSave.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (user.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(getContext(), "All fields required!", Toast.LENGTH_SHORT).show();
                return;
            }

            PrefsHelper.saveData(getContext(), "username", user);
            PrefsHelper.saveData(getContext(), "email", email);
            PrefsHelper.saveData(getContext(), "password", password);

            Toast.makeText(getContext(), "Saved!", Toast.LENGTH_SHORT).show();
        });

        btnReset.setOnClickListener(v -> {
            PrefsHelper.clearAll(getContext());
            etUsername.setText("");
            etEmail.setText("");
            etPassword.setText("");

            Toast.makeText(getContext(), "Preferences Reset!", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
