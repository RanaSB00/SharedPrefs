package com.example.assignment2.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.assignment2.R;
import com.example.assignment2.utils.PrefsHelper;

public class ProfileFragment extends Fragment {

    TextView tvUsername, tvEmail, tvPassword;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tvUsername = view.findViewById(R.id.tvUsername);
        tvEmail = view.findViewById(R.id.tvEmail);
        tvPassword = view.findViewById(R.id.tvPassword);

        tvUsername.setText(PrefsHelper.getData(requireContext(), "username"));
        tvEmail.setText(PrefsHelper.getData(requireContext(), "email"));
        tvPassword.setText(PrefsHelper.getData(requireContext(), "password"));
    }
}
