package projeto.model.documentos;

public class Cpf extends Documento {
    public Cpf(String valor) {
        super(valor);
        if (!valor.matches("\\d{11}")) throw new IllegalArgumentException("CPF inválido, use 11 dígitos");
    }

    @Override
    public String toString() { return "CPF: " + valor; }
}
