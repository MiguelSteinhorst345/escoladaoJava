/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.escola.app;
import br.com.escola.model.Aluno;
import br.com.escola.dao.AlunoDao;

import java.util.Scanner;
/**
 *
 * @author MIGUELSTEINHORST
 */
// Responsabilidade: usar DAO e receber dados do usuario
public class Main {
    public static void main(String[] args) {
        // Scanner = entrada de dados (nosso prompt pro java)
        Scanner scanner = new Scanner(System.in);
        // DAO = quem conversa com o banco
        AlunoDAO dao = new AlunoDAO();
    
       System.out.println("Quantos alunos deseja cadastrar?");
       int quantidade = scanner.nextInt();
    scanner.nextLine();
    
    // Loop para cadastrar alunos
    for(int i = 1; i <= quantidade; i++ ) {
        System.out.println("Digite o nome do aluno" + i + ":");
        String nome = scanner.nextLine();
        // Cria o aluno (Model) 
        Aluno aluno = new Aluno(nome);
        // Envia para o DAO salvar no banco 
        dao.cadastrar(aluno);
        // Lista os alunos cadastrados
        System.out.println("n=== ALUNOS CADASTRADOS ===");
        dao.listar().forEach(aluno -> {
            System.out.println(aluno.getId() + " - " + aluno.getNome());
        });
        scanner.close();
    }
    }
}
