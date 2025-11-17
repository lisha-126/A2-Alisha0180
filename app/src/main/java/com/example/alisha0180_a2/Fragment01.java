package com.example.alisha0180_a2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Fragment01 extends Fragment {

    EditText etUser, etEmail, etPassword;
    Button btnSave, btnReset;

    public Fragment01() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_01, container, false);

        etUser = view.findViewById(R.id.et_username);
        etEmail = view.findViewById(R.id.et_email);
        etPassword = view.findViewById(R.id.et_password);
        btnSave = view.findViewById(R.id.btn_save);
        btnReset = view.findViewById(R.id.btn_reset);

        loadPreferences(); // Load saved data

        btnSave.setOnClickListener(v -> savePreferences());
        btnReset.setOnClickListener(v -> resetPreferences());

        return view;
    }

    private void savePreferences() {
        String username = etUser.getText().toString();
        String email = etEmail.getText().toString();
        String pass = etPassword.getText().toString();

        if (username.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill all fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences sp = getActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("username", username);
        editor.putString("email", email);
        editor.putString("password", pass);
        editor.apply();

        Toast.makeText(getActivity(), "Preferences Saved!", Toast.LENGTH_SHORT).show();
    }

    private void resetPreferences() {
        SharedPreferences sp = getActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.clear();
        editor.apply();

        etUser.setText("");
        etEmail.setText("");
        etPassword.setText("");

        Toast.makeText(getActivity(), "Preferences Reset!", Toast.LENGTH_SHORT).show();
    }

    private void loadPreferences() {
        SharedPreferences sp = getActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE);
        etUser.setText(sp.getString("username", ""));
        etEmail.setText(sp.getString("email", ""));
        etPassword.setText(sp.getString("password", ""));
    }
}
