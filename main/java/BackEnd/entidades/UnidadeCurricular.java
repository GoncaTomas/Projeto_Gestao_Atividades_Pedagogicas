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


public class UnidadeCurricular implements Serializable{
    private String designacao;
    private Professor regenteUC;
    private List<Professor> equipaDocente;

    public UnidadeCurricular(String designacao, Professor regenteUC) {
        this.designacao = designacao;
        this.regenteUC = regenteUC;
        this.equipaDocente = new ArrayList<>();
    }
    
    
    // Método para adicionar Professores à Equipa Docente
    public void adicionarProfessor(Professor professor) {
        if (!this.equipaDocente.contains(professor)) {
            this.equipaDocente.add(professor);
        }
    }


    // Método para remover Professores à unidade curricular
    public void removerUnidadeCurricular(Professor professor) {
        this.equipaDocente.remove(professor);
    }
    
    
    

    public String getDesignacao() {
        return designacao;
    }
    
    @Override
    public String toString() {
        return this.getDesignacao(); // Retorna o nome da UC
    }

    public void setDesignacao(String designacao) {
        this.designacao = designacao;
    }

    
    public Professor getRegenteUC() {
        return regenteUC;
    }

    public void setRegenteUC(Professor regenteUC) {
        this.regenteUC = regenteUC;
    }

    
    public List<Professor> getEquipaDocente() {
        return equipaDocente;
    }

    public void setEquipaDocente(List<Professor> equipaDocente) {
        this.equipaDocente = equipaDocente;
    }
    
    
}