package adocao.state;

import adocao.exception.NegocioException;
import adocao.model.Cao;

public class EmProcessoState implements EstadoAdocaoCao {

    @Override
    public void iniciarProcesso(Cao cao) {
        throw new NegocioException("Este cão já está em processo de adoção.");
    }

    @Override
    public void concluirAdocao(Cao cao) {
        cao.setStatusAdocao("Adotado");
    }

    @Override
    public void devolver(Cao cao) {
        cao.setStatusAdocao("Disponível");
    }

    @Override
    public String getNomeEstado() {
        return "Em Processo";
    }
}