package br.com.rafawhitee.estudomatematica.basica;

import java.math.BigInteger;
import java.util.Objects;

public final class _05MdcMmc {
    private static final BigInteger ZERO = BigInteger.ZERO;
    private static final BigInteger ONE = BigInteger.ONE;

    private _05MdcMmc() {
    }

    public static BigInteger mdc(BigInteger a, BigInteger b) {
        Objects.requireNonNull(a, "a não pode ser nulo");
        Objects.requireNonNull(b, "b não pode ser nulo");
        return a.abs().gcd(b.abs());
    }

    public static BigInteger mmc(BigInteger a, BigInteger b) {
        Objects.requireNonNull(a, "a não pode ser nulo");
        Objects.requireNonNull(b, "b não pode ser nulo");
        if (a.signum() == 0 || b.signum() == 0) {
            return ZERO;
        }
        return a.divide(mdc(a, b)).multiply(b).abs();
    }

    public static boolean saoCoprimos(BigInteger a, BigInteger b) {
        return mdc(a, b).equals(ONE);
    }

    public static Decomposicao decomporPorMdc(BigInteger a, BigInteger b) {
        BigInteger divisor = mdc(a, b);
        if (divisor.signum() == 0) {
            throw new IllegalArgumentException("Não é possível decompor o par (0, 0) pelo MDC");
        }
        return new Decomposicao(divisor, a.divide(divisor), b.divide(divisor));
    }

    public record Decomposicao(BigInteger divisor, BigInteger x, BigInteger y) {
        public Decomposicao {
            Objects.requireNonNull(divisor, "divisor não pode ser nulo");
            Objects.requireNonNull(x, "x não pode ser nulo");
            Objects.requireNonNull(y, "y não pode ser nulo");
        }
    }
}
