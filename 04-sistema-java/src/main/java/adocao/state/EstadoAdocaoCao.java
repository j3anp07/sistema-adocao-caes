package adocao.state;

import adocao.model.Cao;

public interface EstadoAdocaoCao {
    void iniciarProcesso(Cao cao);
    void concluirAdocao(Cao cao);
    void devolver(Cao cao);
    String getNomeEstado();
}