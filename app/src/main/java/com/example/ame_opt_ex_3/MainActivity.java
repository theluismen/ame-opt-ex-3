package com.example.ame_opt_ex_3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editPrice;
    private EditText editVat;
    private TextView textResult;
    private Button buttonCalculate;
    private Button buttonEditVat;
    private ListView listVat;

    private List<VatType> vatList = new ArrayList<>();
    private ArrayAdapter<VatType> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editPrice = findViewById(R.id.editPrice);
        editVat = findViewById(R.id.editVat);
        textResult = findViewById(R.id.textResult);
        buttonCalculate = findViewById(R.id.buttonCalculate);
        buttonEditVat = findViewById(R.id.buttonEditVat);
        listVat = findViewById(R.id.listVat);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, vatList);
        listVat.setAdapter(adapter);

        // Al pulsar una fila, su valor pasa al campo del IVA
        listVat.setOnItemClickListener((parent, view, position, id) ->
                editVat.setText(vatList.get(position).getRate())
        );

        buttonCalculate.setOnClickListener(v -> calculateVat());

        // Abrir la segunda pantalla
        buttonEditVat.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, VatEditorActivity.class))
        );
    }

    // Se ejecuta cada vez que esta pantalla vuelve a verse (también al volver del editor)
    @Override
    protected void onResume() {
        super.onResume();
        vatList.clear();
        vatList.addAll(VatStorage.load(this));
        adapter.notifyDataSetChanged();
    }

    private void calculateVat() {
        String priceText = editPrice.getText().toString().trim().replace(',', '.');
        String vatText = editVat.getText().toString().trim().replace(',', '.');

        if (priceText.isEmpty() || vatText.isEmpty()) {
            Toast.makeText(this, "Rellena el precio y el IVA", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double price = Double.parseDouble(priceText);
            double vat = Double.parseDouble(vatText);

            double total = price + (price * vat / 100);
            textResult.setText(String.format("%.2f", total));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Introduce números válidos", Toast.LENGTH_SHORT).show();
        }
    }
}