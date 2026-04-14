package com.example.namesautocomplete;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteName;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoCompleteName = findViewById(R.id.autoCompleteName);
        btnConfirm = findViewById(R.id.btnConfirm);

        // 1. Pobranie listy podpowiedzi z zasobów strings.xml
        String[] names = getResources().getStringArray(R.array.names_array);

        // 2. Stworzenie ArrayAdapter
        // simple_dropdown_item_1line to layout zaprojektowany specjalnie
        // pod listy rozwijane AutoCompleteTextView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, names);

        // 3. Podłączenie adaptera do AutoCompleteTextView
        autoCompleteName.setAdapter(adapter);

        // Obsługa przycisku do potwierdzenia wyboru
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedCountry = autoCompleteName.getText().toString();
                Toast.makeText(MainActivity.this,
                        "Wybrano: " + selectedCountry,
                        Toast.LENGTH_SHORT).show();
            }
        });
        autoCompleteName.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> parent, View view,
                                            int position, long id) {
                        String selected = parent.getItemAtPosition(position).toString();
                        Toast.makeText(MainActivity.this,
                                "Wybrano z listy: " + selected,
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }
}