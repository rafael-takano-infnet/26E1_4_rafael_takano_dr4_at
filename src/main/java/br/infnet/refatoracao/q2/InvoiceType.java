package br.infnet.refatoracao.q2;

public enum InvoiceType {
    SIMPLE("Nota fiscal simples", "Simples"),
    TAXED("Nota fiscal com imposto", "Com imposto"),
    UNKNOWN("Tipo desconhecido", "Desconhecido");

    private final String processingDescription;
    private final String label;

    InvoiceType(String processingDescription, String label) {
        this.processingDescription = processingDescription;
        this.label = label;
    }

    public String processingDescription() {
        return processingDescription;
    }

    public String label() {
        return label;
    }
}
