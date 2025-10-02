package projeto.singleton;

import projeto.model.Pessoa;
import java.util.ArrayList;
import java.util.List;

public class PessoaManager {
    private static PessoaManager instance;
    private final List<Pessoa> pessoas;
    private long nextId = 1;

    private PessoaManager() {
        pessoas = new ArrayList<>();
    }

    public static PessoaManager getInstance() {
        if (instance == null) instance = new PessoaManager();
        return instance;
    }

    public long gerarId() {
        return nextId++;
    }

    public void adicionarPessoa(Pessoa pessoa) {
        pessoas.add(pessoa);
    }

    public List<Pessoa> listarPessoas() {
        return new ArrayList<>(pessoas);
    }
}
