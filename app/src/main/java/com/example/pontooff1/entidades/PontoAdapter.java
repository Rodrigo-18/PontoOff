package com.example.pontooff1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pontooff1.R;
import com.example.pontooff1.entidades.Ponto;

import java.util.ArrayList;
import java.util.List;

public class PontoAdapter extends RecyclerView.Adapter<PontoAdapter.ViewHolder> {

    private final List<Ponto> lista;

    public PontoAdapter(List<Ponto> lista) {
        this.lista = lista;
    }

    // Retorna os itens selecionados
    public List<Ponto> getSelecionados() {
        List<Ponto> selecionados = new ArrayList<>();
        for (Ponto p : lista) {
            if (p.isSelecionado()) {
                selecionados.add(p);
            }
        }
        return selecionados;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_ponto, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ponto p = lista.get(position);

        holder.txtPonto.setText(
                "Data: " + p.getData() +
                        "\nEntrada: " + p.getHorarioInicial() +
                        " | Intervalo: " + p.getHorarioIntervalo() +
                        " | Retorno: " + p.getRetornoIntervalo() +
                        " | Saída: " + p.getHorarioSaida()
        );

        // Evita bug de reciclagem
        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setChecked(p.isSelecionado());

        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) ->
                p.setSelecionado(isChecked)
        );
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtPonto;
        CheckBox checkBox;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtPonto = itemView.findViewById(R.id.txtPonto);
            checkBox = itemView.findViewById(R.id.checkSelecionado);
        }
    }
}
