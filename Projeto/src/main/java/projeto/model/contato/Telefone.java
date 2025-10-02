package projeto.model.contato;

public class Telefone {
    private final String valor;

    public Telefone(String valor) {
        if (!valor.matches("\\d{10,11}")) throw new IllegalArgumentException("Telefone inválido, use 10 ou 11 dígitos");
        this.valor = valor;
    }

    public String getValor() { return valor; }

    @Override
    public String toString() { return valor; }
}
