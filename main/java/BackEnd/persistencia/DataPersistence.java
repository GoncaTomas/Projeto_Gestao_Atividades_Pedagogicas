/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.persistencia;

/**
 *
 * @author gonca
 */
import BackEnd.entidades.Curso;
import BackEnd.entidades.Administrador;
import BackEnd.entidades.Aluno;
import BackEnd.entidades.Assiduidade;
import BackEnd.entidades.Sumario;
import BackEnd.entidades.Professor;
import BackEnd.entidades.UnidadeCurricular;


import java.io.*;
import java.util.List;

public class DataPersistence {

    private static final String FILE_NAME = "dadosSistema.txt";

    public static void guardarDados(List<Administrador> administradores, 
                                    List<Professor> professores, 
                                    List<Curso> cursos, 
                                    List<Aluno> alunos, 
                                    List<UnidadeCurricular> ucs,
                                    List<Sumario> sumarios,
                                    List<Assiduidade> assiduidades) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                oos.writeObject(administradores);
                oos.writeObject(professores);
                oos.writeObject(cursos);
                oos.writeObject(alunos);
                oos.writeObject(ucs);
                oos.writeObject(sumarios);
                oos.writeObject(assiduidades);
            } catch (IOException e) {
                e.printStackTrace();
            }
    }

    
    @SuppressWarnings("unchecked") // pois o cast "ois.readObject()" é seguro e intencional
    public static void carregarDados(List<Administrador> administradores, 
                                    List<Professor> professores, 
                                    List<Curso> cursos, 
                                    List<Aluno> alunos, 
                                    List<UnidadeCurricular> ucs,
                                    List<Sumario> sumarios,
                                    List<Assiduidade> assiduidades) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            administradores.addAll((List<Administrador>) ois.readObject());
            professores.addAll((List<Professor>) ois.readObject());
            cursos.addAll((List<Curso>) ois.readObject());
            alunos.addAll((List<Aluno>) ois.readObject());
            ucs.addAll((List<UnidadeCurricular>) ois.readObject());
            sumarios.addAll((List<Sumario>) ois.readObject());
            assiduidades.addAll((List<Assiduidade>) ois.readObject());
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo de dados não encontrado. Iniciando com dados vazios!");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

}

