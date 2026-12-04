package adocao.observer;

public interface EventoSistemaObserver {
    void aoAlterarDados(String entidade, int idRegistro, String acao);
}