package org.example.DAO;

import org.example.Conexao;
import org.example.MODEL.Consultas;
import org.example.MODEL.Paciente;

import java.sql.*;

public class ConsultasDAO {

    public void inserirConsulta(Consultas consultas){

        String query = "INSERT INTO Consulta(idMedico, idPaciente, dataConsulta, status)VALUES(?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setInt(1, consultas.getIdMedico());
            stmt.setInt(2, consultas.getIdPaciente());
            stmt.setDate(3, Date.valueOf(consultas.getDataConsulta()));
            stmt.setString(4, consultas.getStatus());
            stmt.executeUpdate();
            System.out.println("Consulta cadastrada com sucesso!!");
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public boolean buscarConsultas(Consultas consulta) {

        String  query = "SELECT id, idMedico, dataConsulta,status FROM Consulta";

        try(Connection conn = Conexao.conectar();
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
}
