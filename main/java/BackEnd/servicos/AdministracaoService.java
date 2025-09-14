/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.servicos;

/**
 *
 * @author gonca
 */

import BackEnd.entidades.Administrador;
import BackEnd.entidades.Professor;
import BackEnd.entidades.Curso;
import BackEnd.entidades.Aluno;
import BackEnd.entidades.Assiduidade;
import BackEnd.entidades.UnidadeCurricular;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Scanner;
import java.util.stream.Collectors;

public class AdministracaoService {
    private List<Administrador> administradores;
    private List<Professor> professores;
    private List<Curso> cursos;
    private List<Aluno> alunos; 
    private List<UnidadeCurricular> ucs;
    private List<Assiduidade> registosAssiduidade;

    

    public AdministracaoService() {
        this.administradores = new ArrayList<>();
        Administrador adminPadrao = new Administrador("admin", "admin123");
        this.administradores.add(adminPadrao);
        this.professores = new ArrayList<>();
        this.cursos = new ArrayList<>();
        this.alunos = new ArrayList<>();
        this.ucs = new ArrayList<>();
        this.registosAssiduidade = new ArrayList<>();
    }

    public boolean autenticarAdministrador(String nomeUser, String password) {
        Administrador admin = obterAdministradorPorNomeUser(nomeUser);
        if (admin != null && admin.verificarPassword(password)) {
            return true;
        }
        return false;
    }
    
    private Administrador obterAdministradorPorNomeUser(String nomeUser) {
        for (Administrador admin : administradores) {
            if (admin.getNomeUser().equals(nomeUser)) {
                return admin;
            }
        }
        return null;
    }

    
    public void adicionarProfessor(AdministracaoService administracaoService) {
        Scanner scanner = new Scanner(System.in);
    
        System.out.print("-->Insira o nome do novo professor: ");
        String nome = scanner.nextLine();
    
        String numeroMecanografico;
        boolean numeroMecanograficoExiste;

        do {
            System.out.print("-->Insira o número mecanográfico do novo professor: ");
            numeroMecanografico = scanner.nextLine();

            numeroMecanograficoExiste = encontrarPessoaPorNumeroMecanografico(numeroMecanografico);
            if (numeroMecanograficoExiste) {
                System.out.println("Já existe alguém com esse número mecanográfico. Por favor, tente um número diferente.");
            }
        } while (numeroMecanograficoExiste);


            System.out.print("-->Insira a data de início de funções (dd/MM/yyyy): ");
            String dataInicioFuncoesStr = scanner.nextLine();
            Date dataInicioFuncoes;
            try {
                dataInicioFuncoes = new SimpleDateFormat("dd/MM/yyyy").parse(dataInicioFuncoesStr);
            } catch (ParseException e) {
                System.out.println("Formato de data inválido.");
                return; // Retorna ao menu anterior
            }

            System.out.print("-->Defina uma password para o novo professor: ");
            String password = scanner.nextLine();

            
            List<UnidadeCurricular> unidadesCurriculares = new ArrayList<>();
                

            // Listar todas as Unidades Curriculares disponíveis
            System.out.println("Unidades Curriculares disponíveis:");
            for (UnidadeCurricular uc : administracaoService.getUcs()) {
                System.out.println("- " + uc.getDesignacao());
            }
            System.out.println("-->Insira as unidades curriculares (adicione um ponto '.' para terminar):");
            while (true) {
                System.out.print("Unidade Curricular: ");
                String nomeUC = scanner.nextLine();
                if (nomeUC.equalsIgnoreCase(".")) {
                    break;
                }

                UnidadeCurricular ucEncontrada = encontrarUCPorNome(nomeUC);
                
                if (ucEncontrada != null) {
                    unidadesCurriculares.add(ucEncontrada);
                } else {
                    System.out.println("\nUnidade Curricular '" + nomeUC + "' não encontrada.");
                }
            }

            // Adiciona o professor a lista de professores
            Professor novoProfessor = new Professor(nome, numeroMecanografico, dataInicioFuncoes, password);
            novoProfessor.setUnidadesCurriculares(unidadesCurriculares);
            for (UnidadeCurricular uc : unidadesCurriculares) {
                uc.adicionarProfessor(novoProfessor);
            }
            professores.add(novoProfessor);
        

        System.out.println("\nProfessor adicionado com sucesso!");
    }
    
    
    public void removerProfessor() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira o número mecanográfico do professor a ser removido: ");
            String numeroMecanografico = scanner.nextLine();

