package BackEnd.servicos;

/**
 *
 * @author gonca
 */

import BackEnd.entidades.Assiduidade;
import java.util.List;

public class AssiduidadeService {
    
    private List<Assiduidade> registoAssiduidade;
    
    public AssiduidadeService(List<Assiduidade> registoAssiduidade){
        this.registoAssiduidade = registoAssiduidade;
    }
}
