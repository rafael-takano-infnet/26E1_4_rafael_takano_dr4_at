package br.infnet.refatoracao.q1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreClassifierTest {

    private final ScoreClassifier classifier = new ScoreClassifier();

    @Test
    void shouldClassifyValuesGreaterThanTenAsHigh() {
        assertEquals("ALTO", classifier.classifyLabel(11));
    }

    @Test
    void shouldClassifyValueTenAsMedium() {
        assertEquals("MÉDIO", classifier.classifyLabel(10));
    }

    @Test
    void shouldClassifyLowerValuesAsLow() {
        assertEquals("BAIXO", classifier.classifyLabel(3));
    }

    @Test
    void shouldClassifyRareCase() {
        assertEquals("CASO RARO", classifier.classifyLabel(-9999));
    }
}
