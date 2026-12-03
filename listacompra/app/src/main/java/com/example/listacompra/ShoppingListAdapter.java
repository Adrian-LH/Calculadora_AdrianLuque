package com.example.listacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Item> lista;

    public ShoppingListAdapter(Context context,
                               ArrayList<Item> lista) {
        this.context = context;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView,
                        ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_shopping, parent, false);
        }

        Item item = lista.get(position);

        ImageView imagen = convertView.findViewById(R.id.imgArticulo);
        TextView nombre = convertView.findViewById(R.id.txtNombre);
        TextView cantidad = convertView.findViewById(R.id.txtCantidad);
        Button eliminar = convertView.findViewById(R.id.btnEliminar);

        imagen.setImageResource(item.getImagen());
        nombre.setText(item.getNombre());
        cantidad.setText("Cantidad: " + item.getCantidad());

        eliminar.setOnClickListener(v -> {
            lista.remove(item);
            notifyDataSetChanged();
        });

        return convertView;
    }
}