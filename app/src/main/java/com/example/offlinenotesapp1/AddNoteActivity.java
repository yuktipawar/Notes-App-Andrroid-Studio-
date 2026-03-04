package com.example.offlinenotesapp1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class AddNoteActivity extends AppCompatActivity {

    EditText etNote;
    Button btnSave;
    int pos = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        etNote = findViewById(R.id.etNote);
        btnSave = findViewById(R.id.btnSave);

        if (getIntent().hasExtra("note")) {
            etNote.setText(getIntent().getStringExtra("note"));
            pos = getIntent().getIntExtra("pos", -1);
        }

        btnSave.setOnClickListener(v -> saveNote());
    }

    void saveNote() {
        SharedPreferences sp = getSharedPreferences("notes", MODE_PRIVATE);
        String data = sp.getString("list", "");

        ArrayList<String> list = new ArrayList<>();
        if (!data.isEmpty())
            list.addAll(Arrays.asList(data.split(";;")));

        if (pos == -1)
            list.add(etNote.getText().toString());
        else
            list.set(pos, etNote.getText().toString());

        sp.edit().putString("list", TextUtils.join(";;", list)).apply();
        finish();
    }
}
