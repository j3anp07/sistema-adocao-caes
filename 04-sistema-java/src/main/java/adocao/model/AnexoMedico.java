package adocao.model;

public class AnexoMedico {
    private int idAnexo;
    private int idRegistro;
    private String nomeArquivo;
    private String caminhoArquivo;
    private String tipoArquivo;
    private int tamanhoArquivo;

    public AnexoMedico() {}

    public AnexoMedico(int idAnexo, int idRegistro, String nomeArquivo, String caminhoArquivo, String tipoArquivo, int tamanhoArquivo) {
        this.idAnexo = idAnexo;
        this.idRegistro = idRegistro;
        this.nomeArquivo = nomeArquivo;
        this.caminhoArquivo = caminhoArquivo;
        this.tipoArquivo = tipoArquivo;
        this.tamanhoArquivo = tamanhoArquivo;
    }

    public int getIdAnexo() { return idAnexo; }
    public void setIdAnexo(int idAnexo) { this.idAnexo = idAnexo; }

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public String getNomeArquivo() { return nomeArquivo; }
    public void setNomeArquivo(String nomeArquivo) { this.nomeArquivo = nomeArquivo; }

    public String getCaminhoArquivo() { return caminhoArquivo; }
    public void setCaminhoArquivo(String caminhoArquivo) { this.caminhoArquivo = caminhoArquivo; }

    public String getTipoArquivo() { return tipoArquivo; }
    public void setTipoArquivo(String tipoArquivo) { this.tipoArquivo = tipoArquivo; }

    public int getTamanhoArquivo() { return tamanhoArquivo; }
    public void setTamanhoArquivo(int tamanhoArquivo) { this.tamanhoArquivo = tamanhoArquivo; }

    @Override
    public String toString() {
        return nomeArquivo + "." + tipoArquivo;
    }
}
