/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.servicos;

/**
 *
 * @author gonca
 */
import BackEnd.entidades.Aluno;
import java.util.List;

public class AlunoService {
    
    private List<Aluno> alunos;
    
    public AlunoService(List<Aluno> alunos){
        this.alunos = alunos;
    }
    
}


