/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.entidades;

import java.io.Serializable;

/**
 *
 * @author gonca
 */
public class Sumario implements Serializable{
    private String titulo;
    private String tipoAula; // Por exemplo: "Teórica", "Prática"
    private String conteudo;
    private String unidadeCurricular; //nome da UC

    public Sumario(String titulo, String tipoAula, String conteudo, String unidadeCurricular) {
        this.titulo = titulo;
        this.tipoAula = tipoAula;
        this.conteudo = conteudo;
        this.unidadeCurricular = unidadeCurricular;
    }

    
    public String getTitulo(){
        return titulo;
    }
    
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    
    public String getTipoAula(){
        return tipoAula;
    }
    
    public void setTipoAula(String tipoAula){
        this.tipoAula = tipoAula;
    }
    
    public String getConteudo(){
        return conteudo;
    }
    
    public void setConteudo(String conteudo){
        this.conteudo = conteudo;
    }
    
    public String getUnidadeCurricular(){
        return unidadeCurricular;
    }
    
    public void setUnidadeCurricular(String unidadeCurricular){
        this.unidadeCurricular = unidadeCurricular;
    }
   
}
