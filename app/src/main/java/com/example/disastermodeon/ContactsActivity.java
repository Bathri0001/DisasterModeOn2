package com.example.disastermodeon;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ContactsActivity extends AppCompatActivity {

    EditText contactInput;
    Button addButton;
    ListView contactListView;

    ArrayAdapter<String> adapter;
    ArrayList<String> contactList;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        // Match IDs from XML
        contactInput = findViewById(R.id.contactInput);
        addButton = findViewById(R.id.addButton);
        contactListView = findViewById(R.id.contactListView);

        prefs = getSharedPreferences("contacts", MODE_PRIVATE);

        // Load saved contacts
        Set<String> saved = prefs.getStringSet("numbers", new HashSet<>());
        contactList = new ArrayList<>(saved);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, contactList);
        contactListView.setAdapter(adapter);

        // Add contact
        addButton.setOnClickListener(v -> {
            String number = contactInput.getText().toString().trim();
            if (!number.isEmpty() && !contactList.contains(number)) {
                contactList.add(number);
                saveContacts();
                adapter.notifyDataSetChanged();
                contactInput.setText("");
                Toast.makeText(this, "Contact added", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Enter a valid number", Toast.LENGTH_SHORT).show();
            }
        });

        // Long click to delete
        contactListView.setOnItemLongClickListener((parent, view, position, id) -> {
            String removed = contactList.remove(position);
            saveContacts();
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Removed: " + removed, Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void saveContacts() {
        Set<String> set = new HashSet<>(contactList);
        prefs.edit().putStringSet("numbers", set).apply();
    }
}
