package br.com.rafawhitee.estudomatematica.basica;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProporcionalidadeTest {
    @Test
    void resolveGrandezasDiretamenteProporcionais() {
        assertEquals(new BigDecimal("40.00"),
                _06Proporcionalidade.resolverDireta(
                        new BigDecimal("3"), new BigDecimal("24"), new BigDecimal("5"), 2));
    }

    @Test
    void resolveGrandezasInversamenteProporcionais() {
        assertEquals(new BigDecimal("3.00"),
                _06Proporcionalidade.resolverInversa(
                        new BigDecimal("4"), new BigDecimal("6"), new BigDecimal("8"), 2));
    }

    @Test
    void arredondaResultadoNaEscalaPedida() {
        assertEquals(new BigDecimal("3.33"),
                _06Proporcionalidade.resolverDireta(
                        new BigDecimal("3"), new BigDecimal("10"), new BigDecimal("1"), 2));
    }

    @Test
    void rejeitaValorInicialZeroNaRelacaoDireta() {
        assertThrows(IllegalArgumentException.class,
                () -> _06Proporcionalidade.resolverDireta(
                        BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.ONE, 2));
    }

    @Test
    void rejeitaNovoValorZeroNaRelacaoInversa() {
        assertThrows(IllegalArgumentException.class,
                () -> _06Proporcionalidade.resolverInversa(
                        BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ZERO, 2));
    }
}
