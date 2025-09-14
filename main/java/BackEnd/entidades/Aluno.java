/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.entidades;

/**
 *
 * @author gonca
 */
import java.io.Serializable;

public class Aluno implements Serializable{
    private String nome;
    private String numeroMecanografico;
    private Curso curso;

    public Aluno(String nome, String numeroMecanografico, Curso curso) {
        this.nome = nome;
        this.numeroMecanografico = numeroMecanografico;
        this.curso = curso;
    }



    
   public String getNome() {
        return nome;
    }
    
    @Override
    public String toString() {
        return this.getNome();
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    
    public String getNumeroMecanografico() {
        return numeroMecanografico;
    }

    public void setNumeroMecanografico(String numeroMecanografico) {
        this.numeroMecanografico = numeroMecanografico;
    }

    
    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
    
    
}
