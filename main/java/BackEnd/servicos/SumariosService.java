package BackEnd.servicos;

/**
 *
 * @author gonca
 */

import BackEnd.entidades.Sumario;
import java.util.List;

public class SumariosService {

    private List<Sumario> sumarios;
    
    public SumariosService(List<Sumario> sumarios){
        this.sumarios= sumarios;
    }
    
}
