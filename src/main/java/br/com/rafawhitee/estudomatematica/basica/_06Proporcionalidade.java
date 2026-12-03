package br.com.rafawhitee.estudomatematica.basica;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class _06Proporcionalidade {
    private _06Proporcionalidade() {
    }

    public static BigDecimal resolverDireta(
            BigDecimal valorInicial,
            BigDecimal resultadoInicial,
            BigDecimal novoValor,
            int escala) {
        validarValores(valorInicial, resultadoInicial, novoValor, escala);
        if (valorInicial.signum() == 0) {
            throw new IllegalArgumentException("O valor inicial não pode ser zero na proporcionalidade direta");
        }
        return resultadoInicial.multiply(novoValor)
                .divide(valorInicial, escala, RoundingMode.HALF_UP);
    }

    public static BigDecimal resolverInversa(
            BigDecimal valorInicial,
            BigDecimal resultadoInicial,
            BigDecimal novoValor,
            int escala) {
        validarValores(valorInicial, resultadoInicial, novoValor, escala);
        if (novoValor.signum() == 0) {
            throw new IllegalArgumentException("O novo valor não pode ser zero na proporcionalidade inversa");
        }
        return valorInicial.multiply(resultadoInicial)
                .divide(novoValor, escala, RoundingMode.HALF_UP);
    }

    private static void validarValores(
            BigDecimal valorInicial,
            BigDecimal resultadoInicial,
            BigDecimal novoValor,
            int escala) {
        Objects.requireNonNull(valorInicial, "valorInicial não pode ser nulo");
        Objects.requireNonNull(resultadoInicial, "resultadoInicial não pode ser nulo");
        Objects.requireNonNull(novoValor, "novoValor não pode ser nulo");
        if (escala < 0) {
            throw new IllegalArgumentException("A escala não pode ser negativa");
        }
    }
}
