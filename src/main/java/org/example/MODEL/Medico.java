package org.example.MODEL;

public class Medico {

    private int id;
    private String nome;
    private String especializacao;
    private String crm;


    public Medico(int id, String nome, String especializacao, String crm) {
        this.id = id;
        this.nome = nome;
        this.especializacao = especializacao;
        this.crm = crm;
    }

    public Medico(String nome, String especializacao, String crm) {
        this.nome = nome;
        this.especializacao = especializacao;
        this.crm = crm;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }
}
