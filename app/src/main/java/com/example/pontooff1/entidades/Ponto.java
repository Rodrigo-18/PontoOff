package com.example.pontooff1.entidades;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "pontos")
public class Ponto {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String data;
    private String horarioInicial;
    private String horarioIntervalo;
    private String retornoIntervalo;
    private String horarioSaida;

    @Ignore
    private boolean selecionado; // usado apenas na tela

    // --- getters e setters ---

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

    public boolean isSelecionado() {
        return selecionado;
    }

    public void setSelecionado(boolean selecionado) {
        this.selecionado = selecionado;
    }
}
