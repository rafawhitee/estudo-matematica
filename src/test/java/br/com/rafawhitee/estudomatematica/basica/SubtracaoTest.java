package br.com.rafawhitee.estudomatematica.basica;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SubtracaoTest {
    @Test
    void subtraiComReagrupamentoEntreCasas() {
        assertEquals(new BigDecimal("224"), _02Subtracao.subtrair(new BigDecimal("502"), new BigDecimal("278")));
    }

    @Test
    void permiteResultadoNegativo() {
        assertEquals(new BigDecimal("-2"), _02Subtracao.subtrair(new BigDecimal("3"), new BigDecimal("5")));
    }

    @Test
    void subtraiDecimais() {
        assertEquals(new BigDecimal("4.45"), _02Subtracao.subtrair(new BigDecimal("8.20"), new BigDecimal("3.75")));
    }
}
