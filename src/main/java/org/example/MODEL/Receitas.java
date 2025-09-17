package org.example.MODEL;

import java.time.LocalDate;

public class Receitas {

    private int id;
    private int idConsultas;
    private String descricao;
    private LocalDate dataEmissao;

    public Receitas(int id, int idConsultas, String descricao, LocalDate dataEmissao) {
        this.id = id;
        this.idConsultas = idConsultas;
        this.descricao = descricao;
        this.dataEmissao = dataEmissao;
    }

    public Receitas(int idConsultas, String descricao, LocalDate dataEmissao) {
        this.idConsultas = idConsultas;
        this.descricao = descricao;
        this.dataEmissao = dataEmissao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdConsultas() {
        return idConsultas;
    }

    public void setIdConsultas(int idConsultas) {
        this.idConsultas = idConsultas;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
    }
}
