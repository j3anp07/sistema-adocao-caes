package adocao.model;

import java.time.LocalDate;

public class AvaliacaoTutor {
    private int idAvaliacao;
    private int idTutor;
    private int idFuncionario;
    private String resultado;
    private LocalDate dataAvaliacao;
    private String justificativa;

    public AvaliacaoTutor() {}

    public AvaliacaoTutor(int idAvaliacao, int idTutor, int idFuncionario, String resultado, LocalDate dataAvaliacao, String justificativa) {
        this.idAvaliacao = idAvaliacao;
        this.idTutor = idTutor;
        this.idFuncionario = idFuncionario;
        this.resultado = resultado;
        this.dataAvaliacao = dataAvaliacao;
        this.justificativa = justificativa;
    }

    public int getIdAvaliacao() { return idAvaliacao; }
    public void setIdAvaliacao(int idAvaliacao) { this.idAvaliacao = idAvaliacao; }

    public int getIdTutor() { return idTutor; }
    public void setIdTutor(int idTutor) { this.idTutor = idTutor; }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }

    public LocalDate getDataAvaliacao() { return dataAvaliacao; }
    public void setDataAvaliacao(LocalDate dataAvaliacao) { this.dataAvaliacao = dataAvaliacao; }

    public String getJustificativa() { return justificativa; }
    public void setJustificativa(String justificativa) { this.justificativa = justificativa; }

    @Override
    public String toString() {
        return "Avaliação #" + idAvaliacao + " - " + resultado;
    }
}
