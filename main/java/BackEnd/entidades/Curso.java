/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.entidades;

/**
 *
 * @author gonca
 */
import java.util.List;
import java.util.ArrayList;
import java.io.Serializable;

public class Curso implements Serializable{
    private String designacao;
    private List<UnidadeCurricular> ucs;
    private List<Aluno> alunos;
    private Professor diretorCurso;

    public Curso(String designacao, Professor diretorCurso) {
        this.designacao = designacao;
        this.diretorCurso = diretorCurso;
        this.ucs = new ArrayList<>();
        this.alunos = new ArrayList<>();
    }
    
    
    
    
    // Método para adicionar uma unidade curricular
    public void adicionarUnidadeCurricular(UnidadeCurricular unidadeCurricular) {
    this.ucs.add(unidadeCurricular);
}


    // Método para remover uma unidade curricular pelo nome
    public boolean removerUnidadeCurricular(String nomeUC) {
        return ucs.removeIf(uc -> uc.getDesignacao().equalsIgnoreCase(nomeUC));
    }


    
    public String getDesignacao() {
        return designacao;
    }

    public void setDesignacao(String designacao) {
        this.designacao = designacao;
    }

    
    public List<UnidadeCurricular> getUcs() {
        return ucs;
    }

    public void setUcs(List<UnidadeCurricular> ucs) {
        this.ucs = ucs;
    }
    
    public List<Aluno> getAlunos() {
        return alunos;
    }
    

    public void setAlunos (List<Aluno> alunos) {
        this.alunos = alunos;
    }

    
    public Professor getDiretorCurso() {
        return diretorCurso;
    }
    

    public void setDiretorCurso(Professor diretorCurso) {
        this.diretorCurso = diretorCurso;
    }
   
}
