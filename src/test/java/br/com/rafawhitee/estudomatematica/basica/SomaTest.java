package br.com.rafawhitee.estudomatematica.basica;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SomaTest {
    @Test
    void somaInteirosComReagrupamento() {
        assertEquals(new BigDecimal("285"), _01Soma.adicionar(new BigDecimal("248"), new BigDecimal("37")));
    }

    @Test
    void somaDecimaisComEscalasDiferentes() {
        assertEquals(new BigDecimal("16.25"), _01Soma.adicionar(new BigDecimal("12.50"), new BigDecimal("3.75")));
    }
}
