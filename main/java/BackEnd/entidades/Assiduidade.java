package BackEnd.entidades;
/**
 *
 * @author gonca
 */
import java.util.Date;
import java.io.Serializable;

public class Assiduidade implements Serializable{
    private Aluno aluno;
    private Date dataAula;
    private boolean presente;
    private UnidadeCurricular unidadeCurricular;

    // Construtor
    public Assiduidade(Aluno aluno, Date dataAula, boolean presente, UnidadeCurricular unidadeCurricular) {
        this.aluno = aluno;
        this.dataAula = dataAula;
        this.presente = presente;
        this.unidadeCurricular = unidadeCurricular;
    }

    // Getters e Setters
    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Date getDataAula() {
        return dataAula;
    }

    public void setDataAula(Date dataAula) {
        this.dataAula = dataAula;
    }

    public boolean isPresente() {
        return presente;
    }

    public void setPresente(boolean presente) {
        this.presente = presente;
    }

    public UnidadeCurricular getUnidadeCurricular() {
        return unidadeCurricular;
    }

    public void setUnidadeCurricular(UnidadeCurricular unidadeCurricular) {
        this.unidadeCurricular = unidadeCurricular;
    }
}

