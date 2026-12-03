package com.example.listacompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private EditText edtNombre, edtCantidad;
    private Spinner spinner;

    private ArrayList<Item> lista;
    private ShoppingListAdapter adapter;

    private String[] nombres = {
            "Manzana", "Leche", "Pan", "Huevos", "Otro artículo"
    };

    private int[] imagenes = {
            R.drawable.manzana,
            R.drawable.leche,
            R.drawable.pan,
            R.drawable.huevos,
            R.drawable.producto
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listViewCompra);
        edtNombre = findViewById(R.id.edtNombre);
        edtCantidad = findViewById(R.id.edtCantidad);
        spinner = findViewById(R.id.spinnerArticulos);

        Button btnAgregar = findViewById(R.id.btnAgregar);

        // Configurar ListView
        lista = new ArrayList<>();
        adapter = new ShoppingListAdapter(this, lista);
        listView.setAdapter(adapter);

        // Configurar Spinner
        SpinnerAdapter spinnerAdapter =
                new SpinnerAdapter(this, nombres, imagenes);

        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view, int position,
                                               long id) {

                        if (position == nombres.length - 1) {
                            edtNombre.setText("");
                        } else {
                            edtNombre.setText(nombres[position]);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        // Botón añadir
        btnAgregar.setOnClickListener(v -> agregarArticulo());

        // Registrar menú contextual
        registerForContextMenu(listView);
    }

    private void agregarArticulo() {

        String nombre = edtNombre.getText().toString().trim();
        String textoCantidad = edtCantidad.getText().toString().trim();

        if (nombre.isEmpty() || textoCantidad.isEmpty()) {
            Toast.makeText(this, "Rellena todos los campos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad;

        try {
            cantidad = Integer.parseInt(textoCantidad);
        } catch (NumberFormatException e) {
            edtCantidad.setError("Cantidad no válida");
            return;
        }

        if (cantidad <= 0) {
            edtCantidad.setError("Introduce una cantidad positiva");
            return;
        }

        int imagen = R.drawable.producto;

        for (int i = 0; i < nombres.length; i++) {
            if (nombre.equalsIgnoreCase(nombres[i])) {
                imagen = imagenes[i];
                break;
            }
        }

        lista.add(new Item(nombre, cantidad, imagen));

        adapter.notifyDataSetChanged();

        edtCantidad.setText("");
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Opciones del artículo");
        menu.add(0, 1, 0, "Añadir");
        menu.add(0, 2, 0, "Eliminar");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo)
                        item.getMenuInfo();

        if (item.getItemId() == 1) {

            agregarArticulo();
            return true;

        } else if (item.getItemId() == 2) {

            lista.remove(info.position);
            adapter.notifyDataSetChanged();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}