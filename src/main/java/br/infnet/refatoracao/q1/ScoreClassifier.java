package br.infnet.refatoracao.q1;

public class ScoreClassifier {

    public Classification classify(int value) {
        if (value == -9999) {
            return Classification.RARE_CASE;
        }
        if (value > 10) {
            return Classification.HIGH;
        }
        if (value == 10) {
            return Classification.MEDIUM;
        }
        return Classification.LOW;
    }

    public String classifyLabel(int value) {
        return classify(value).label();
    }
}
