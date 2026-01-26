package com.example.pontooff1.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.pontooff1.entidades.Ponto;

import java.util.List;

@Dao
public interface PontoDao {

    @Insert
    void inserir(Ponto ponto);

    @Query("SELECT * FROM pontos ORDER BY id DESC")
    List<Ponto> listarTodos();

    @Delete
    void deletar(Ponto ponto);
}

