package br.com.rafawhitee.estudomatematica.basica;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DivisaoTest {
    @Test
    void divideDecimaisComDivisorDecimal() {
        assertEquals(new BigDecimal("7.00"),
                _04Divisao.dividir(new BigDecimal("4.2"), new BigDecimal("0.6"), 2));
    }

    @Test
    void arredondaDivisaoNaoExataNaEscalaInformada() {
        assertEquals(new BigDecimal("0.33"),
                _04Divisao.dividir(BigDecimal.ONE, new BigDecimal("3"), 2));
    }

    @Test
    void calculaRaizExataComEscala() {
        assertEquals(new BigDecimal("1.20"),
                _04Divisao.raizQuadrada(new BigDecimal("1.44"), 2));
    }

    @Test
    void aproximaRaizIrracional() {
        assertEquals(new BigDecimal("1.4142"),
                _04Divisao.raizQuadrada(new BigDecimal("2"), 4));
    }

    @Test
    void rejeitaDivisorZero() {
        assertThrows(ArithmeticException.class,
                () -> _04Divisao.dividir(BigDecimal.ONE, BigDecimal.ZERO, 2));
    }

    @Test
    void rejeitaRadicandoNegativo() {
        assertThrows(ArithmeticException.class,
                () -> _04Divisao.raizQuadrada(new BigDecimal("-1"), 2));
    }
}
