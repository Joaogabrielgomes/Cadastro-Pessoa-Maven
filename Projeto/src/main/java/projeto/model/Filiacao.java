package projeto.model;

public class Filiacao {
    private final String pai;
    private final String mae;

    public Filiacao(String pai, String mae) {
        if (pai == null || pai.isBlank() || mae == null || mae.isBlank())
            throw new IllegalArgumentException("Nome do pai e da mãe não podem ser vazios");
        this.pai = pai;
        this.mae = mae;
    }

    @Override
    public String toString() {
        return "Pai: " + pai + ", Mãe: " + mae;
    }
}
