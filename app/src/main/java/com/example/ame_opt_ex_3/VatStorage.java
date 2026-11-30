package com.example.ame_opt_ex_3;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.List;

public class VatStorage {
    private static final String PREFS = "vat_prefs";
    private static final String KEY = "vat_list";
    // Valores por defecto la primera vez que se abre la app
    private static final String DEFAULT = "21|General;10|Reducido;4|Superreducido;0|Exento";

    public static List<VatType> load(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String data = prefs.getString(KEY, DEFAULT);

        List<VatType> list = new ArrayList<>();
        if (data.isEmpty()) {
            return list;
        }
        for (String item : data.split(";")) {
            String[] parts = item.split("\\|", 2);
            if (parts.length == 2) {
                list.add(new VatType(parts[0], parts[1]));
            }
        }
        return list;
    }

    public static void save(Context context, List<VatType> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) sb.append(";");
            sb.append(list.get(i).getRate()).append("|").append(list.get(i).getName());
        }
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        prefs.edit().putString(KEY, sb.toString()).apply();
    }
}