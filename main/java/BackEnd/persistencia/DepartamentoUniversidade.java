/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.persistencia;

/**
 *
 * @author gonca
 */
import BackEnd.entidades.Administrador;
import BackEnd.entidades.Aluno;
import BackEnd.entidades.Curso;
import BackEnd.entidades.Professor;
import BackEnd.entidades.UnidadeCurricular;
import java.io.Serializable;
import java.util.List;

public class DepartamentoUniversidade implements Serializable{
    
    private List<Administrador> administradores;
    private List<Curso> cursos;
    private List<Professor> professores;
    private List<Aluno> alunos;
    private List<UnidadeCurricular> ucs;
    
    
    
    public DepartamentoUniversidade(List<Administrador> administradores, 
                                    List<Curso> cursos, 
                                    List<Professor> professores, 
                                    List<Aluno> alunos, 
                                    List<UnidadeCurricular> ucs) {
        this.administradores = administradores;
        this.cursos = cursos;
        this.professores = professores;
        this.alunos = alunos;
        this.ucs = ucs;
    }
    
    // Getters
    public List<Curso> getCursos() {
        return cursos;
    }
    
    public List<Administrador> getAdministradores() {
        return administradores;
    }

    public List<Professor> getProfessores() {
        return professores;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public List<UnidadeCurricular> getUcs() {
        return ucs;
    }

    // Setters
    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }
    
    public void setAdministradores(List<Administrador> administradores) {
        this.administradores = administradores;
    }

    public void setProfessores(List<Professor> professores) {
        this.professores = professores;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }

    public void setUcs(List<UnidadeCurricular> ucs) {
        this.ucs = ucs;
    }
    
    
    
}
