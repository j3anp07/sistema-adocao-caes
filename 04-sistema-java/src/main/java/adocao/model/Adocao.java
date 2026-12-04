package adocao.model;

import java.time.LocalDate;

public class Adocao {
    private int idAdocao;
    private int idCao;
    private int idTutor;
    private int idFuncionario;
    private LocalDate dataAdocao;
    private String termoAssinado;
    private LocalDate dataAssinatura;
    private String situacao;
    private String observacoes;
    private Integer idGerenteAutorizacao;

    public Adocao() {}

    public Adocao(int idAdocao, int idCao, int idTutor, int idFuncionario, LocalDate dataAdocao, String termoAssinado, LocalDate dataAssinatura, String situacao, String observacoes, Integer idGerenteAutorizacao) {
        this.idAdocao = idAdocao;
        this.idCao = idCao;
        this.idTutor = idTutor;
        this.idFuncionario = idFuncionario;
        this.dataAdocao = dataAdocao;
        this.termoAssinado = termoAssinado;
        this.dataAssinatura = dataAssinatura;
        this.situacao = situacao;
        this.observacoes = observacoes;
        this.idGerenteAutorizacao = idGerenteAutorizacao;
    }

    public int getIdAdocao() { return idAdocao; }
    public void setIdAdocao(int idAdocao) { this.idAdocao = idAdocao; }

    public int getIdCao() { return idCao; }
    public void setIdCao(int idCao) { this.idCao = idCao; }

    public int getIdTutor() { return idTutor; }
    public void setIdTutor(int idTutor) { this.idTutor = idTutor; }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public LocalDate getDataAdocao() { return dataAdocao; }
    public void setDataAdocao(LocalDate dataAdocao) { this.dataAdocao = dataAdocao; }

    public String getTermoAssinado() { return termoAssinado; }
    public void setTermoAssinado(String termoAssinado) { this.termoAssinado = termoAssinado; }

    public LocalDate getDataAssinatura() { return dataAssinatura; }
    public void setDataAssinatura(LocalDate dataAssinatura) { this.dataAssinatura = dataAssinatura; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public Integer getIdGerenteAutorizacao() { return idGerenteAutorizacao; }
    public void setIdGerenteAutorizacao(Integer idGerenteAutorizacao) { this.idGerenteAutorizacao = idGerenteAutorizacao; }

    @Override
    public String toString() {
        return "Adoção #" + idAdocao + " (" + situacao + ")";
    }
}
