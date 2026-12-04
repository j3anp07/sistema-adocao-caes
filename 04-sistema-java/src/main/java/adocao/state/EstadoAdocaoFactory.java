package adocao.state;

import adocao.exception.NegocioException;
import adocao.model.Cao;

public class EstadoAdocaoFactory {

    public static EstadoAdocaoCao obterEstado(Cao cao) {
        if (cao == null || cao.getStatusAdocao() == null) {
            return new DisponivelState();
        }

        String status = cao.getStatusAdocao().trim();

        if ("Disponível".equalsIgnoreCase(status)) {
            return new DisponivelState();
        }
        if ("Em Processo".equalsIgnoreCase(status)) {
            return new EmProcessoState();
        }
        if ("Adotado".equalsIgnoreCase(status)) {
            return new AdotadoState();
        }

        throw new NegocioException("Status de adoção desconhecido para o cão: " + status);
    }
}