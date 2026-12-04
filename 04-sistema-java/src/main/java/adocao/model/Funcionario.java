package adocao.model;

import java.time.LocalDate;

public class Funcionario {
    private int idFuncionario;
    private int idPessoa;
    private String cargo;
    private String crmv;
    private LocalDate dataAdmissao;
    private String ativo;
    private LocalDate dataInativacao;
    private String motivoInativacao;

    public Funcionario() {}

    public Funcionario(int idFuncionario, int idPessoa, String cargo, String crmv, LocalDate dataAdmissao, String ativo, LocalDate dataInativacao, String motivoInativacao) {
        this.idFuncionario = idFuncionario;
        this.idPessoa = idPessoa;
        this.cargo = cargo;
        this.crmv = crmv;
        this.dataAdmissao = dataAdmissao;
        this.ativo = ativo;
        this.dataInativacao = dataInativacao;
        this.motivoInativacao = motivoInativacao;
    }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public int getIdPessoa() { return idPessoa; }
    public void setIdPessoa(int idPessoa) { this.idPessoa = idPessoa; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getCrmv() { return crmv; }
    public void setCrmv(String crmv) { this.crmv = crmv; }

    public LocalDate getDataAdmissao() { return dataAdmissao; }
    public void setDataAdmissao(LocalDate dataAdmissao) { this.dataAdmissao = dataAdmissao; }

    public String getAtivo() { return ativo; }
    public void setAtivo(String ativo) { this.ativo = ativo; }

    public LocalDate getDataInativacao() { return dataInativacao; }
    public void setDataInativacao(LocalDate dataInativacao) { this.dataInativacao = dataInativacao; }

    public String getMotivoInativacao() { return motivoInativacao; }
    public void setMotivoInativacao(String motivoInativacao) { this.motivoInativacao = motivoInativacao; }

    @Override
    public String toString() {
        return "Funcionário #" + idFuncionario + " - " + cargo;
    }
}