package projeto.model.endereco;

public class Rua {
    private final String valor;

    public Rua(String valor) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("Rua não pode ser vazia");
        this.valor = valor;
    }

    public String getValor() { return valor; }

    @Override
    public String toString() { return valor; }
}
