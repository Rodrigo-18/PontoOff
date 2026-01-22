package com.example.pontooff1.entidades;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "pontos")
public class Ponto {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String data;
    public String horarioInicial;
    public String horarioIntervalo;
    public String retornoIntervalo;
    public String horarioSaida;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHorarioInicial() {
        return horarioInicial;
    }

    public void setHorarioInicial(String horarioInicial) {
        this.horarioInicial = horarioInicial;
    }

    public String getHorarioIntervalo() {
        return horarioIntervalo;
    }

    public void setHorarioIntervalo(String horarioIntervalo) {
        this.horarioIntervalo = horarioIntervalo;
    }

    public String getRetornoIntervalo() {
        return retornoIntervalo;
    }

    public void setRetornoIntervalo(String retornoIntervalo) {
        this.retornoIntervalo = retornoIntervalo;
    }

    public String getHorarioSaida() {
        return horarioSaida;
    }

    public void setHorarioSaida(String horarioSaida) {
        this.horarioSaida = horarioSaida;
    }
}
