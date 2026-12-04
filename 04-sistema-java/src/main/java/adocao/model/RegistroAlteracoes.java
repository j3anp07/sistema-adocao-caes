package adocao.model;

import java.time.LocalDateTime;

public class RegistroAlteracoes {
    private int idAlteracao;
    private Integer idFuncionario;
    private LocalDateTime dataAlteracao;
    private String tabelaAlterada;
    private int idRegistro;
    private String campoAlterado;
    private String valorAnterior;
    private String valorNovo;
    private String motivo;

    public RegistroAlteracoes() {}

    public RegistroAlteracoes(int idAlteracao, Integer idFuncionario, LocalDateTime dataAlteracao, String tabelaAlterada, int idRegistro, String campoAlterado, String valorAnterior, String valorNovo, String motivo) {
        this.idAlteracao = idAlteracao;
        this.idFuncionario = idFuncionario;
        this.dataAlteracao = dataAlteracao;
        this.tabelaAlterada = tabelaAlterada;
        this.idRegistro = idRegistro;
        this.campoAlterado = campoAlterado;
        this.valorAnterior = valorAnterior;
        this.valorNovo = valorNovo;
        this.motivo = motivo;
    }

    public int getIdAlteracao() { return idAlteracao; }
    public void setIdAlteracao(int idAlteracao) { this.idAlteracao = idAlteracao; }

    public Integer getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(Integer idFuncionario) { this.idFuncionario = idFuncionario; }

    public LocalDateTime getDataAlteracao() { return dataAlteracao; }
    public void setDataAlteracao(LocalDateTime dataAlteracao) { this.dataAlteracao = dataAlteracao; }

    public String getTabelaAlterada() { return tabelaAlterada; }
    public void setTabelaAlterada(String tabelaAlterada) { this.tabelaAlterada = tabelaAlterada; }

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public String getCampoAlterado() { return campoAlterado; }
    public void setCampoAlterado(String campoAlterado) { this.campoAlterado = campoAlterado; }

    public String getValorAnterior() { return valorAnterior; }
    public void setValorAnterior(String valorAnterior) { this.valorAnterior = valorAnterior; }

    public String getValorNovo() { return valorNovo; }
    public void setValorNovo(String valorNovo) { this.valorNovo = valorNovo; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    @Override
    public String toString() {
        return tabelaAlterada + " #" + idRegistro + " (" + campoAlterado + ")";
    }
}