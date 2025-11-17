package com.example.alisha0180_a2;


import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class Fragment02 extends Fragment {

    TextView tvUser, tvEmail, tvPass;

    public Fragment02() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_02, container, false);

        tvUser = view.findViewById(R.id.tv_username);
        tvEmail = view.findViewById(R.id.tv_email);
        tvPass = view.findViewById(R.id.tv_password);

        loadPreferences(); // Load saved data

        return view;
    }

    private void loadPreferences() {
        SharedPreferences sp = getActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE);

        tvUser.setText("Username: " + sp.getString("username", "Not set"));
        tvEmail.setText("Email: " + sp.getString("email", "Not set"));
        tvPass.setText("Password: " + sp.getString("password", "Not set"));
    }
}
