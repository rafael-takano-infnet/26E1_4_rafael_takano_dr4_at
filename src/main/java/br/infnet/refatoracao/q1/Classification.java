package br.infnet.refatoracao.q1;

public enum Classification {
    LOW("BAIXO"),
    MEDIUM("MÉDIO"),
    HIGH("ALTO"),
    RARE_CASE("CASO RARO");

    private final String label;

    Classification(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
