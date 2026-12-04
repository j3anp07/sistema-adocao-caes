package adocao.model;

import java.time.LocalDateTime;

public class ContaAcesso {
    private int idConta;
    private int idFuncionario;
    private String login;
    private String senhaHash;
    private String ativo;
    private int tentativasFalhas;
    private LocalDateTime dataFimBloqueio;

    public ContaAcesso() {}

    public ContaAcesso(int idConta, int idFuncionario, String login, String senhaHash, String ativo, int tentativasFalhas, LocalDateTime dataFimBloqueio) {
        this.idConta = idConta;
        this.idFuncionario = idFuncionario;
        this.login = login;
        this.senhaHash = senhaHash;
        this.ativo = ativo;
        this.tentativasFalhas = tentativasFalhas;
        this.dataFimBloqueio = dataFimBloqueio;
    }

    public int getIdConta() { return idConta; }
    public void setIdConta(int idConta) { this.idConta = idConta; }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }

    public String getAtivo() { return ativo; }
    public void setAtivo(String ativo) { this.ativo = ativo; }

    public int getTentativasFalhas() { return tentativasFalhas; }
    public void setTentativasFalhas(int tentativasFalhas) { this.tentativasFalhas = tentativasFalhas; }

    public LocalDateTime getDataFimBloqueio() { return dataFimBloqueio; }
    public void setDataFimBloqueio(LocalDateTime dataFimBloqueio) { this.dataFimBloqueio = dataFimBloqueio; }

    @Override
    public String toString() {
        return login;
    }
}
