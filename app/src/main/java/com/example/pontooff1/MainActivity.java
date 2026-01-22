package com.example.pontooff1;

import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pontooff1.database.AppDatabase;
import com.example.pontooff1.entidades.Ponto;

import java.util.Calendar;
import java.util.Locale;


public class MainActivity extends AppCompatActivity {

    private EditText etHorario;
    private EditText etHorario2;
    private EditText ethorario3;
    private EditText ethorario4;
    private EditText editTextDate;
    private Button btnSalvar, btnVerificar;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etHorario = findViewById(R.id.etHorario);
        etHorario2 = findViewById(R.id.etHorario2);
        ethorario3 = findViewById(R.id.etHorario3);
        ethorario4 = findViewById(R.id.etHorario4);
        editTextDate = findViewById(R.id.editTextDate);

        btnSalvar = findViewById(R.id.btnSalvar);
        btnVerificar = findViewById(R.id.btnVerificar);

        prefs = getSharedPreferences("ponto_offline", MODE_PRIVATE);
        etHorario.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int hora = calendar.get(Calendar.HOUR_OF_DAY);
            int minuto = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (view, hourOfDay, minute) -> {
                        String horario = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                        etHorario.setText(horario);
                    },
                    hora,
                    minuto,
                    true
            );

            timePickerDialog.show();
        });
        etHorario2.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int hora = calendar.get(Calendar.HOUR_OF_DAY);
            int minuto = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (view, hourOfDay, minute) -> {
                        String horario = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                        etHorario2.setText(horario);
                    },
                    hora,
                    minuto,
                    true
            );

            timePickerDialog.show();
        });
        ethorario3.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int hora = calendar.get(Calendar.HOUR_OF_DAY);
            int minuto = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (view, hourOfDay, minute) -> {
                        String horario = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                        ethorario3.setText(horario);
                    },
                    hora,
                    minuto,
                    true
            );

            timePickerDialog.show();
        });
        ethorario4.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();
            int hora = calendar.get(Calendar.HOUR_OF_DAY);
            int minuto = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (view, hourOfDay, minute) -> {
                        String horario = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute);
                        ethorario4.setText(horario);
                    },
                    hora,
                    minuto,
                    true
            );

            timePickerDialog.show();
        });
        //botão salvar
        btnSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String h1 = etHorario.getText().toString().trim();
                String h2 = etHorario2.getText().toString().trim();
                String h3 = ethorario3.getText().toString().trim();
                String h4 = ethorario4.getText().toString().trim();
                String data = editTextDate.getText().toString().trim();

                // VALIDAÇÃO
                if (h1.isEmpty() || h2.isEmpty() || h3.isEmpty() || h4.isEmpty() || data.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Informe todos os horários e a data",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                AppDatabase db = AppDatabase.getInstance(MainActivity.this);

                Ponto ponto = new Ponto();
                ponto.data = data;
                ponto.horarioInicial = h1;
                ponto.horarioIntervalo = h2;
                ponto.retornoIntervalo = h3;
                ponto.horarioSaida = h4;

                db.pontoDao().inserir(ponto);

                // ABRE NOVA TELA
                Intent intent = new Intent(MainActivity.this, ResumoActivity.class);
                intent.putExtra("horario1", h1);
                intent.putExtra("horario2", h2);
                intent.putExtra("horario3", h3);
                intent.putExtra("horario4", h4);
                intent.putExtra("data", data);
                startActivity(intent);
            }
        });

        // BOTÃO VERIFICAR
        btnVerificar.setOnClickListener(view -> {
            startActivity(new Intent(MainActivity.this, HistoricoActivity.class));
        });
}}