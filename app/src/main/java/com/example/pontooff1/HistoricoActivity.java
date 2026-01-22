package com.example.pontooff1;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pontooff1.database.AppDatabase;
import com.example.pontooff1.entidades.Ponto;
import com.example.pontooff1.entidades.PontoAdapter;

import java.util.List;

public class HistoricoActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    PontoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);

        recyclerView = findViewById(R.id.recyclerHistorico);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        AppDatabase db = AppDatabase.getInstance(this);
        List<Ponto> lista = db.pontoDao().listarTodos();

        adapter = new PontoAdapter(lista);
        recyclerView.setAdapter(adapter);
    }
}
