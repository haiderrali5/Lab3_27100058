package com.example.listycitylab3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment {

    interface AddCityDialogListener {
        void addCity(City city);
    }

    private AddCityDialogListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        listener = (AddCityDialogListener) context;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = getLayoutInflater()
                .inflate(R.layout.fragment_add_city, null);

        EditText cityText = view.findViewById(R.id.edit_text_city_text);
        EditText provinceText = view.findViewById(R.id.edit_text_province_text);

        return new AlertDialog.Builder(getContext())
                .setView(view)
                .setTitle("Add a city")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Add", (dialog, which) -> {
                    listener.addCity(
                            new City(
                                    cityText.getText().toString(),
                                    provinceText.getText().toString()
                            )
                    );
                })
                .create();
    }
}
