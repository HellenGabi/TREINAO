package org.example.MODEL;

import java.time.LocalDate;

public class Pagamentos {

    private int id;
    private int idConsulta;
    private double valor;
    private LocalDate dataPagamento;
    private String status;

    public Pagamentos(int id, int idConsulta, double valor, LocalDate dataPagamento, String status) {
        this.id = id;
        this.idConsulta = idConsulta;
        this.valor = valor;
        this.dataPagamento = dataPagamento;
        this.status = status;
    }

    public Pagamentos(int idConsulta, double valor, LocalDate dataPagamento, String status) {
        this.idConsulta = idConsulta;
        this.valor = valor;
        this.dataPagamento = dataPagamento;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdConsulta() {
        return idConsulta;
    }

    public void setIdConsulta(int idConsulta) {
        this.idConsulta = idConsulta;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDate dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
