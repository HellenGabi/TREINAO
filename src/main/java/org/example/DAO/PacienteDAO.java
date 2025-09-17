package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.Medico;
import org.example.MODEL.Paciente;

import java.lang.runtime.TemplateRuntime;
import java.net.CookieHandler;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public void inserirPaciente(Paciente paciente){

        String query = "INSERT INTO Paciente(nome, cpf, telefone, endereco)VALUES(?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, paciente.getNome());
            stmt.setString(2, paciente.getCpf());
            stmt.setString(3, paciente.getTelefone());
            stmt.setString(4, paciente.getEndereco());
            stmt.executeUpdate();
            System.out.println("Paciente cadastrado com sucesso!!");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public boolean buscarPacienteporCPF(String cpf) {

    String query = "SELECT cpf FROM Paciente";

    try (Connection conn = Conexao.conectar();
    PreparedStatement stmt = conn.prepareStatement(query)){
        ResultSet rs = stmt.executeQuery();

        while(rs.next()){
            return true;
        }
    }catch (SQLException e){
        e.printStackTrace();
    }
    return false;
    }

    public List<Paciente> listarPacientes() {

        String query = "SELECT id, nome, cpf, telefone, endereco FROM Paciente";

        List<Paciente> listadePacientes = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
                ResultSet rs = stmt.executeQuery();

                while (rs.next()){

                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");
                    String telefone = rs.getString("telefone");
                    String endereco = rs.getString("endereco");
                    var paciente = new Paciente(id, nome, cpf, telefone, endereco);
                    listadePacientes.add(paciente);
                }
            }catch (SQLException e){
            e.printStackTrace();

        }
        return listadePacientes;
        }


    }


