package projeto.model;

import java.util.List;
import projeto.model.documentos.Documento;


public class Pessoa {
    private final long id;
    private final String nome;
    private final List<Endereco> enderecos;
    private final TipoSanguineo tipoSanguineo;
    private final List<Contato> contatos;
    private final List<Documento> documentos;
    private final Filiacao filiacao;

    public Pessoa(long id, String nome, List<Endereco> enderecos, TipoSanguineo tipoSanguineo,
                  List<Contato> contatos, List<Documento> documentos, Filiacao filiacao) {
        this.id = id;
        this.nome = nome;
        this.enderecos = enderecos;
        this.tipoSanguineo = tipoSanguineo;
        this.contatos = contatos;
        this.documentos = documentos;
        this.filiacao = filiacao;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nNome: " + nome +
                "\nEndereços: " + enderecos +
                "\nTipo Sanguíneo: " + tipoSanguineo +
                "\nContatos: " + contatos +
                "\nDocumentos: " + documentos +
                "\nFiliação: " + filiacao;
    }
}
