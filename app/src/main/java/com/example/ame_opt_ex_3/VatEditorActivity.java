package com.example.ame_opt_ex_3;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class VatEditorActivity extends AppCompatActivity {

    private List<VatType> vatList;
    private ArrayAdapter<VatType> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vat_editor);

        EditText editNewRate = findViewById(R.id.editNewRate);
        EditText editNewName = findViewById(R.id.editNewName);
        Button buttonAdd = findViewById(R.id.buttonAdd);
        ListView listEditor = findViewById(R.id.listEditor);

        // Cargamos lo guardado y lo enchufamos al ListView
        vatList = VatStorage.load(this);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, vatList);
        listEditor.setAdapter(adapter);

        // AÑADIR
        buttonAdd.setOnClickListener(v -> {
            String rate = editNewRate.getText().toString().trim().replace(',', '.');
            // Quitamos los símbolos que usamos como separadores al guardar
            String name = editNewName.getText().toString().trim()
                    .replace(";", " ").replace("|", " ");

            if (rate.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Rellena los dos campos", Toast.LENGTH_SHORT).show();
                return;
            }
            try {
                Double.parseDouble(rate);   // solo para comprobar que es un número
            } catch (NumberFormatException e) {
                Toast.makeText(this, "El IVA debe ser un número", Toast.LENGTH_SHORT).show();
                return;
            }

            vatList.add(new VatType(rate, name));
            VatStorage.save(this, vatList);
            adapter.notifyDataSetChanged();   // "la lista ha cambiado, redibújala"
            editNewRate.setText("");
            editNewName.setText("");
        });

        // BORRAR (pulsación larga)
        listEditor.setOnItemLongClickListener((parent, view, position, id) -> {
            vatList.remove(position);
            VatStorage.save(this, vatList);
            adapter.notifyDataSetChanged();
            return true;   // true = "ya he gestionado el evento"
        });
    }
}