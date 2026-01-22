package com.example.pontooff1;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResumoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumo);

        TextView tvResumo = findViewById(R.id.tvResumo);

        // Recebe os dados
        String h1 = getIntent().getStringExtra("horario1");
        String h2 = getIntent().getStringExtra("horario2");
        String h3 = getIntent().getStringExtra("horario3");
        String h4 = getIntent().getStringExtra("horario4");
        String data = getIntent().getStringExtra("data");

        String texto =
                "Data: " + data +
                        "\n\nHorário Inicial: " + h1 +
                        "\nHorário Intervalo: " + h2 +
                        "\nRetorno Intervalo: " + h3 +
                        "\nHorário Saída: " + h4;

        tvResumo.setText(texto);
    }
}