package com.example.pontooff1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pontooff1.database.AppDatabase;
import com.example.pontooff1.entidades.Ponto;

import java.util.List;

public class HistoricoActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    com.example.pontooff1.PontoAdapter adapter;
    Button btnExcluir;

    AppDatabase db;
    List<Ponto> lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);

        recyclerView = findViewById(R.id.recyclerPontos);
        btnExcluir = findViewById(R.id.btnExcluir); // 🔴 botão do layout

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);
        lista = db.pontoDao().listarTodos();

        adapter = new com.example.pontooff1.PontoAdapter(lista);
        recyclerView.setAdapter(adapter);

        // 🔥 BOTÃO EXCLUIR SELECIONADOS
        btnExcluir.setOnClickListener(v -> {

            List<Ponto> selecionados = adapter.getSelecionados();

            if (selecionados.isEmpty()) {
                Toast.makeText(this,
                        "Nenhum item selecionado",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // REMOVE DO BANCO
            for (Ponto p : selecionados) {
                db.pontoDao().deletar(p);
            }

            // REMOVE DA LISTA
            lista.removeAll(selecionados);

            // ATUALIZA A TELA
            adapter.notifyDataSetChanged();

            Toast.makeText(this,
                    "Itens excluídos com sucesso",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
