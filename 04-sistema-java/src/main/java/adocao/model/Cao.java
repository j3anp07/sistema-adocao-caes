package adocao.model;

import java.time.LocalDate;

public class Cao {
    private int idCao;
    private String nome;
    private String raca;
    private String sexo;
    private int idade;
    private String porte;
    private String condicaoSaude;
    private LocalDate dataEntrada;
    private String origem;
    private String statusAdocao;
    private Double peso;
    private String castrado;
    private String ativo;
    private LocalDate dataInativacao;
    private String motivoInativacao;
    private String pelagemCor;
    private String temperamento;

    public Cao() {}

    public Cao(int idCao, String nome, String raca, String sexo, int idade, String porte, String condicaoSaude, LocalDate dataEntrada, String origem, String statusAdocao, Double peso, String castrado, String ativo, LocalDate dataInativacao, String motivoInativacao, String pelagemCor, String temperamento) {
        this.idCao = idCao;
        this.nome = nome;
        this.raca = raca;
        this.sexo = sexo;
        this.idade = idade;
        this.porte = porte;
        this.condicaoSaude = condicaoSaude;
        this.dataEntrada = dataEntrada;
        this.origem = origem;
        this.statusAdocao = statusAdocao;
        this.peso = peso;
        this.castrado = castrado;
        this.ativo = ativo;
        this.dataInativacao = dataInativacao;
        this.motivoInativacao = motivoInativacao;
        this.pelagemCor = pelagemCor;
        this.temperamento = temperamento;
    }

    public int getIdCao() { return idCao; }
    public void setIdCao(int idCao) { this.idCao = idCao; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getRaca() { return raca; }
    public void setRaca(String raca) { this.raca = raca; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getPorte() { return porte; }
    public void setPorte(String porte) { this.porte = porte; }

    public String getCondicaoSaude() { return condicaoSaude; }
    public void setCondicaoSaude(String condicaoSaude) { this.condicaoSaude = condicaoSaude; }

    public LocalDate getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(LocalDate dataEntrada) { this.dataEntrada = dataEntrada; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public String getStatusAdocao() { return statusAdocao; }
    public void setStatusAdocao(String statusAdocao) { this.statusAdocao = statusAdocao; }

    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }

    public String getCastrado() { return castrado; }
    public void setCastrado(String castrado) { this.castrado = castrado; }

    public String getAtivo() { return ativo; }
    public void setAtivo(String ativo) { this.ativo = ativo; }

    public LocalDate getDataInativacao() { return dataInativacao; }
    public void setDataInativacao(LocalDate dataInativacao) { this.dataInativacao = dataInativacao; }

    public String getMotivoInativacao() { return motivoInativacao; }
    public void setMotivoInativacao(String motivoInativacao) { this.motivoInativacao = motivoInativacao; }

    public String getPelagemCor() { return pelagemCor; }
    public void setPelagemCor(String pelagemCor) { this.pelagemCor = pelagemCor; }

    public String getTemperamento() { return temperamento; }
    public void setTemperamento(String temperamento) { this.temperamento = temperamento; }

    @Override
    public String toString() {
        return nome + " (" + raca + " - " + statusAdocao + ")";
    }
}
