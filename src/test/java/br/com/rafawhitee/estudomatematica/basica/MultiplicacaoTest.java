package br.com.rafawhitee.estudomatematica.basica;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MultiplicacaoTest {
    @Test
    void multiplicaComDezenas() {
        assertEquals(new BigDecimal("312"), _03Multiplicacao.multiplicar(new BigDecimal("24"), new BigDecimal("13")));
    }

    @Test
    void multiplicaDecimaisContandoAsCasas() {
        assertEquals(new BigDecimal("0.36"), _03Multiplicacao.multiplicar(new BigDecimal("1.2"), new BigDecimal("0.3")));
    }
}
