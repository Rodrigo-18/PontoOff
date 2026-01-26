package com.example.pontooff1;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pontooff1.database.AppDatabase;
import com.example.pontooff1.entidades.Ponto;

import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etHorario, etHorario2, etHorario3, etHorario4, editTextDate;
    private Button btnSalvar, btnVerificar;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // REFERÊNCIAS
        etHorario = findViewById(R.id.etHorario);
        etHorario2 = findViewById(R.id.etHorario2);
        etHorario3 = findViewById(R.id.etHorario3);
        etHorario4 = findViewById(R.id.etHorario4);
        editTextDate = findViewById(R.id.editTextDate);

        btnSalvar = findViewById(R.id.btnSalvar);
        btnVerificar = findViewById(R.id.btnVerificar);

        prefs = getSharedPreferences("ponto_offline", MODE_PRIVATE);

        configurarTimePicker(etHorario);
        configurarTimePicker(etHorario2);
        configurarTimePicker(etHorario3);
        configurarTimePicker(etHorario4);

        configurarMascaraData();

        // BOTÃO SALVAR
        btnSalvar.setOnClickListener(v -> salvarPonto());

        // BOTÃO VERIFICAR
        btnVerificar.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, HistoricoActivity.class))
        );
    }

    // ================= TIME PICKER =================
    private void configurarTimePicker(EditText editText) {
        editText.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hora = calendar.get(Calendar.HOUR_OF_DAY);
            int minuto = calendar.get(Calendar.MINUTE);

            new TimePickerDialog(
                    MainActivity.this,
                    (view, hourOfDay, minute) -> {
                        String horario = String.format(
                                Locale.getDefault(),
                                "%02d:%02d",
                                hourOfDay,
                                minute
                        );
                        editText.setText(horario);
                    },
                    hora,
                    minuto,
                    true
            ).show();
        });
    }

    // ================= MÁSCARA DATA =================
    private void configurarMascaraData() {
        editTextDate.addTextChangedListener(new TextWatcher() {
            private boolean isUpdating;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (isUpdating) {
                    isUpdating = false;
                    return;
                }

                String texto = s.toString().replaceAll("[^\\d]", "");
                StringBuilder formatado = new StringBuilder();

                int tamanho = texto.length();
                if (tamanho > 8) tamanho = 8;

                for (int i = 0; i < tamanho; i++) {
                    if (i == 2 || i == 4) formatado.append("/");
                    formatado.append(texto.charAt(i));
                }

                isUpdating = true;
                editTextDate.setText(formatado.toString());
                editTextDate.setSelection(formatado.length());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    // ================= SALVAR =================
    private void salvarPonto() {
        String h1 = etHorario.getText().toString().trim();
        String h2 = etHorario2.getText().toString().trim();
        String h3 = etHorario3.getText().toString().trim();
        String h4 = etHorario4.getText().toString().trim();
        String data = editTextDate.getText().toString().trim();

        if (h1.isEmpty() || h2.isEmpty() || h3.isEmpty() || h4.isEmpty() || data.length() != 10) {
            Toast.makeText(this,
                    "Informe todos os horários e a data válida",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        AppDatabase db = AppDatabase.getInstance(this);

        Ponto ponto = new Ponto();
        ponto.setData(data);
        ponto.setHorarioInicial(h1);
        ponto.setHorarioIntervalo(h2);
        ponto.setRetornoIntervalo(h3);
        ponto.setHorarioSaida(h4);

        db.pontoDao().inserir(ponto);

        Intent intent = new Intent(this, ResumoActivity.class);
        intent.putExtra("horario1", h1);
        intent.putExtra("horario2", h2);
        intent.putExtra("horario3", h3);
        intent.putExtra("horario4", h4);
        intent.putExtra("data", data);
        startActivity(intent);
    }
}
