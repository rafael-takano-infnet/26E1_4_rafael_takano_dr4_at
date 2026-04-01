# Atividade de Refatoração

Projeto Maven com as 6 respostas práticas solicitadas no enunciado.

## Requisitos

- Java 17+
- Maven 3.9+

## Estrutura

- `src/main/java/br/infnet/refatoracao/q1` a `q6`: implementações por questão
- `src/test/java/br/infnet/refatoracao`: testes automatizados
- `src/main/java/br/infnet/refatoracao/AssignmentAnswers.java`: explicações textuais e referência rápida para cada resposta

## Como executar

Rodar os testes:

```bash
mvn test
```

Executar a demonstração da questão 6:

```bash
mvn -q exec:java -Dexec.mainClass=br.infnet.refatoracao.q6.DocumentDemo
```

## Evidências sugeridas

- Saída de `mvn test` como evidência principal
- Saída de `DocumentDemo` como evidência complementar para a questão 6
