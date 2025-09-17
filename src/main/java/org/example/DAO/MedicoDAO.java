package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.Medico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    public void inserirMedico(Medico medico){

        String query = "INSERT INTO Medico (nome, especializacao, crm) VALUES (?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getEspecializacao());
            stmt.setString(3, medico.getCrm());
            stmt.executeUpdate();

            System.out.println("Médico cadastrado com sucesso!!");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }


    public boolean buscarMedicoCRM(String crm) {

        String query = "SELECT crm FROM Medico WHERE crm = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, crm);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Medico> listarMedicos() {

        String query = "SELECT id, nome, especializacao, crm FROM Medico";

        List<Medico> listadeMedico = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){

                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String especializacao = rs.getString("especializacao");
                String crm = rs.getString("crm");
                var medico = new Medico(id, nome, especializacao, crm);
                listadeMedico.add(medico);
            }
        }catch (SQLException e){
            e.printStackTrace();

        }
        return listadeMedico;
    }
}

