package com.example.offlinenotesapp1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnAdd;
    ArrayList<String> notes;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);

        loadNotes();

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddNoteActivity.class))
        );

        listView.setOnItemClickListener((a, b, pos, id) -> {
            Intent i = new Intent(this, AddNoteActivity.class);
            i.putExtra("pos", pos);
            i.putExtra("note", notes.get(pos));
            startActivity(i);
        });
    }

    void loadNotes() {
        SharedPreferences sp = getSharedPreferences("notes", MODE_PRIVATE);
        String data = sp.getString("list", "");

        notes = new ArrayList<>();
        if (!data.isEmpty())
            notes.addAll(Arrays.asList(data.split(";;")));

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, notes);

        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }
}