            // Encontra o professor
            Professor professorEncontrado = null;
            for (Professor prof : professores) {
                if (prof.getNumeroMecanografico().equals(numeroMecanografico)) {
                    professorEncontrado = prof;
                    break;
                }
            }

            if (professorEncontrado != null) {
                professores.removeIf(prof -> prof.getNumeroMecanografico().equals(numeroMecanografico));
                // Remover o professor de todas as UCs que ele leciona
                for (UnidadeCurricular uc : ucs) {
                    uc.getEquipaDocente().remove(professorEncontrado);
                    if (uc.getRegenteUC() != null && uc.getRegenteUC().equals(professorEncontrado)) {
                        uc.setRegenteUC(null);  // Remover regente, se for o professor removido
                    }
                }
                // Remover o professor da direção de qualquer curso
                for (Curso curso : cursos) {
                    if (curso.getDiretorCurso() != null && curso.getDiretorCurso().equals(professorEncontrado)) {
                        curso.setDiretorCurso(null);
                    }
                }System.out.println("\nProfessor removido com sucesso!");
            } else {
                System.out.println("\nProfessor não encontrado!");
            }
        
    }
    
    
    public void editarProfessor() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira o número mecanográfico do professor a ser alterado: ");
            String numeroMecanografico = scanner.nextLine();

            // Encontra o professor
            Professor professorEncontrado = null;
            for (Professor prof : professores) {
                if (prof.getNumeroMecanografico().equals(numeroMecanografico)) {
                    professorEncontrado = prof;
                    break;
                }
            }

            if (professorEncontrado != null) {
                // Mostra as informações atuais do professor
                System.out.println("Informações atuais:");
                System.out.println("Nome: " + professorEncontrado.getNome());
                System.out.println("Número Mecanográfico: " + professorEncontrado.getNumeroMecanografico());
                System.out.println("Unidades Curriculares: " + professorEncontrado.getUnidadesCurriculares());

                // Alterar nome
                System.out.print("-->Alterar nome (deixe em branco para manter): ");
                String novoNome = scanner.nextLine();
                if (!novoNome.isEmpty()) {
                    professorEncontrado.setNome(novoNome);
                }
                
                // Alterar número mecanográfico
                System.out.print("-->Alterar número mecanográfico (deixe em branco para manter): ");
                String novoNumeroMecanografico = scanner.nextLine();
                if (!novoNumeroMecanografico.isEmpty()) {
                    professorEncontrado.setNumeroMecanografico(novoNumeroMecanografico);
                }

                System.out.println("\nInformações atualizadas com sucesso!");
            } else {
                System.out.println("\nProfessor não encontrado!");
            }
        
    }

    
     
    public void listarProfessores() {
        if (professores.isEmpty()) {
            System.out.println("\nNão há Professores registados no sistema!");
            return;
        }
        System.out.println("\nPROFESSORES REGISTADOS:\n");
        for (Professor prof : professores) {
            System.out.println("\nNome: " + prof.getNome());
            System.out.println("Número Mecanográfico: " + prof.getNumeroMecanografico());
            System.out.println("Data de Início de Funções: " + new SimpleDateFormat("dd/MM/yyyy").format(prof.getDataInicioFuncoes()));
            System.out.println("Unidades Curriculares que leciona: " + prof.getUnidadesCurriculares());
        }
    }
    
    
    public void adicionarCurso() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira a designação do novo curso: ");
            String designacao = scanner.nextLine();
            
            // Mostrar professores disponíveis para diretor de curso
            System.out.println("Professores disponíveis:");
            for (Professor prof : professores) {
                System.out.println(prof.getNumeroMecanografico() + " - " + prof.getNome());            
            }
            System.out.print("-->Insira o número mecanográfico do Diretor de Curso: ");
            String numeroMecanograficoDiretorCurso = scanner.nextLine();

            Professor diretorCurso = encontrarProfessorPorNumeroMecanografico(numeroMecanograficoDiretorCurso);
            if (diretorCurso == null) {
                System.out.println("\nDiretor de Curso não encontrado!");
                return;
            }
            
            
            Curso novCurso = new Curso(designacao, diretorCurso);

            // Mostrar UCs disponíveis
            System.out.println("Unidades Curriculares disponíveis:");
            for (UnidadeCurricular uc : ucs) {
                System.out.println(uc.getDesignacao());
            }

            
            // Adicionar UCs ao curso
            System.out.println("-->Insira os nomes das UCs para adicionar ao curso (adicione um ponto '.' para terminar):");
            while (true) {
                System.out.print("Unidade Curricular: ");
                String nomeUC = scanner.nextLine();
                if (nomeUC.equalsIgnoreCase(".")) {
                    break;
                }
                
                UnidadeCurricular ucEncontrada = encontrarUCPorNome(nomeUC);
                if (ucEncontrada != null) {
                    novCurso.adicionarUnidadeCurricular(ucEncontrada);
                } else {
                    System.out.println("\nUC não encontrada!");
                }
            }

            // Mostrar alunos disponíveis (que não têm curso atribuído)
            System.out.println("Alunos disponíveis:");
            for (Aluno aluno : alunos) {
                if (aluno.getCurso() == null) {
                    System.out.println(aluno.getNome() + " - " + aluno.getNumeroMecanografico());
                }
}

            // Selecionar alunos para o curso
            System.out.println("-->Insira os números mecanográficos dos alunos para adicionar ao curso (adicione um ponto '.' para terminar):");
            while (true) {
                System.out.print("Número Mecanográfico do Aluno: ");
                String numMecanografico = scanner.nextLine();
                if (numMecanografico.equalsIgnoreCase(".")) {
                    break;
                }
            }    

   
            cursos.add(novCurso);
        
        System.out.println("\nCurso adicionado com sucesso!");
    }


    public void removerCurso() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("-->Insira a designação do curso a ser removido: ");
        String designacao = scanner.nextLine();
    
        Curso cursoRemovido = null;
        for (int i = 0; i < cursos.size(); i++) {
            if (cursos.get(i).getDesignacao().equalsIgnoreCase(designacao)) {
                cursoRemovido = cursos.get(i);
                cursos.remove(i);
                break;
            }
        }
    
        if (cursoRemovido != null) {
            // Se o curso tinha um diretor, remover essa direção do professor
            if (cursoRemovido.getDiretorCurso() != null) {
                cursoRemovido.setDiretorCurso(null);
            }
    
            // Remover o curso da lista de cursos dos alunos inscritos neste curso
            for (Aluno aluno : cursoRemovido.getAlunos()) {
                aluno.setCurso(null);
            }
    
            System.out.println("\nCurso removido com sucesso!");
        } else {
            System.out.println("\nCurso não encontrado!");
        }
    }
    


    public void editarCurso() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira a designação do curso a ser editado: ");
            String designacao = scanner.nextLine();

            // Encontra o Curso
            Curso cursoEncontrado = null;
            for (Curso curso : cursos) {
                if (curso.getDesignacao().equals(designacao)) {
                    cursoEncontrado = curso;
                    break;
                }
            }

            if (cursoEncontrado != null) {
                // Mostra as informações atuais do Curso
                System.out.println("\nInformações atuais:\n");
                System.out.println("Designação: " + cursoEncontrado.getDesignacao());
                System.out.println("Diretor de Curso: " + (cursoEncontrado.getDiretorCurso() != null ? cursoEncontrado.getDiretorCurso().getNome() : "Não atribuído"));
                System.out.println("Alunos inscritos: " + cursoEncontrado.getAlunos());
                System.out.println("Unidades Curriculares: " + cursoEncontrado.getUcs());
                

                
                // Alterar Designação
                System.out.print("\n-->Alterar Designação (deixe em branco para manter): ");
                String novaDesignacao = scanner.nextLine();
                if (!novaDesignacao.isEmpty()) {
                    cursoEncontrado.setDesignacao(novaDesignacao);
                }
                
                // Alterar Diretor de Curso
                System.out.print("-->Insira o número mecanográfico do Diretor de Curso (deixe em branco para manter): ");
                String novoNumeroMecanograficoDiretorCurso = scanner.nextLine();

                if (!novoNumeroMecanograficoDiretorCurso.isEmpty()) {
                    Professor diretorCurso = encontrarProfessorPorNumeroMecanografico(novoNumeroMecanograficoDiretorCurso);
                    
                    if (diretorCurso != null) {
                        cursoEncontrado.setDiretorCurso(diretorCurso);
                    } else {
                        System.out.println("\nDiretor de curso não encontrado. Atual não alterado!");
                    }
                }

                // Alterar Unidades Curriculares 
                System.out.println("Alterar Unidades Curriculares:");
                System.out.println("1. Adicionar UC");
                System.out.println("2. Remover UC");
                System.out.println("3. Não Alterar");
                System.out.print("Escolha uma opção: ");
                String opcaoUC = scanner.nextLine();

                switch (opcaoUC) {
                    case "1":
                        List<String> ucsDoCurso = cursoEncontrado.getUcs().stream()
                                .map(UnidadeCurricular::getDesignacao) // Retorna o nome da UC
                                .collect(Collectors.toList()); // Cria uma lista de nomes

                        for (UnidadeCurricular uc : ucs) {
                            if (!ucsDoCurso.contains(uc.getDesignacao())) {
                                System.out.println("Unidade Curricular Disponível: " + uc.getDesignacao());
                            }
                        }

                        System.out.print("\n-->Insira a UC a ser adicionada: ");
                        String ucAdicionar = scanner.nextLine();
                        UnidadeCurricular ucEncontrada = encontrarUCPorNome(ucAdicionar);
                        if (ucEncontrada != null && !ucsDoCurso.contains(ucEncontrada.getDesignacao())) {
                            cursoEncontrado.adicionarUnidadeCurricular(ucEncontrada);
                        } else {
                            System.out.println("\nUC não encontrada ou já faz parte do curso!");
                        }
                        break;

                    case "2":
                        System.out.print("-->Insira a UC a ser removida: ");
                        String ucRemover = scanner.nextLine();
                        cursoEncontrado.removerUnidadeCurricular(ucRemover);
                        break;

                    case "3":
                        System.out.println("\nNenhuma alteração realizada na lista de UCs!");
                        break;  
          
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }

                System.out.println("\nInformações atualizadas com sucesso!");
            } else {
                System.out.println("\nCurso não encontrado!");
            }
        
    }

    public void listarCursos() {
        if (cursos.isEmpty()) {
            System.out.println("\nNão há Cursos registados no sistema!");
            return;
        }
        System.out.println("\nCURSOS REGISTADOS:\n");
        for (Curso curso : cursos) {
            System.out.println("\nDesignação do Curso: " + curso.getDesignacao());
            System.out.println("Diretor do Curso: " + (curso.getDiretorCurso() != null ? curso.getDiretorCurso().getNome() : "Não atribuído"));
            System.out.println("Lista de Alunos do Curso: " + curso.getAlunos());
            System.out.println("Lista de UCs do Curso: " + curso.getUcs());
        }
    }
    
    
    public void adicionarAluno() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira o nome do novo aluno: ");
            String nome = scanner.nextLine();
            
            String numeroMecanografico;
            boolean numeroMecanograficoExiste;

            do {
                System.out.print("-->Insira o número mecanográfico do novo aluno: ");
                numeroMecanografico = scanner.nextLine();

                numeroMecanograficoExiste = encontrarPessoaPorNumeroMecanografico(numeroMecanografico);
                if (numeroMecanograficoExiste) {
                    System.out.println("Já existe alguém com esse número mecanográfico. Por favor, tente um número diferente.");
                }
            } while (numeroMecanograficoExiste);

            // Mostrar cursos disponíveis
            System.out.println("Cursos disponíveis:");
            for (Curso curso : cursos) {
                System.out.println(curso.getDesignacao());
            }

            System.out.print("-->Insira a designação do curso do aluno: ");
            String designacaoCurso = scanner.nextLine();

            // Encontrar o curso correspondente
            Curso cursoEncontrado = null;
            for (Curso curso : cursos) {
                if (curso.getDesignacao().equalsIgnoreCase(designacaoCurso)) {
                    cursoEncontrado = curso;
                    break;
                }
            }

            if (cursoEncontrado == null) {
                System.out.println("\nCurso não encontrado!");
                return; // Retorna ao menu anterior
            }

            // Adiciona o aluno à lista de alunos
            Aluno novoAluno = new Aluno(nome, numeroMecanografico, cursoEncontrado);
            alunos.add(novoAluno);
            cursoEncontrado.getAlunos().add(novoAluno); // Adiciona o aluno à lista de alunos do curso

        System.out.println("\nAluno adicionado com sucesso!");
    }


    
    public void removerAluno() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira o número mecanográfico do aluno a ser removido: ");
            String numeroMecanografico = scanner.nextLine();

            // Encontra o aluno
            Aluno alunoEncontrado = null;
            for (Aluno aluno : alunos) {
                if (aluno.getNumeroMecanografico().equals(numeroMecanografico)) {
                    alunoEncontrado = aluno;
                    break;
                }
            }

            if (alunoEncontrado != null) {
                alunos.removeIf(aluno -> aluno.getNumeroMecanografico().equals(numeroMecanografico));
                // Remover o aluno do curso ao qual está inscrito
                if (alunoEncontrado.getCurso() != null) {
                    alunoEncontrado.getCurso().getAlunos().remove(alunoEncontrado);
                }System.out.println("\nAluno removido com sucesso!");
            } else {
                System.out.println("\nAluno não encontrado!");
            }
        
    }

    
    
    
    public void editarAluno() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("-->Insira o número mecanográfico do aluno a ser editado: ");
        String numeroMecanografico = scanner.nextLine();
    
        // Encontra o aluno
        Aluno alunoEncontrado = null;
        for (Aluno aluno : alunos) {
            if (aluno.getNumeroMecanografico().equals(numeroMecanografico)) {
                alunoEncontrado = aluno;
                break;
            }
        }
    
        if (alunoEncontrado != null) {
            // Mostra as informações atuais do aluno
            System.out.println("\nInformações atuais:\n");
            System.out.println("Nome: " + alunoEncontrado.getNome());
            System.out.println("Número Mecanográfico: " + alunoEncontrado.getNumeroMecanografico());
            System.out.println("Curso: " + (alunoEncontrado.getCurso() != null ? alunoEncontrado.getCurso().getDesignacao() : "Não atribuído"));
    
            // Alterar nome
            System.out.print("-->Alterar nome (deixe em branco para manter): ");
            String novoNome = scanner.nextLine();
            if (!novoNome.isEmpty()) {
                alunoEncontrado.setNome(novoNome);
            }
    
            // Alterar ou remover curso
            System.out.println("-->Curso do Aluno (deixe em branco para manter):");
            System.out.println("1. Alterar Curso");
            System.out.println("2. Remover Curso (Deixará o aluno sem curso)");
            System.out.print("Escolha uma opção: ");
            String opcaoCurso = scanner.nextLine();

            if (opcaoCurso.equals("1")) {
                System.out.println("Cursos disponíveis:");
                for (Curso curso : cursos) {
                    System.out.println(curso.getDesignacao());
                }
                // Alterar curso
                System.out.print("-->Insira a nova designação do curso: ");
                String novoCursoNome = scanner.nextLine();

                if (!novoCursoNome.isEmpty()) {
                    Curso novoCurso = null;
                    for (Curso curso : cursos) {
                        if (curso.getDesignacao().equalsIgnoreCase(novoCursoNome)) {
                            novoCurso = curso;
                            break;
                        }
                    }
                    if (novoCurso != null) {
                        // Remover aluno do curso antigo
                        if (alunoEncontrado.getCurso() != null) {
                            alunoEncontrado.getCurso().getAlunos().remove(alunoEncontrado);
                        }
                        // Adicionar aluno ao novo curso
                        novoCurso.getAlunos().add(alunoEncontrado);
                        alunoEncontrado.setCurso(novoCurso);
                    } else {
                        System.out.println("\nCurso não encontrado!");
                    }
                }
            } else if (opcaoCurso.equals("2")) {
                // Remover curso do aluno
                if (alunoEncontrado.getCurso() != null) {
                    alunoEncontrado.getCurso().getAlunos().remove(alunoEncontrado);
                    alunoEncontrado.setCurso(null);
                    System.out.println("Aluno removido do Curso com sucesso!");
                } else {
                    System.out.println("O aluno não está inscrito em nenhum curso!");
                }
            }
    
            System.out.println("\nInformações atualizadas com sucesso!");
        } else {
            System.out.println("\nAluno não encontrado!");
        }
    }
    

    
    public void listarAlunos() {
        if (alunos.isEmpty()) {
            System.out.println("\nNão há Alunos registados no sistema!");
            return;
        }

        System.out.println("\nALUNOS REGISTADOS:\n");
        for (Aluno aluno : alunos) {
            System.out.println("Nome: " + aluno.getNome() + 
                               ", Número Mecanográfico: " + aluno.getNumeroMecanografico() +
                               ", Curso: " + (aluno.getCurso() != null ? aluno.getCurso().getDesignacao() : "Não atribuído"));
        }
    }


    
    
    public void adicionarUnidadeCurricular() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira a designação da Unidade Curricular: ");
            String designacao = scanner.nextLine();

            // Mostrar professores disponíveis para regente da UC
            System.out.println("Professores disponíveis:");
            for (Professor prof : professores) {
                System.out.println(prof.getNumeroMecanografico() + " - " + prof.getNome());            
            }
            System.out.print("-->Insira o número mecanográfico do regente da UC: ");
            String numeroMecanograficoRegente = scanner.nextLine();

            Professor regenteUC = encontrarProfessorPorNumeroMecanografico(numeroMecanograficoRegente);
            if (regenteUC == null) {
                System.out.println("\nRegente da UC não encontrado!");
                return;
            }

            UnidadeCurricular novaUC = new UnidadeCurricular(designacao, regenteUC);
            regenteUC.adicionarUnidadeCurricular(novaUC); // Adiciona a UC à lista do regente

            System.out.println("Professores disponíveis:");
            for (Professor prof : professores) {
                System.out.println(prof.getNumeroMecanografico() + " - " + prof.getNome());            
            }

            // Adicionar professores à equipa docente
            System.out.println("-->Insira os números mecanográficos dos professores da equipa docente (adicione um ponto '.' para terminar):");
            while (true) {
                System.out.print("Número Mecanográfico do Professor: ");
                String numMecanografico = scanner.nextLine();
                if (numMecanografico.equalsIgnoreCase(".")) {
                    break;
                }

                Professor professorEncontrado = encontrarProfessorPorNumeroMecanografico(numMecanografico);
                if (professorEncontrado != null) {
                    novaUC.adicionarProfessor(professorEncontrado);
                    professorEncontrado.adicionarUnidadeCurricular(novaUC);
                } else {
                    System.out.println("\nProfessor com número mecanográfico '" + numMecanografico + "' não encontrado!");
                }
            }

            ucs.add(novaUC);
        

        System.out.println("Unidade Curricular adicionada com sucesso.");
    }


    
    public void removerUnidadeCurricular() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("-->Insira a designação da Unidade Curricular a ser removida: ");
        String designacao = scanner.nextLine();
    
        UnidadeCurricular ucRemovida = null;
        for (int i = 0; i < ucs.size(); i++) {
            if (ucs.get(i).getDesignacao().equalsIgnoreCase(designacao)) {
                ucRemovida = ucs.get(i);
                ucs.remove(i);
                break;
            }
        }
    
        if (ucRemovida != null) {
            // Remover a UC da lista de UCs lecionadas por cada professor
            for (Professor professor : professores) {
                professor.getUnidadesCurriculares().remove(ucRemovida);
            }
    
            // Remover a UC de todos os cursos
            for (Curso curso : cursos) {
                curso.getUcs().remove(ucRemovida);
            }
    
            System.out.println("\nUnidade Curricular removida com sucesso!");
        } else {
            System.out.println("\nUnidade Curricular não encontrada!");
        }
    }
    
    


    
    public void editarUnidadeCurricular() {
        Scanner scanner = new Scanner(System.in);
            System.out.print("-->Insira a designação da Unidade Curricular a ser alterada: ");
            String designacao = scanner.nextLine();

            // Encontra a UC
            UnidadeCurricular ucEncontrada = null;
            for (UnidadeCurricular uc : ucs) {
                if (uc.getDesignacao().equalsIgnoreCase(designacao)) {
                    ucEncontrada = uc;
                    break;
                }
            }

            if (ucEncontrada != null) {
                // Mostra as informações atuais da UC
                System.out.println("Informações atuais:");
                System.out.println("Designação: " + ucEncontrada.getDesignacao());
                System.out.println("Regente: " + (ucEncontrada.getRegenteUC() != null ? ucEncontrada.getRegenteUC().getNome() : "Não atribuído"));
            
                // Lista os nomes dos professores da equipa docente
                // esta abordagem é usada pois "ucEncontrada.getEquipaDocente()" retorna uma "List<Professor>" e a classe List não tem um método chamado getNome()  
                // assim obtém-se o nome cada Professor na lista de forma individual
                String nomesEquipaDocente = ucEncontrada.getEquipaDocente().stream()
                                                        .map(Professor::getNome)
                                                        .collect(Collectors.joining(", "));
                System.out.println("Equipa Docente: " + (nomesEquipaDocente.isEmpty() ? "Não atribuída" : nomesEquipaDocente));

                // Alterar designação
                System.out.print("-->Alterar designação (deixe em branco para manter): ");
                String novaDesignacao = scanner.nextLine();
                if (!novaDesignacao.isEmpty()) {
                    ucEncontrada.setDesignacao(novaDesignacao);
                }

                // Alterar regente
                System.out.print("-->Alterar regente (insira o número mecanográfico ou deixe em branco para manter): ");
                String novoRegenteNumeroMecanografico = scanner.nextLine();
                if (!novoRegenteNumeroMecanografico.isEmpty()) {
                    Professor novoRegente = null;
                    for (Professor professor : professores) {
                        if (professor.getNumeroMecanografico().equals(novoRegenteNumeroMecanografico)) {
                            novoRegente = professor;
                            break;
                        }
                    }
                    if (novoRegente != null) {
                        // Guardar o regente atual antes de alterar
                        Professor regenteAtual = ucEncontrada.getRegenteUC();
                
                        // Definir o novo regente
                        ucEncontrada.setRegenteUC(novoRegente);
                        novoRegente.getUnidadesCurriculares().add(ucEncontrada);
                
                        // Remover a UC da lista do regente anterior
                        if (regenteAtual != null) {
                            regenteAtual.getUnidadesCurriculares().remove(ucEncontrada);
                        }
                    } else {
                        System.out.println("\nProfessor regente não encontrado!");
                    }
                }

                // Alterar equipa docente
                boolean continuarMenu = true;
                do {
                    System.out.println("-->Alterar equipa docente:\n");
                    System.out.println("1. Adicionar Professor");
                    System.out.println("2. Remover Professor");
                    System.out.println("3. Sair e Manter equipa atual");
                    System.out.print("Escolha uma opção: ");
                    String opcaoequipa = scanner.nextLine();

                    switch (opcaoequipa) {
                    case "1": // Adicionar Professor
                        System.out.println("Professores disponíveis:");
                        for (Professor prof : professores) {
                            System.out.println(prof.getNumeroMecanografico() + " - " + prof.getNome());            
                        }
                        System.out.print("-->Insira o número mecanográfico do professor a adicionar: ");
                        String numMecProfAdd = scanner.nextLine();
                        Professor professorAdd = professores.stream().filter(p -> p.getNumeroMecanografico().equals(numMecProfAdd)).findFirst().orElse(null);
                        if (professorAdd != null) {
                            ucEncontrada.getEquipaDocente().add(professorAdd);
                            professorAdd.getUnidadesCurriculares().add(ucEncontrada);
                            System.out.println("Professor adicionado à equipa docente!");
                        } else {
                            System.out.println("Professor não encontrado!");
                        }
                        break;

                    case "2": // Remover Professor que faz parte da equipa docente da UC
                        System.out.println("Professores disponíveis:");
                        for (Professor prof : ucEncontrada.getEquipaDocente()) {
                            System.out.println(prof.getNumeroMecanografico() + " - " + prof.getNome());            
                        }
                        System.out.print("-->Insira o número mecanográfico do professor a remover: ");
                        String numMecProfRemove = scanner.nextLine();

                        Professor professorARemover = professores.stream()
                            .filter(p -> p.getNumeroMecanografico().equals(numMecProfRemove))
                            .findFirst()
                            .orElse(null);

                        if (professorARemover != null && ucEncontrada.getEquipaDocente().contains(professorARemover)) {
                            ucEncontrada.getEquipaDocente().remove(professorARemover);
                            professorARemover.getUnidadesCurriculares().remove(ucEncontrada);
                            System.out.println("Professor removido da equipa docente!");
                        } else {
                            System.out.println("Professor não encontrado na equipa docente!");
                        }
                        break;

                    case "3": // Opção para sair do menu
                        continuarMenu = false;
                        break;

                    default:
                        System.out.println("Opção inválida.");
                        break;
                    }   
                } while (continuarMenu);
            
                System.out.println("\nInformações da Unidade Curricular atualizadas com sucesso!");
            } else {
                System.out.println("\nUnidade Curricular não encontrada!");
            }
        
    }

    

       
    public void listarUnidadesCurriculares() {
        if (ucs.isEmpty()) {
            System.out.println("\nNão há Unidades Curriculares registadas no sistema!");
            return;
        }

        System.out.println("\nUNIDADES CURRICULARES REGISTADAS:\n");
        for (UnidadeCurricular uc : ucs) {
            System.out.println("\nDesignação: " + uc.getDesignacao());
            System.out.println("Regente da UC: " + (uc.getRegenteUC() != null ? uc.getRegenteUC().getNome() : "Não atribuído"));
            System.out.println("Equipa Docente: " + getNomesEquipaDocente(uc));
            System.out.println(); // Espaço em branco para separar as UCs
        }
    }

    private String getNomesEquipaDocente(UnidadeCurricular uc) {
        if (uc.getEquipaDocente().isEmpty()) {
            return "Não atribuída";
        }

        return uc.getEquipaDocente().stream()
            .map(Professor::getNome)
            .collect(Collectors.joining(", "));
    }

    
    
    
    
 
    
    public List<Administrador> getAdministradores() {
       return administradores;
    }
    
    
    public List<Professor> getProfessores() {
       return professores;
    }
    
    public void setProfessores(List<Professor> professores) {
        this.professores = professores;
    }
    
    public List<UnidadeCurricular> getUcs() {
       return ucs;
    }
    
    public void setUcs(List<UnidadeCurricular> ucs) {
        this.ucs = ucs;
    }
    
    public List<Curso> getCursos() {
       return cursos;
    }
    
    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }
    
    public List<Aluno> getAlunos() {
       return alunos;
    }
    
    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
    

    private boolean encontrarPessoaPorNumeroMecanografico(String numeroMecanografico){

        for (Professor professor : professores) {
            if (professor.getNumeroMecanografico().equals(numeroMecanografico)) {
                return true;
            }
        }

        for (Aluno aluno : alunos) {
            if (aluno.getNumeroMecanografico().equals(numeroMecanografico)) {
                return true;
            }
        }
        return false;
    }
    
    private Professor encontrarProfessorPorNumeroMecanografico(String numeroMecanografico) {
        for (Professor professor : professores) {
            if (professor.getNumeroMecanografico().equals(numeroMecanografico)) {
                return professor;
            }
        }
        return null;
    }

    
    public UnidadeCurricular encontrarUCPorNome(String nomeUC) {
        for (UnidadeCurricular uc : ucs) {
            if (uc.getDesignacao().equalsIgnoreCase(nomeUC)) {
                return uc;
            }
        }
        return null;
    }


    public List<Assiduidade> getRegistosAssiduidade() {
        return registosAssiduidade;
    }
    
    public void adicionarAssiduidade(Assiduidade assiduidade) {
        registosAssiduidade.add(assiduidade);
    }
    
    public void setRegistosAssiduidade(List<Assiduidade> registosAssiduidade) {
        this.registosAssiduidade = registosAssiduidade;
    }
    

}


