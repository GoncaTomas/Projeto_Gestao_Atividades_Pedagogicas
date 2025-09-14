/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.entidades;

/**
 *
 * @author gonca
 */
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.io.Serializable;

public class Professor implements Serializable{
    private String nome;
    private String password;
    private String numeroMecanografico;
    private Date dataInicioFuncoes;
    private List<UnidadeCurricular> unidadesCurriculares;
    private final List<Sumario> sumarios;

    public Professor(String nome, String numeroMecanografico, Date dataInicioFuncoes, String password) {
        this.nome = nome;
        this.password = password;
        this.numeroMecanografico = numeroMecanografico;
        this.dataInicioFuncoes = dataInicioFuncoes;
        this.password = password;
        this.unidadesCurriculares = new ArrayList<>();
        this.sumarios = new ArrayList<>();
    }




    //Metodo criar sumarios
    public void criarSumario(Sumario sumario) {
        this.sumarios.add(sumario);
    }
    
    // Método para consultar sumários por UC
    public List<Sumario> consultarSumariosPorUC(String unidadeCurricular) {
        return sumarios.stream()
                       .filter(s -> s.getUnidadeCurricular().equals(unidadeCurricular))
                       .collect(Collectors.toList());
    }
    
    // Método para consultar sumários por tipo de aula
    public List<Sumario> consultarSumariosPorTipoAula(String tipoAula) {
        return sumarios.stream()
                       .filter(s -> s.getTipoAula().equals(tipoAula))
                       .collect(Collectors.toList());
    }
    
    
    public List<UnidadeCurricular> consultarServicoDocente() {
        return new ArrayList<>(unidadesCurriculares);
    }
    
    
    // Método para adicionar uma unidade curricular
    public void adicionarUnidadeCurricular(UnidadeCurricular unidadeCurricular) {
        this.unidadesCurriculares.add(unidadeCurricular);
    }


    // Método para remover uma unidade curricular
    public void removerUnidadeCurricular(UnidadeCurricular unidadeCurricular) {
        this.unidadesCurriculares.remove(unidadeCurricular);
    }

    
    
    public String getNome(){
        return nome;
    }
    
    @Override
    public String toString() {
        return this.getNome();
    }
    
    public void setNome(String nome){
        this.nome = nome;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }

    public boolean verificarPassword(String password) {
        return this.password.equals(password);
    }
    
    public String getNumeroMecanografico(){
        return numeroMecanografico;
    }
    
    public void setNumeroMecanografico(String numeroMecanografico){
        this.numeroMecanografico = numeroMecanografico;
    }
    
    public Date getDataInicioFuncoes(){
        return dataInicioFuncoes;
    }
    
    public void setDataInicioFuncoes(Date dataInicioFuncoes){
        this.dataInicioFuncoes = dataInicioFuncoes;
    }
    
    public List<UnidadeCurricular> getUnidadesCurriculares() {
        return unidadesCurriculares;
    }

    public void setUnidadesCurriculares(List<UnidadeCurricular> unidadesCurriculares) {
        this.unidadesCurriculares = unidadesCurriculares;
    }

    
    
    
}
