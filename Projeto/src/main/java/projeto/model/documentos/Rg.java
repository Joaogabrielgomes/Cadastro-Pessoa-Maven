package projeto.model.documentos;

public class Rg extends Documento {
    public Rg(String valor) {
        super(valor);
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("RG inválido");
    }

    @Override
    public String toString() { return "RG: " + valor; }
}
