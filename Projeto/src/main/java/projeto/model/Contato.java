package projeto.model;

import projeto.model.contato.Telefone;
import projeto.model.contato.Email;

public class Contato {
    private final Telefone telefone;
    private final Email email;

    public Contato(Telefone telefone, Email email) {
        this.telefone = telefone;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Telefone: " + telefone + ", Email: " + email;
    }
}
