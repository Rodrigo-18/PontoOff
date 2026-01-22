package com.example.pontooff1.entidades;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PontoAdapter extends RecyclerView.Adapter<PontoAdapter.ViewHolder> {

    List<Ponto> lista;

    public PontoAdapter(List<Ponto> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ponto r = lista.get(position);

        holder.text1.setText("Data: " + r.data);
        holder.text2.setText(
                "Entrada: " + r.horarioInicial +
                        " | Intervalo: " + r.horarioIntervalo +
                        " | Retorno: " + r.retornoIntervalo +
                        " | Saída: " + r.horarioSaida
        );
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView text1, text2;

        ViewHolder(View itemView) {
            super(itemView);
            text1 = itemView.findViewById(android.R.id.text1);
            text2 = itemView.findViewById(android.R.id.text2);
        }
    }
}