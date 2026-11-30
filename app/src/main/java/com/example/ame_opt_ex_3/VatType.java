package com.example.ame_opt_ex_3;

import androidx.annotation.NonNull;

public class VatType {
    private final String rate;   // "21"
    private final String name;   // "General"

    public VatType(String rate, String name) {
        this.rate = rate;
        this.name = name;
    }

    public String getRate() {
        return rate;
    }

    public String getName() {
        return name;
    }

    // Lo que se verá en la lista. El ArrayAdapter llama a toString() automáticamente
    @NonNull
    @Override
    public String toString() {
        return rate + "% - " + name;
    }
}
