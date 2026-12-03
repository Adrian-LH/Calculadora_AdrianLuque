package com.example.tema5;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ListView listado = findViewById(R.id.ListView);

        Datos[] datos = new Datos[]{
                    new Datos("Linea principal 1", "Linea inferior 1"),
                    new Datos("Linea principal 2", "Linea inferior 2"),
                    new Datos("Linea principal 3", "Linea inferior 3"),
                    new Datos("Linea principal 4", "Linea inferior 4")
            };
        Adaptador miAdaptador  = new Adaptador(this, datos);
        listado.setAdapter(miAdaptador);
    }
}