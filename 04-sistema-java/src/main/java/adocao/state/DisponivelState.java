package adocao.state;

import adocao.exception.NegocioException;
import adocao.model.Cao;

public class DisponivelState implements EstadoAdocaoCao {

    @Override
    public void iniciarProcesso(Cao cao) {
        cao.setStatusAdocao("Em Processo");
    }

    @Override
    public void concluirAdocao(Cao cao) {
        cao.setStatusAdocao("Adotado");
    }

    @Override
    public void devolver(Cao cao) {
        throw new NegocioException("O cão já está disponível no abrigo e não pode ser devolvido.");
    }

    @Override
    public String getNomeEstado() {
        return "Disponível";
    }
}