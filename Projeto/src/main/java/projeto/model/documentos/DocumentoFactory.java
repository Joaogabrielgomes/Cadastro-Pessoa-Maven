package projeto.model.documentos;

public class DocumentoFactory {
    public static Documento criarDocumento(String tipo, String valor) {
        return switch (tipo.toUpperCase()) {
            case "CPF" -> new Cpf(valor);
            case "RG" -> new Rg(valor);
            default -> throw new IllegalArgumentException("Tipo de documento desconhecido");
        };
    }
}
