package projeto.model.documentos;

public abstract class Documento {
    protected final String valor;

    public Documento(String valor) {
        this.valor = valor;
    }

    public String getValor() { return valor; }

    @Override
    public String toString() { return valor; }
}
