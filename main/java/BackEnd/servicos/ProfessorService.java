/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BackEnd.servicos;


/**
 *
 * @author gonca
 */
import BackEnd.entidades.Professor;
import BackEnd.entidades.Sumario;
import BackEnd.entidades.Curso;
import BackEnd.entidades.Aluno;
import BackEnd.entidades.Assiduidade;
import BackEnd.entidades.UnidadeCurricular;
import BackEnd.servicos.AdministracaoService;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Date;


public class ProfessorService {
    
    AdministracaoService administracaoService = new AdministracaoService();
    private List<Professor> professores;
    private Professor professor;
    private List<UnidadeCurricular> unidadesCurriculares;
    private List<Aluno> alunos; 
    private List<Curso> cursos;

    public ProfessorService(AdministracaoService administracaoService, List<Professor> professores, List<UnidadeCurricular> unidadesCurriculares, List<Curso> cursos, List<Aluno> alunos){
        this.administracaoService = administracaoService;
        this.professores = professores;
        this.unidadesCurriculares = unidadesCurriculares;
        this.cursos = cursos;
        this.alunos = alunos;        
    }

    public ProfessorService(Professor professor) {
        this.professor = professor; // Inicializar a referência ao professor atual
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
    

    
    public Professor autenticarProfessor(String numeroMecanografico, String password) {
        for (Professor prof : professores) {
            if (prof.getNumeroMecanografico().equals(numeroMecanografico) && prof.verificarPassword(password)) {
                return prof;
            }
        }
        
        return null;
    }


       public boolean isProfessorRegenteUC(Professor professor) {
        for (UnidadeCurricular uc : unidadesCurriculares) {
            if (uc.getRegenteUC().equals(professor)) {
                return true;
            }
        }
        return false;
    }


    public boolean isProfessorDiretorCurso(Professor professor) {
        for (Curso curso : cursos) {
            if (curso.getDiretorCurso() != null && curso.getDiretorCurso().equals(professor)) {
                return true;
            }
        }
        return false;
    }
    

    public void listarCursosDirigidos(Professor diretor) {
        System.out.println("\nCurso(s) dirigido(s) por si, " + diretor.getNome() + ":");
        for (Curso curso : cursos) {
            if (curso.getDiretorCurso() != null && curso.getDiretorCurso().equals(diretor)) {
                System.out.println("\nDesignação do Curso: " + curso.getDesignacao());
                System.out.println("Lista de Alunos do Curso: " + curso.getAlunos());
                System.out.println("Lista de UCs do Curso: " + curso.getUcs()); 
            }
        }
    
        
    }
    
    

    public void alterarInfoCurso(Professor diretor) {
        List<Curso> cursosDirigidos = new ArrayList<>();
        for (Curso curso : cursos) {
            if (curso.getDiretorCurso() != null && curso.getDiretorCurso().equals(diretor)) {
                cursosDirigidos.add(curso);
                System.out.println("\n--" + curso.getDesignacao());
            }
        }
    
        if (cursosDirigidos.isEmpty()) {
            System.out.println("Você não tem nenhuma direção de curso!");
            return;
        }
    
        Scanner scanner = new Scanner(System.in);
        System.out.print("\n-->Insira a designação do curso a ser editado: ");
        String designacao = scanner.nextLine();
    
        // Encontra o Curso dentre os dirigidos pelo diretor
        Curso cursoEncontrado = cursosDirigidos.stream()
                                               .filter(curso -> curso.getDesignacao().equals(designacao))
                                               .findFirst()
                                               .orElse(null);
    
        if (cursoEncontrado == null) {
            System.out.println("Curso não encontrado ou não dirigido por si!");
            return;
        }
    
        // Opções de edição do curso
        System.out.println("\nEdição de Curso(s):");
        System.out.println("1. Alterar Designação");
        System.out.println("2. Adicionar Aluno");
        System.out.println("3. Remover Aluno");
        System.out.println("4. Cancelar edição");
        System.out.print("Escolha uma opção: ");
        String opcao = scanner.nextLine();

        switch (opcao) {
            case "1": // Alterar Designação
                System.out.print("\n-->Alterar Designação (deixe em branco para manter): ");
                String novaDesignacao = scanner.nextLine();
                if (!novaDesignacao.isEmpty()) {
                    cursoEncontrado.setDesignacao(novaDesignacao);
                    System.out.println("\nInformações atualizadas com sucesso!");
                } else {
                    System.out.println("\nNada Alterado!");
                }
                break;

            case "2": // Adicionar Aluno ao Curso
                List<Aluno> alunosSemCurso = alunos.stream()
                                                   .filter(a -> a.getCurso() == null)
                                                   .collect(Collectors.toList());
            
                if (alunosSemCurso.isEmpty()) {
                    System.out.println("\nNão há alunos disponíveis!");
                    break;
                }
            
                System.out.println("\nAlunos disponíveis:");
                for (Aluno aluno : alunosSemCurso) {
                    System.out.println(aluno.getNumeroMecanografico() + " - " + aluno.getNome());
                }
            
                System.out.println("\n-->Digite o número mecanográfico do aluno a ser adicionado: ");
                String numMecAlunoAdd = scanner.nextLine();
                Aluno alunoParaAdicionar = alunosSemCurso.stream()
                                                         .filter(a -> a.getNumeroMecanografico().equals(numMecAlunoAdd))
                                                         .findFirst()
                                                         .orElse(null);
            
                if (alunoParaAdicionar != null) {
                    cursoEncontrado.getAlunos().add(alunoParaAdicionar);
                    alunoParaAdicionar.setCurso(cursoEncontrado);
                    System.out.println("Aluno adicionado ao curso com sucesso!");
                } else {
                    System.out.println("Aluno não encontrado!");
                }
                break;
            
            
            case "3": // Remover Aluno do Curso
                if (cursoEncontrado.getAlunos().isEmpty()) {
                    System.out.println("Não há alunos para remover neste curso.");
                    break;
                }
            
                System.out.println("Alunos do curso " + cursoEncontrado.getDesignacao() + ":");
                for (Aluno aluno : cursoEncontrado.getAlunos()) {
                    System.out.println(aluno.getNumeroMecanografico() + " - " + aluno.getNome());
                }
            
                System.out.println("\n-->Digite o número mecanográfico do aluno a ser removido: ");
                String numMecAlunoRemove = scanner.nextLine();
                Aluno alunoParaRemover = cursoEncontrado.getAlunos().stream()
                                                        .filter(a -> a.getNumeroMecanografico().equals(numMecAlunoRemove))
                                                        .findFirst()
                                                        .orElse(null);
            
                if (alunoParaRemover != null) {
                    cursoEncontrado.getAlunos().remove(alunoParaRemover);
                    alunoParaRemover.setCurso(null);
                    System.out.println("Aluno removido do curso com sucesso!");
                } else {
                    System.out.println("Aluno não encontrado neste curso.");
                }
                break;
            
            case "4": // Cancelar
                System.out.println("Edição cancelada.");
                break;

            default:
                System.out.println("Opção inválida.");
                break;
        }
    }
    



    public void listarProfessoresPorCurso(Professor diretor) {
        // Listar cursos dirigidos pelo professor
        System.out.println("Cursos dirigidos por si:");
        List<Curso> cursosDirigidos = new ArrayList<>();
        for (Curso curso : cursos) {
            if (curso.getDiretorCurso() != null && curso.getDiretorCurso().equals(diretor)) {
                cursosDirigidos.add(curso);
                System.out.println(curso.getDesignacao());
            }
        }
    
        if (cursosDirigidos.isEmpty()) {
            System.out.println("Você não é diretor de nenhum curso.");
            return;
        }
    
        
        System.out.print("Escolha um curso para listar os professores: ");
        Scanner scanner = new Scanner(System.in);
        String cursoEscolhido = scanner.nextLine();
    
        // Encontrar o curso escolhido
        Curso cursoSelecionado = cursosDirigidos.stream()
                                                .filter(curso -> curso.getDesignacao().equalsIgnoreCase(cursoEscolhido))
                                                .findFirst()
                                                .orElse(null);
    
        if (cursoSelecionado == null) {
            System.out.println("Curso não encontrado ou não dirigido por si!");
            return;
        }
    
        // Listar professores do curso escolhido, incluindo regentes
        System.out.println("Professores do curso " + cursoSelecionado.getDesignacao() + ":\n");
        Set<Professor> professoresUnicos = new HashSet<>();
        for (UnidadeCurricular uc : cursoSelecionado.getUcs()) {
            if (uc.getRegenteUC() != null) {
                professoresUnicos.add(uc.getRegenteUC());
            }
            professoresUnicos.addAll(uc.getEquipaDocente());
        }
    
        int contador = 1;
        for (Professor professor : professoresUnicos) {
            System.out.println(contador + ". " + professor.getNome());
            contador++;
        }
    
        if (professoresUnicos.isEmpty()) {
            System.out.println("Não há professores atribuídos às UCs deste curso.");
        }
    }
    
    
    
    
    public void listarAlunosPorCurso(Professor diretor) {
        // Listar cursos dirigidos pelo professor
        System.out.println("Cursos dirigidos por si:");
        List<Curso> cursosDirigidos = new ArrayList<>();
        for (Curso curso : cursos) {
            if (curso.getDiretorCurso() != null && curso.getDiretorCurso().equals(diretor)) {
                cursosDirigidos.add(curso);
                System.out.println(curso.getDesignacao());
            }
        }
    
        if (cursosDirigidos.isEmpty()) {
            System.out.println("Você não é diretor de nenhum curso.");
            return;
        }
    
        
        System.out.print("Escolha um curso para listar os alunos: ");
        Scanner scanner = new Scanner(System.in);
        String cursoEscolhido = scanner.nextLine();
    
        // Encontrar o curso escolhido
        Curso cursoSelecionado = cursosDirigidos.stream()
                                                .filter(curso -> curso.getDesignacao().equalsIgnoreCase(cursoEscolhido))
                                                .findFirst()
                                                .orElse(null);
    
        if (cursoSelecionado == null) {
            System.out.println("Curso não encontrado ou não dirigido por si!");
            return;
        }
    
        // Listar alunos do curso escolhido
        System.out.println("\nAlunos do curso " + cursoSelecionado.getDesignacao() + ":\n");
        List<Aluno> alunosDoCurso = cursoSelecionado.getAlunos();
        if (alunosDoCurso.isEmpty()) {
            System.out.println("Não há alunos inscritos neste curso.");
        } else {
            for (Aluno aluno : alunosDoCurso) {
                System.out.println("  Aluno: " + aluno.getNome() + " - Número Mecanográfico: " + aluno.getNumeroMecanografico());
            }
        }
    }
    


    public void criarSumario() {
        Scanner scanner = new Scanner(System.in);
    
        System.out.print("Título do Sumário: ");
        String titulo = scanner.nextLine();
    
        System.out.print("Tipo de Aula (T / TP / PL): ");
        String tipoAula = scanner.nextLine();
    
        System.out.print("Conteúdo do Sumário: ");
        String conteudo = scanner.nextLine();
    
        // Unidades Curriculares que o professor leciona
        for (UnidadeCurricular uc : professor.getUnidadesCurriculares()) {
            System.out.println("- " + uc.getDesignacao());
        }
    
        System.out.print("Escolha a Unidade Curricular: ");
        String unidadeCurricular = scanner.nextLine();
    
        Sumario novoSumario = new Sumario(titulo, tipoAula, conteudo, unidadeCurricular);
        professor.criarSumario(novoSumario);
    
        System.out.println("\nSumário criado com sucesso!");
    }
    
    


    public void consultarSumariosPorUC() {
        Scanner scanner = new Scanner(System.in);
    
        // Unidades Curriculares que o professor leciona
        System.out.println("\nUnidades Curriculares que leciona:");
        for (UnidadeCurricular uc : professor.getUnidadesCurriculares()) {
            System.out.println("- " + uc.getDesignacao());
        }
    
        System.out.print("\nEscolha a Unidade Curricular para consulta: ");
        String ucEscolhida = scanner.nextLine();
    
        List<Sumario> sumarios = this.professor.consultarSumariosPorUC(ucEscolhida);
        
        if (sumarios.isEmpty()) {
            System.out.println("\nNão há sumários criados para esta Unidade Curricular!");
        } else {
            sumarios.forEach(s -> {
                System.out.println("\n\t-->SUMÁRIO<--");
                System.out.println("* Título    : " + s.getTitulo());
                System.out.println("* Tipo      : " + s.getTipoAula());
                System.out.println("* Conteúdo  : " + s.getConteudo());
            });
        }
    }
    
    public void consultarSumariosPorTipoAula() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Tipo de Aula para consulta (T / TP / PL): ");
        String tipoAula = scanner.nextLine();
    
        List<Sumario> sumarios = this.professor.consultarSumariosPorTipoAula(tipoAula);
    
        if (sumarios.isEmpty()) {
            System.out.println("\nNão há sumários criados para este Tipo de Aula!");
        } else {
            sumarios.forEach(s -> {
                System.out.println("\n\t-->SUMÁRIO<--");
                System.out.println("* Título    : " + s.getTitulo());
                System.out.println("* UC        : " + s.getUnidadeCurricular());
                System.out.println("* Conteúdo  : " + s.getConteudo());
            });
        }
    }
    
    

    
    public void consultarServicoDocente() {
        List<UnidadeCurricular> ucs = this.professor.getUnidadesCurriculares();
    
        if (ucs.isEmpty()) {
            System.out.println("Você não leciona nenhuma Unidade Curricular no momento!");
        } else {
            ucs.forEach(uc -> System.out.println("\nLeciona: " + uc.getDesignacao()));
        }
    }





 
    public void marcarAssiduidade(Professor regente, AdministracaoService administracaoService) {
        Scanner scanner = new Scanner(System.in);

        // Listar as UCs regidas pelo professor
        System.out.println("Unidades(s) Curricular(es) regida(s) por si:");
        List<UnidadeCurricular> ucsRegidas = administracaoService.getUcs().stream()
            .filter(uc -> uc.getRegenteUC().equals(regente))
            .collect(Collectors.toList());

        if (ucsRegidas.isEmpty()) {
            System.out.println("Você não rege nenhuma Unidade Curricular.");
            return;
        }

        ucsRegidas.forEach(uc -> System.out.println("- " + uc.getDesignacao()));

        // Seleciona a UC
        System.out.print("Insira o nome da Unidade Curricular: ");
        String nomeUC = scanner.nextLine();
        UnidadeCurricular ucSelecionada = administracaoService.encontrarUCPorNome(nomeUC);

        if (ucSelecionada == null) {
            System.out.println("UC não encontrada ou não regida por si!");
            return;
        }else{}


        // Verifica se o professor é regente dessa UC
        if (!ucSelecionada.getRegenteUC().equals(regente)) {
            System.out.println("Você não é o regente desta UC.");
            return;
        }

        // Seleciona a data da aula
        System.out.print("Insira a data da aula (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();
        Date dataAula;
        try {
            dataAula = new SimpleDateFormat("dd/MM/yyyy").parse(dataStr);
        } catch (Exception e) {
            System.out.println("Formato de data inválido.");
            return;
        }

        // Marca presença ou falta para cada aluno
        for (Curso curso : administracaoService.getCursos()) {
            if (curso.getUcs().contains(ucSelecionada)) {
                for (Aluno aluno : curso.getAlunos()) {
                    System.out.print("Aluno(a) " + aluno.getNome() + " presente? (S/N): ");
                    String presenca = scanner.nextLine();
                    boolean presente = presenca.equalsIgnoreCase("S");
    
                    // Armazenar a informação na lista de assiduidade
                    Assiduidade assiduidade = new Assiduidade(aluno, dataAula, presente, ucSelecionada);
                    administracaoService.adicionarAssiduidade(assiduidade);
                }
            }
        }
        System.out.println("Assiduidade registada com sucesso!");
    }



    public void consultarAssiduidade(Professor regente, AdministracaoService administracaoService) {
        Scanner scanner = new Scanner(System.in);

        // Listar UCs regidas pelo professor
        System.out.println("Unidade(s) Curriculare(s) regida(s) por si:");
        List<UnidadeCurricular> ucsRegidas = administracaoService.getUcs().stream()
                                .filter(uc -> uc.getRegenteUC().equals(regente))
                                .collect(Collectors.toList());

        if (ucsRegidas.isEmpty()) {
            System.out.println("Você não rege nenhuma Unidade Curricular.");
            return;
        }

        for (UnidadeCurricular uc : ucsRegidas) {
            System.out.println("- " + uc.getDesignacao());
        }
        
        // Selecionar a UC
        System.out.print("Insira o nome da Unidade Curricular: ");
        String nomeUC = scanner.nextLine();
        UnidadeCurricular ucSelecionada = administracaoService.encontrarUCPorNome(nomeUC);

        if (ucSelecionada == null) {
            System.out.println("UC não encontrada.");
            return;
        }

        // Verificar se o professor é regente dessa UC
        if (!ucSelecionada.getRegenteUC().equals(regente)) {
            System.out.println("Você não é o regente desta UC.");
            return;
        }

        // Filtrar e exibir os registos de assiduidade para essa UC
        List<Assiduidade> registosAssiduidade = administracaoService.getRegistosAssiduidade().stream()
        .filter(a -> a.getUnidadeCurricular().equals(ucSelecionada))
        .collect(Collectors.toList());

        if (registosAssiduidade.isEmpty()) {
            System.out.println("Não há registos de assiduidade para esta UC.");
            return;
        }

        System.out.println("\nRegistos de assiduidade de " + ucSelecionada.getDesignacao() + ":");
        for (Assiduidade assiduidade : registosAssiduidade) {
            String presenca = assiduidade.isPresente() ? "Presente" : "Ausente";
            String dataFormatada = new SimpleDateFormat("dd/MM/yyyy").format(assiduidade.getDataAula());
            System.out.println("Data: " + dataFormatada + ", Aluno: " + assiduidade.getAluno().getNome() + ", " + presenca);
        }
    }


    
    public void removerAssiduidade(Professor regente, AdministracaoService administracaoService) {
        Scanner scanner = new Scanner(System.in);

        // Listar UCs regidas pelo professor
        System.out.println("Unidade(s) Curriculare(s) regida(s) por si:");
        List<UnidadeCurricular> ucsRegidas = administracaoService.getUcs().stream()
                                    .filter(uc -> uc.getRegenteUC().equals(regente))
                                    .collect(Collectors.toList());

        if (ucsRegidas.isEmpty()) {
            System.out.println("Você não rege nenhuma Unidade Curricular!");
            return;
        }

        for (UnidadeCurricular uc : ucsRegidas) {
            System.out.println("- " + uc.getDesignacao());
        }
        
        // Selecionar a UC
        System.out.print("Insira o nome da Unidade Curricular: ");
        String nomeUC = scanner.nextLine();
        UnidadeCurricular ucSelecionada = administracaoService.encontrarUCPorNome(nomeUC);

        if (ucSelecionada == null) {
            System.out.println("UC não encontrada ou não regida por si!");
            return;
        }
    
        // Solicitar a data
        System.out.print("Insira a data para remover assiduidade (dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();
        Date dataParaRemover;
        try {
            dataParaRemover = new SimpleDateFormat("dd/MM/yyyy").parse(dataStr);
        } catch (Exception e) {
            System.out.println("Formato de data inválido.");
            return;
        }
    
        // Filtrar e remover registos de assiduidade
        boolean registrosRemovidos = administracaoService.getRegistosAssiduidade().removeIf(
            assiduidade -> assiduidade.getDataAula().equals(dataParaRemover) &&
            assiduidade.getUnidadeCurricular().equals(ucSelecionada)
        );
    
        if (registrosRemovidos) {
            System.out.println("Registos de assiduidade do dia " + dataStr + " removidos!");
        } else {
            System.out.println("Não foram encontrados registos de assiduidade do dia " + dataStr);
        }
    }
    



}
