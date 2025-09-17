package org.example;


import org.example.DAO.ConsultasDAO;
import org.example.DAO.MedicoDAO;
import org.example.DAO.PacienteDAO;
import org.example.MODEL.Consultas;
import org.example.MODEL.Medico;
import org.example.MODEL.Paciente;

import javax.sound.midi.MidiMessage;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        inicio();
        }
        public static void inicio(){
        boolean sair = false;
            System.out.println("---- CONSULTORIO HELLEN ----");
            System.out.println("1 - Cadastrar Médico; ");
            System.out.println("2 - Cadastrar Paciente; ");
            System.out.println("3 - Agendar Consulta; ");
            System.out.println("4 - Realizar Consulta; ");
            System.out.println("5 - Cancelar Consulta; ");
            System.out.println("6 - Gerar Receita; ");
            System.out.println("7 - Registrar Pagamento; ");
            System.out.println("8 - Consultar Histórico de Consultas; ");
            System.out.println("9 - Consultar Receitas; ");
            System.out.println("10 - Consultar Pagamentos; ");
            System.out.println("11 - Consultar Agenda Médica; ");
            System.out.println("0 - Sair; ");
            int opcao = SC.nextInt();
            SC.nextLine();

            switch (opcao){
                case 1:{
                    inserirMedico();
                    break;
                }
                case 2:{
                    inserirPaciente();
                    break;
                }
                case 3:{
                    agendarConsulta();
                    break;
                }
            }
            if(!sair){
                inicio();
            }
        }

    private static void inserirMedico() {

        System.out.println("Cadastro de médico:");
        System.out.println("Digite seu nome: ");
        String nomeMedico = SC.nextLine();
        System.out.println("Digite sua especializacao: ");
        String especialide = SC.nextLine();
        System.out.println("Digite seu CRM: ");
        String CRM = SC.nextLine();

        if(!nomeMedico.isEmpty() && !especialide.isEmpty() && !CRM.isEmpty()){
            var medico = new Medico(nomeMedico,especialide,CRM);
            var dao = new MedicoDAO();

            boolean medicoExiste = dao.buscarMedicoCRM(CRM);

            if(!medicoExiste){
                dao.inserirMedico(medico);
            } else {
                System.out.println("Médico já cadastrado!!");
            }
        } else {
            System.out.println("Insira dados válidos!!");
        }
    }

    private static void inserirPaciente(){
        System.out.println("Cadastrar Paciente: ");
        System.out.println("Digite o nome do paciente: ");
        String nomePaciente = SC.nextLine();
        System.out.println("Digite o CPF do paciente");
        String cpf = SC.nextLine();
        System.out.println("Digite o Telefone do paciente: ");
        String telefone = SC.nextLine();
        System.out.println("Digite o endereço do paciente: ");
        String endereco = SC.nextLine();

        if(!nomePaciente.isEmpty() && !cpf.isEmpty() && !telefone.isEmpty() && !endereco.isEmpty()){
            var paciente = new Paciente(nomePaciente, cpf, telefone, endereco);
            var dao = new PacienteDAO();

            boolean pacienteExiste = dao.buscarPacienteporCPF(cpf);

            if(!pacienteExiste){
                dao.inserirPaciente(paciente);
            } else {
                System.out.println("Paciente já cadastrado!!");
            }
        } else {
            System.out.println("Insira dados válidos!");
        }
    }

    private static void agendarConsulta(){
        System.out.println("Escolha o paciente que deseja: ");

        List<Integer> listarPacientes = new ArrayList<>();
        var dao = new PacienteDAO();
        List<Paciente> opcoesPacientes = dao.listarPacientes();

        for (Paciente paciente : opcoesPacientes){
            System.out.println("Lista de Pacientes: ");
            System.out.println("ID: " + paciente.getId() + " | NOME: " + paciente.getNome() + " | CPF: " + paciente.getCpf() + " | TELEFONE: " + paciente.getTelefone() + " | ENDERECO: " + paciente.getEndereco());
            listarPacientes.add(paciente.getId());
        }
        System.out.println("Digite o ID do paciente que deseja: ");
        int IDpaciente = SC.nextInt();
        SC.nextLine();

        if(listarPacientes.contains(IDpaciente)){
            List<Integer> listarMedico = new ArrayList<>();
            var daome = new MedicoDAO();
            List<Medico> opcoesMedicos = daome.listarMedicos();

            for(Medico medico : opcoesMedicos){
                System.out.println("Lista de Médicos: ");
                System.out.println("ID: " + medico.getId() + " | NOME: " + medico.getNome() + " | ESPECIALIZAÇÃO: " + medico.getEspecializacao() + " | CRM: " + medico.getCrm());
                listarMedico.add(medico.getId());
            }
            System.out.println("Digite o ID do médico que deseja: ");
            int IDmedico = SC.nextInt();
            SC.nextLine();

            if(listarMedico.contains(IDmedico)){
                var daoCo  = new ConsultasDAO();
                var consulta = new Consultas(IDmedico, IDpaciente, LocalDate.now(), "AGENDADA");
                boolean consultaExiste = daoCo.buscarConsultas(consulta);

                if(!consultaExiste){
                    daoCo.inserirConsulta(consulta);
                } else {
                    System.out.println(" Consulta já está agendada");
                }
            } else {
                System.out.println(" Insira dados validos");
            }

        }



    }



}
