package org.example.MODEL;

import java.time.LocalDate;

public class Consultas {

    private int id;
    private int idMedico;
    private int idPaciente;
    private LocalDate dataConsulta;
    private String status;

    public Consultas(int id, int idMedico, int idPaciente, LocalDate dataConsulta, String status) {
        this.id = id;
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.dataConsulta = dataConsulta;
        this.status = status;
    }

    public Consultas(int idMedico, int idPaciente, LocalDate dataConsulta, String status) {
        this.idMedico = idMedico;
        this.idPaciente = idPaciente;
        this.dataConsulta = dataConsulta;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public LocalDate getDataConsulta() {
        return dataConsulta;
    }

    public void setDataConsulta(LocalDate dataConsulta) {
        this.dataConsulta = dataConsulta;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
