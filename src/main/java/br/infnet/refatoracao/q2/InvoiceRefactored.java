package br.infnet.refatoracao.q2;

import java.util.Objects;

public class InvoiceRefactored {
    private final String clientName;
    private final String clientEmail;
    private final double amount;
    private final InvoiceType type;

    public InvoiceRefactored(String clientName, String clientEmail, double amount, InvoiceType type) {
        this.clientName = Objects.requireNonNull(clientName, "clientName must not be null");
        this.clientEmail = Objects.requireNonNull(clientEmail, "clientEmail must not be null");
        this.amount = amount;
        this.type = Objects.requireNonNull(type, "type must not be null");
    }

    public boolean hasValidEmail() {
        return clientEmail.contains("@");
    }

    public String buildInvoiceNote() {
        return """
                --- NOTA FISCAL ---
                Cliente: %s
                Valor: R$ %.2f
                Tipo: %s
                ---------------------
                """.formatted(clientName, amount, type.label());
    }

    public void process(EmailService emailService) {
        if (!hasValidEmail()) {
            System.out.println("Email inválido. Falha no envio.");
            return;
        }

        System.out.println(type.processingDescription());
        System.out.println(buildInvoiceNote());
        emailService.send(clientEmail, buildInvoiceNote());
    }
}
