/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FrontEnd;

/**
 *
 * @author gonca
 */
import BackEnd.entidades.Administrador;
import BackEnd.entidades.Aluno;
import BackEnd.entidades.Assiduidade;
import BackEnd.entidades.Curso;
import BackEnd.servicos.AdministracaoService;
import BackEnd.servicos.ProfessorService;
import BackEnd.servicos.SumariosService;
import BackEnd.servicos.AlunoService;
import BackEnd.servicos.UnidadeCurricularService;
import BackEnd.servicos.CursoService;
import BackEnd.entidades.Professor;
import BackEnd.entidades.Sumario;
import BackEnd.entidades.UnidadeCurricular;
import BackEnd.persistencia.DataPersistence;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class IniciarApp {

    /**
     *
     * @param args
     */
    private static Scanner scanner = new Scanner(System.in);
    private static Professor professor;
    
    private static AdministracaoService administracaoService = new AdministracaoService();
    private static ProfessorService professorService;
    private static UnidadeCurricularService ucService;
    private static CursoService cursoService;
    private static AlunoService alunoService;
    private static SumariosService sumariosService;
    
    
    
    private static List<Administrador> administradores;
    private static List<Curso> cursos;
    private static List<Professor> professores;
    private static List<Aluno> alunos;
    private static List<UnidadeCurricular> ucs;
    private static List<Sumario> sumarios;
    private static List<Assiduidade> assiduidades;

    
    

    

    public static void main(String[] args) {
        
        administradores = new ArrayList<>();
        cursos = new ArrayList<>();
        professores = new ArrayList<>();
        alunos = new ArrayList<>();
        ucs = new ArrayList<>();
        sumarios = new ArrayList<>();
        assiduidades = new ArrayList<>();

        
        
        
        File file = new File("dadosSistema.txt");
        if (file.exists()) {
            DataPersistence.carregarDados(administradores, professores, cursos, alunos, ucs, sumarios, assiduidades);  

            administracaoService.setProfessores(professores);
            administracaoService.setUcs(ucs);
            administracaoService.setCursos(cursos);
            administracaoService.setAlunos(alunos);
            administracaoService.setRegistosAssiduidade(assiduidades);
        } else {
            System.out.println("Arquivo de dados não encontrado! Programa inicializado com dados vazios!");
        }
        
        professorService = new ProfessorService(administracaoService, 
                                                administracaoService.getProfessores(), 
                                                administracaoService.getUcs(), 
                                                administracaoService.getCursos(), 
                                                administracaoService.getAlunos());
        professorService.setProfessor(professor);
        ucService = new UnidadeCurricularService(administracaoService.getUcs());
        cursoService = new CursoService(administracaoService.getCursos());
        alunoService = new AlunoService(administracaoService.getAlunos());
        
        
        while (true) {
            System.out.println("\n\t-->BEM VINDO(A)!<--\n");
            System.out.println("\tO que deseja fazer?\n");
            System.out.println("1. Entrar como Administrador");
            System.out.println("2. Entrar como Professor");
            System.out.println("3. Entrar como Regente de UC");
            System.out.println("4. Entrar como Diretor de Curso");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    System.out.print("-->Insira o nome de administrador: ");
                    String nomeAdmin = scanner.nextLine();

                    System.out.print("-->Insira a password de administrador: ");
                    String passwordAdmin = scanner.nextLine();
                    
                    boolean autenticado = administracaoService.autenticarAdministrador(nomeAdmin, passwordAdmin);

                    if (autenticado) {
                        System.out.println("\nAutenticação bem-sucedida!\n");
                        menuAdministracao();
                    } else {
                        System.out.println("\nAutenticação falhou. Verifique se o seu nome e password são de Administrador!");
                    }
                    break;
                    
                case "2":
                    System.out.print("-->Insira o seu número mecanográfico: ");
                    String numeroMecanograficoProf = scanner.nextLine();

                    System.out.print("-->Insira a sua password: ");
                    String passwordProf = scanner.nextLine();

                    Professor professorAutenticado = professorService.autenticarProfessor(numeroMecanograficoProf, passwordProf);

                    if (professorAutenticado != null) {
                        professorService.setProfessor(professorAutenticado);
                        System.out.println("\nAutenticação bem-sucedida! Bem-vindo, " + professorAutenticado.getNome() + "!\n");
                        menuProfessor();
                    } else {
                        System.out.println("\nAutenticação falhou. Verifique se o seu nome e password são de Professor!");
                    }
                    break;
                    
                case "3":
                    System.out.print("-->Insira o seu número mecanográfico: ");
                    String numeroMecanograficoProfRegente = scanner.nextLine();

                    System.out.print("-->Insira a sua password: ");
                    String passwordProfRegente = scanner.nextLine();

                    Professor professorRegenteAutenticado = professorService.autenticarProfessor(numeroMecanograficoProfRegente, passwordProfRegente);

                    if (professorRegenteAutenticado != null) {
                        professorService.setProfessor(professorRegenteAutenticado);
                        System.out.println("\nAutenticação bem-sucedida! Bem-vindo, " + professorRegenteAutenticado.getNome() + "!\n");

                        if (professorService.isProfessorRegenteUC(professorRegenteAutenticado)) {
                            menuRegenteUC(professorRegenteAutenticado);
                        } else {
                            System.out.println("Você não é Regente de nenhuma Unidade Curricular!");
                        }
                    } else {
                        System.out.println("\nAutenticação falhou. Verifique se o seu nome e password são de Professor!");
                    }
                    break;
                    
                case "4":
                    System.out.print("-->Insira o seu número mecanográfico: ");
                    String numeroMecanograficoProfDiretor = scanner.nextLine();

                    System.out.print("-->Insira a sua password: ");
                    String passwordProfDiretor = scanner.nextLine();

                    Professor professorDiretorAutenticado = professorService.autenticarProfessor(numeroMecanograficoProfDiretor, passwordProfDiretor);

                    if (professorDiretorAutenticado != null) {
                        professorService.setProfessor(professorDiretorAutenticado);
                        System.out.println("\nAutenticação bem-sucedida! Bem-vindo, " + professorDiretorAutenticado.getNome() + "!\n");

                        if (professorService.isProfessorDiretorCurso(professorDiretorAutenticado)) {
                            menuDiretorCurso(professorDiretorAutenticado);
                        } else {
                            System.out.println("Você não é Diretor de nenhum Curso!");
                        }
                    } else {
                        System.out.println("\nAutenticação falhou. Verifique se o seu nome e password são de Professor!");
                    }
                    break; 
                
                case "5":
                    try {
                        // Salvar os dados antes de sair
                        DataPersistence.guardarDados(administradores, professores, cursos, alunos, ucs, sumarios, assiduidades);
                        System.out.println("\nDados salvos com sucesso!");
                        System.out.println("A Sair...");
                    } catch (Exception e) {
                        System.err.println("Erro ao salvar os dados: " + e.getMessage());
                        e.printStackTrace();
                    }
                    System.exit(0);
                    break;
                                
                 default:
                    System.out.println("Opção inválida.");
            }
        }
    }   
        
        
        
        
    private static void menuAdministracao() {
        System.out.println("\n\tBem-vindo ao Menu de Administração!\n");
        System.out.println("1. Gestão de Professores");
        System.out.println("2. Gestão de Cursos");
        System.out.println("3. Gestão de Unidades Curriculares");
        System.out.println("4. Gestão de Alunos");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
    
        String opcao = scanner.nextLine();
    
        switch (opcao) {
            case "1":
                gestaoProfessores();
                break;
            case "2":
                gestaoCursos();
                break;
            case "3":
                gestaoUnidadesCurriculares();
                break;
            case "4":
                gestaoAlunos();
                break;
            case "5":
                return; // Retorna ao menu principal
            default:
                System.out.println("Opção inválida.");
                menuAdministracao();
        }
    }
     
    private static void menuProfessor() {
        
            System.out.println("\n\tBem-vindo ao Menu de Professor!\n");
            System.out.println("1. Criar Sumário"); 
            System.out.println("2. Consultar Lista de Sumários por UC");
            System.out.println("3. Consultar Lista de Sumários por Tipo de Aula");
            System.out.println("4. Consultar Serviço Docente");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    professorService.criarSumario();
                    menuProfessor();
                    break;    
     
                case "2":
                    professorService.consultarSumariosPorUC();
                    menuProfessor();
                    break;
                    
                case "3":
                    professorService.consultarSumariosPorTipoAula();
                    menuProfessor();
                    break;
                    
                case "4":
                    professorService.consultarServicoDocente();
                    menuProfessor();
                    break;
                    
                case "5":   
                    return; // Retorna ao menu principal
                
                default:
                    System.out.println("Opção inválida.");
            }
    }
    
        
    
    

    
    private static void menuRegenteUC(Professor professorRegente) {
        
        System.out.println("\n\tMenu de Regência de UC\n");
        System.out.println("1. Registar assiduidade de alunos");
        System.out.println("2. Consultar registos de assiduidade de alunos");
        System.out.println("3. Apagar registos de assiduidade de alunos");
        System.out.println("4. Sair");
        System.out.print("Escolha uma opção: ");
        String opcao = scanner.nextLine();
    
        switch (opcao) {
            case "1":
                professorService.marcarAssiduidade(professorRegente, administracaoService);
                menuRegenteUC(professorRegente);
                break;

            case "2":
                professorService.consultarAssiduidade(professorRegente, administracaoService);
                menuRegenteUC(professorRegente);
                break;

            case "3":
                professorService.removerAssiduidade(professorRegente, administracaoService);
                menuRegenteUC(professorRegente);
                break;

            case "4":
                return; // Retorna ao menu principal

            default:
                System.out.println("Opção inválida.");
                break;
        }
    }




    
    private static void menuDiretorCurso(Professor professorDiretor) {
        
        System.out.println("\n\tMenu de Direção de Curso\n");
        System.out.println("1. Listar Direção(ões) de Curso");
        System.out.println("2. Alterar Informaçoes do(s) meu(s) Curso(s)");
        System.out.println("3. Listar número de professores por curso");
        System.out.println("4. Listar número de alunos por curso");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
        String opcao = scanner.nextLine();
    
        switch (opcao) {
            case "1":
                professorService.listarCursosDirigidos(professorDiretor);
                System.out.println("\n");
                menuDiretorCurso(professorDiretor);
                break;

            case "2":
                professorService.alterarInfoCurso(professorDiretor);
                System.out.println("\n");
                menuDiretorCurso(professorDiretor);
                break;
                
            case "3":
                professorService.listarProfessoresPorCurso(professorDiretor);
                System.out.println("\n");
                menuDiretorCurso(professorDiretor);
                break;

            case "4":
                professorService.listarAlunosPorCurso(professorDiretor);
                System.out.println("\n");
                menuDiretorCurso(professorDiretor);
                break;    

            case "5":
                return; // Retorna ao menu principal

            default:
                System.out.println("Opção inválida.");
                break;
        }
    }
   



    private static void gestaoProfessores() {
        System.out.println("\n\tGestão de Professores\n");
        System.out.println("1. Listar Professores"); 
        System.out.println("2. Registar Professores");
        System.out.println("3. Remover Professores");
        System.out.println("4. Editar Professores");
        System.out.println("5. Voltar atrás");
        System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    administracaoService.listarProfessores();
                    menuAdministracao();
                break;    
     
                case "2":
                    administracaoService.adicionarProfessor(administracaoService);
                    menuAdministracao();
                    break;
                    
                case "3":
                    administracaoService.removerProfessor();
                    menuAdministracao();
                    break;
                    
                case "4":
                    administracaoService.editarProfessor();
                    menuAdministracao();
                    break;
                    
                case "5":
                    menuAdministracao();

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
    }
    
    private static void gestaoCursos() {
        System.out.println("\n\tGestão de Cursos\n");
        System.out.println("1. Listar Cursos"); 
        System.out.println("2. Registar Cursos");
        System.out.println("3. Remover Cursos");
        System.out.println("4. Editar Cursos");
        System.out.println("5. Voltar atrás");
        System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    administracaoService.listarCursos();
                    menuAdministracao();
                break;    
     
                case "2":
                    administracaoService.adicionarCurso();
                    menuAdministracao();
                    break;
                    
                case "3":
                    administracaoService.removerCurso();
                    menuAdministracao();
                    break;
                    
                case "4":
                    administracaoService.editarCurso();
                    menuAdministracao();
                    break;
                    
                case "5":
                    menuAdministracao();

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
    }
    
    private static void gestaoUnidadesCurriculares() {
        System.out.println("\n\tGestão de Unidades Curriculares\n");
        System.out.println("1. Listar Unidades Curriculares"); 
        System.out.println("2. Registar Unidades Curriculares");
        System.out.println("3. Remover Unidades Curriculares");
        System.out.println("4. Editar Unidades Curriculares");
        System.out.println("5. Voltar atrás");
        System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    administracaoService.listarUnidadesCurriculares();
                    menuAdministracao();
                break;    
     
                case "2":
                    administracaoService.adicionarUnidadeCurricular();
                    menuAdministracao();
                    break;
                    
                case "3":
                    administracaoService.removerUnidadeCurricular();
                    menuAdministracao();
                    break;
                    
                case "4":
                    administracaoService.editarUnidadeCurricular();
                    menuAdministracao();
                    break;
                    
                case "5":
                    menuAdministracao();

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
    }
    
    private static void gestaoAlunos() {
        System.out.println("\n\tGestão de Alunos\n");
        System.out.println("1. Listar Alunos"); 
        System.out.println("2. Registar Alunos");
        System.out.println("3. Remover Alunos");
        System.out.println("4. Editar Alunos");
        System.out.println("5. Voltar atrás");
        System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao) {
                case "1":
                    administracaoService.listarAlunos();
                    menuAdministracao();
                break;    
     
                case "2":
                    administracaoService.adicionarAluno();
                    menuAdministracao();
                    break;
                    
                case "3":
                    administracaoService.removerAluno();
                    menuAdministracao();
                    break;
                    
                case "4":
                    administracaoService.editarAluno();
                    menuAdministracao();
                    break;
                    
                case "5":
                    menuAdministracao();

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
    }
    


}
    
    
    
                   

    
    
    
 

