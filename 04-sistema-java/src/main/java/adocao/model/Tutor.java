package adocao.model;

import java.time.LocalDate;

public class Tutor {
    private int idTutor;
    private int idPessoa;
    private String ocupacao;
    private double renda;
    private String tipoMoradia;
    private String statusAptidao;
    private String observacoesAnimais;
    private String ativo;
    private LocalDate dataInativacao;
    private String motivoInativacao;

    public Tutor() {}

    public Tutor(int idTutor, int idPessoa, String ocupacao, double renda, String tipoMoradia, String statusAptidao, String observacoesAnimais, String ativo, LocalDate dataInativacao, String motivoInativacao) {
        this.idTutor = idTutor;
        this.idPessoa = idPessoa;
        this.ocupacao = ocupacao;
        this.renda = renda;
        this.tipoMoradia = tipoMoradia;
        this.statusAptidao = statusAptidao;
        this.observacoesAnimais = observacoesAnimais;
        this.ativo = ativo;
        this.dataInativacao = dataInativacao;
        this.motivoInativacao = motivoInativacao;
    }

    public int getIdTutor() { return idTutor; }
    public void setIdTutor(int idTutor) { this.idTutor = idTutor; }

    public int getIdPessoa() { return idPessoa; }
    public void setIdPessoa(int idPessoa) { this.idPessoa = idPessoa; }

    public String getOcupacao() { return ocupacao; }
    public void setOcupacao(String ocupacao) { this.ocupacao = ocupacao; }

    public double getRenda() { return renda; }
    public void setRenda(double renda) { this.renda = renda; }

    public String getTipoMoradia() { return tipoMoradia; }
    public void setTipoMoradia(String tipoMoradia) { this.tipoMoradia = tipoMoradia; }

    public String getStatusAptidao() { return statusAptidao; }
    public void setStatusAptidao(String statusAptidao) { this.statusAptidao = statusAptidao; }

    public String getObservacoesAnimais() { return observacoesAnimais; }
    public void setObservacoesAnimais(String observacoesAnimais) { this.observacoesAnimais = observacoesAnimais; }

    public String getAtivo() { return ativo; }
    public void setAtivo(String ativo) { this.ativo = ativo; }

    public LocalDate getDataInativacao() { return dataInativacao; }
    public void setDataInativacao(LocalDate dataInativacao) { this.dataInativacao = dataInativacao; }

    public String getMotivoInativacao() { return motivoInativacao; }
    public void setMotivoInativacao(String motivoInativacao) { this.motivoInativacao = motivoInativacao; }

    @Override
    public String toString() {
        return "Tutor #" + idTutor + " (" + statusAptidao + ")";
    }
}
