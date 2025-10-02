package projeto.model.endereco;

public class Cep {
    private final String valor;

    public Cep(String valor) {
        if (!valor.matches("\\d{8}")) throw new IllegalArgumentException("CEP inválido, use 00000-000");
        this.valor = valor;
    }

    public String getValor() { return valor; }

    @Override
    public String toString() { return valor; }
}
