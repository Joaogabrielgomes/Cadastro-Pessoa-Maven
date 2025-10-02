package projeto.model.endereco;

public class Estado {
    private final String valor;

    public Estado(String valor) {
        if (valor == null || valor.isBlank() || valor.length() != 2)
            throw new IllegalArgumentException("Estado inválido, use a sigla (ex: SP)");
        this.valor = valor.toUpperCase();
    }

    public String getValor() { return valor; }

    @Override
    public String toString() { return valor; }
}
