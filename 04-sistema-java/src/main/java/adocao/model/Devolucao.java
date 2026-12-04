package adocao.model;

import java.time.LocalDate;

public class Devolucao {
    private int idDevolucao;
    private int idAdocao;
    private LocalDate dataDevolucao;
    private String motivo;
    private String condicaoSaude;
    private int idFuncionario;

    public Devolucao() {}

    public Devolucao(int idDevolucao, int idAdocao, LocalDate dataDevolucao, String motivo, String condicaoSaude, int idFuncionario) {
        this.idDevolucao = idDevolucao;
        this.idAdocao = idAdocao;
        this.dataDevolucao = dataDevolucao;
        this.motivo = motivo;
        this.condicaoSaude = condicaoSaude;
        this.idFuncionario = idFuncionario;
    }

    public int getIdDevolucao() { return idDevolucao; }
    public void setIdDevolucao(int idDevolucao) { this.idDevolucao = idDevolucao; }

    public int getIdAdocao() { return idAdocao; }
    public void setIdAdocao(int idAdocao) { this.idAdocao = idAdocao; }

    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getCondicaoSaude() { return condicaoSaude; }
    public void setCondicaoSaude(String condicaoSaude) { this.condicaoSaude = condicaoSaude; }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    @Override
    public String toString() {
        return "Devolução #" + idDevolucao + " (Adoção #" + idAdocao + ")";
    }
}