package projeto.model.endereco;

public class Numero {
    private final String valor;

    public Numero(String valor) {
        if (valor == null || valor.isBlank()) throw new IllegalArgumentException("Número não pode ser vazio");
        this.valor = valor;
    }

    public String getValor() { return valor; }

    @Override
    public String toString() { return valor; }
}
