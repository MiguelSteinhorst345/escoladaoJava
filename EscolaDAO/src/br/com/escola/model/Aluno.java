/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.escola.model;

/**
 *
 * @author MIGUELSTEINHORST
 */

// Responsabilidade:  representar os dados da tabela alunos
public class Aluno {
    // Colunas da tabela
    private int id;
    private String nome;
    // Construtor vazio (util em varios casos)
    public Aluno(){
        
    }
    // Construtor para criar um aluno novo (sem id ainda)
    public Aluno (String nome){
        this.nome = nome;
    }
    // Construtor para quando vem do banco (já tem o id)
    public Aluno(int id, String nome){
        this.id= id;
        this.nome = nome;
    }
    // Getter e Setter do id
    public int getId(){
        return id;
        
    }
    public void setId(int id){
        this.id = id;
    }
    // Getter e Setter nome 
    public String getNome(){
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
}
}
