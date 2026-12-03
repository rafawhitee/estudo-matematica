package br.com.rafawhitee.estudomatematica.basica;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Objects;

public final class _04Divisao {
    private _04Divisao() {
    }

    public static BigDecimal dividir(BigDecimal dividendo, BigDecimal divisor, int escala) {
        Objects.requireNonNull(dividendo, "dividendo não pode ser nulo");
        Objects.requireNonNull(divisor, "divisor não pode ser nulo");
        validarEscala(escala);
        if (divisor.signum() == 0) {
            throw new ArithmeticException("Não é possível dividir por zero");
        }
        return dividendo.divide(divisor, escala, RoundingMode.HALF_UP);
    }

    public static BigDecimal raizQuadrada(BigDecimal radicando, int escala) {
        Objects.requireNonNull(radicando, "radicando não pode ser nulo");
        validarEscala(escala);
        if (radicando.signum() < 0) {
            throw new ArithmeticException("A raiz quadrada real não está definida para radicandos negativos");
        }

        int expoenteDecimal = radicando.signum() == 0
                ? 0
                : radicando.precision() - radicando.scale() - 1;
        int digitosInteiros = Math.max(1, Math.floorDiv(expoenteDecimal, 2) + 1);
        int precisao = Math.addExact(Math.addExact(digitosInteiros, escala), 10);
        return radicando.sqrt(new MathContext(precisao, RoundingMode.HALF_UP))
                .setScale(escala, RoundingMode.HALF_UP);
    }

    private static void validarEscala(int escala) {
        if (escala < 0) {
            throw new IllegalArgumentException("A escala não pode ser negativa");
        }
    }
}
