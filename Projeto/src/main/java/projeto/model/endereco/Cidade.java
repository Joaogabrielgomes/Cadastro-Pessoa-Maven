package projeto.model.endereco;

public class Cidade {
    private final String valor;

    public Cidade(String valor) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("Cidade não pode ser vazia");
        this.valor = valor;
    }

    public String getValor() { return valor; }

    @Override
    public String toString() { return valor; }
}
