package adocao.state;

import adocao.exception.NegocioException;
import adocao.model.Cao;

public class AdotadoState implements EstadoAdocaoCao {

    @Override
    public void iniciarProcesso(Cao cao) {
        throw new NegocioException("Este cão já foi adotado e não pode iniciar novo processo.");
    }

    @Override
    public void concluirAdocao(Cao cao) {
        throw new NegocioException("Este cão já consta como adotado.");
    }

    @Override
    public void devolver(Cao cao) {
        cao.setStatusAdocao("Disponível");
    }

    @Override
    public String getNomeEstado() {
        return "Adotado";
    }
}