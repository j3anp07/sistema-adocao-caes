package adocao.model;

import java.time.LocalDate;

public class RegistroMedico {
    private int idRegistro;
    private int idCao;
    private int idFuncionario;
    private String tipoAtendimento;
    private LocalDate dataAtendimento;
    private String descricao;
    private String tipoAlerta;
    private Integer idItemEssencial;
    private String lote;
    private LocalDate dataProximaDose;
    private Integer idRegistroAnterior;

    public RegistroMedico() {}

    public RegistroMedico(int idRegistro, int idCao, int idFuncionario, String tipoAtendimento, LocalDate dataAtendimento, String descricao, String tipoAlerta, Integer idItemEssencial, String lote, LocalDate dataProximaDose, Integer idRegistroAnterior) {
        this.idRegistro = idRegistro;
        this.idCao = idCao;
        this.idFuncionario = idFuncionario;
        this.tipoAtendimento = tipoAtendimento;
        this.dataAtendimento = dataAtendimento;
        this.descricao = descricao;
        this.tipoAlerta = tipoAlerta;
        this.idItemEssencial = idItemEssencial;
        this.lote = lote;
        this.dataProximaDose = dataProximaDose;
        this.idRegistroAnterior = idRegistroAnterior;
    }

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public int getIdCao() { return idCao; }
    public void setIdCao(int idCao) { this.idCao = idCao; }

    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public String getTipoAtendimento() { return tipoAtendimento; }
    public void setTipoAtendimento(String tipoAtendimento) { this.tipoAtendimento = tipoAtendimento; }

    public LocalDate getDataAtendimento() { return dataAtendimento; }
    public void setDataAtendimento(LocalDate dataAtendimento) { this.dataAtendimento = dataAtendimento; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getTipoAlerta() { return tipoAlerta; }
    public void setTipoAlerta(String tipoAlerta) { this.tipoAlerta = tipoAlerta; }

    public Integer getIdItemEssencial() { return idItemEssencial; }
    public void setIdItemEssencial(Integer idItemEssencial) { this.idItemEssencial = idItemEssencial; }

    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }

    public LocalDate getDataProximaDose() { return dataProximaDose; }
    public void setDataProximaDose(LocalDate dataProximaDose) { this.dataProximaDose = dataProximaDose; }

    public Integer getIdRegistroAnterior() { return idRegistroAnterior; }
    public void setIdRegistroAnterior(Integer idRegistroAnterior) { this.idRegistroAnterior = idRegistroAnterior; }

    @Override
    public String toString() {
        return tipoAtendimento + " - " + dataAtendimento;
    }
}
