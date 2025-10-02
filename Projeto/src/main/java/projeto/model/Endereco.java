package projeto.model;

import projeto.model.endereco.*;

public class Endereco {
    private final Rua rua;
    private final Numero numero;
    private final Cidade cidade;
    private final Estado estado;
    private final Cep cep;

    public Endereco(Rua rua, Numero numero, Cidade cidade, Estado estado, Cep cep) {
        this.rua = rua;
        this.numero = numero;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    @Override
    public String toString() {
        return rua + ", " + numero + " - " + cidade + "/" + estado + " CEP: " + cep;
    }
}
