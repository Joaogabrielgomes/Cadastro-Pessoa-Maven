package projeto;

import projeto.model.*;
import projeto.model.documentos.*;
import projeto.model.endereco.*;
import projeto.model.contato.*;
import projeto.singleton.PessoaManager;

import java.util.*;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final PessoaManager manager = PessoaManager.getInstance();

    public static void main(String[] args) {

        Map<String, Runnable> menu = new LinkedHashMap<>();
        menu.put("1", Main::cadastrarPessoa);
        menu.put("2", Main::listarPessoas);
        menu.put("0", () -> System.out.println("Programa encerrado."));

        String opcao = "";
        while (!"0".equals(opcao)) {
            System.out.println("\n--- MENU ---");
            menu.forEach((k, v) -> {
                switch (k) {
                    case "1" -> System.out.println(k + ". Cadastrar Pessoa");
                    case "2" -> System.out.println(k + ". Listar Pessoas");
                    case "0" -> System.out.println(k + ". Sair");
                }
            });
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextLine();

            Runnable acao = menu.get(opcao);
            if (acao != null) {
                acao.run();
            } else {
                System.out.println("Opção inválida!");
            }
        }
    }

    private static void cadastrarPessoa() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        // Endereços
        List<Endereco> enderecos = new ArrayList<>();
        boolean adicionarEndereco = true;
        while (adicionarEndereco) {
            System.out.println("--- Endereço ---");
            Rua rua = new Rua(leEntrada("Rua: "));
            Numero numero = new Numero(leEntrada("Número: "));
            Cidade cidade = new Cidade(leEntrada("Cidade: "));
            Estado estado = new Estado(leEntrada("Estado (sigla, ex: SP): "));
            Cep cep = new Cep(leEntrada("CEP (00000-000): "));
            enderecos.add(new Endereco(rua, numero, cidade, estado, cep));

            System.out.print("Deseja adicionar outro endereço? (S/N): ");
            adicionarEndereco = scanner.nextLine().equalsIgnoreCase("S");
        }

        // Contatos
        List<Contato> contatos = new ArrayList<>();
        boolean adicionarContato = true;
        while (adicionarContato) {
            System.out.println("--- Contato ---");
            Telefone telefone;
            while (true) {
                try {
                    telefone = new Telefone(leEntrada("Telefone (somente números, 10 ou 11 dígitos): "));
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }

            Email email;
            while (true) {
                try {
                    email = new Email(leEntrada("Email: "));
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }

            contatos.add(new Contato(telefone, email));

            System.out.print("Deseja adicionar outro contato? (S/N): ");
            adicionarContato = scanner.nextLine().equalsIgnoreCase("S");
        }

        // Tipo sanguíneo
        System.out.println("--- Tipo Sanguíneo ---");
        for (TipoSanguineo ts : TipoSanguineo.values()) {
            System.out.println(ts.ordinal() + 1 + ". " + ts);
        }
        int tipoIndex = Integer.parseInt(leEntrada("Escolha o tipo sanguíneo (número): ")) - 1;
        TipoSanguineo tipoSanguineo = TipoSanguineo.values()[tipoIndex];

        // Documentos
        List<Documento> documentos = new ArrayList<>();
        boolean adicionarDocumento = true;
        while (adicionarDocumento) {
            System.out.println("--- Documento ---");
            String tipo = leEntrada("Tipo (CPF/RG): ");
            String valor = leEntrada("Valor: ");
            try {
                documentos.add(DocumentoFactory.criarDocumento(tipo, valor));
            } catch (IllegalArgumentException e) {
                System.out.println("Documento inválido. Tente novamente.");
                continue;
            }

            System.out.print("Deseja adicionar outro documento? (S/N): ");
            adicionarDocumento = scanner.nextLine().equalsIgnoreCase("S");
        }

        // Filiação
        System.out.println("--- Filiação ---");
        String nomePai = leEntrada("Nome do Pai: ");
        String nomeMae = leEntrada("Nome da Mãe: ");
        Filiacao filiacao = new Filiacao(nomePai, nomeMae);

        // Criar Pessoa e adicionar no singleton
        Pessoa pessoa = new Pessoa(manager.gerarId(), nome, enderecos, tipoSanguineo, contatos, documentos, filiacao);
        manager.adicionarPessoa(pessoa);

        System.out.println("Pessoa cadastrada com sucesso!");
    }

    private static void listarPessoas() {
        List<Pessoa> pessoas = manager.listarPessoas();
        if (pessoas.isEmpty()) {
            System.out.println("Nenhuma pessoa cadastrada.");
        } else {
            System.out.println("--- Lista de Pessoas ---");
            for (Pessoa p : pessoas) {
                System.out.println(p);
                System.out.println("------------------------");
            }
        }
    }

    // Método auxiliar para ler entrada do usuário e garantir não estar vazia
    private static String leEntrada(String mensagem) {
        String entrada;
        do {
            System.out.print(mensagem);
            entrada = scanner.nextLine();
            if (entrada.isBlank()) {
                System.out.println("Entrada inválida, tente novamente.");
            }
        } while (entrada.isBlank());
        return entrada;
    }
}
