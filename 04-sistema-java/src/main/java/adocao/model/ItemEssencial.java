package adocao.model;

public class ItemEssencial {
    private int idItem;
    private String nome;
    private String tipo;
    private String ativo;

    public ItemEssencial() {}

    public ItemEssencial(int idItem, String nome, String tipo, String ativo) {
        this.idItem = idItem;
        this.nome = nome;
        this.tipo = tipo;
        this.ativo = ativo;
    }

    public int getIdItem() { return idItem; }
    public void setIdItem(int idItem) { this.idItem = idItem; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getAtivo() { return ativo; }
    public void setAtivo(String ativo) { this.ativo = ativo; }

    @Override
    public String toString() {
        return nome + " (" + tipo + ")";
    }
}
