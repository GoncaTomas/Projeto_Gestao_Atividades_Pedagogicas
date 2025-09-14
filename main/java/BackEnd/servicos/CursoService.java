/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.servicos;

/**
 *
 * @author gonca
 */
import BackEnd.entidades.Curso;
import java.util.List;

public class CursoService {
    
    private List<Curso> cursos;
    
    public CursoService(List<Curso> cursos){
        this.cursos = cursos;
    }
}


