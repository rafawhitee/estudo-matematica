package br.com.rafawhitee.estudomatematica.basica;

import java.math.BigDecimal;

public final class _02Subtracao {
    private _02Subtracao() {
    }

    public static BigDecimal subtrair(BigDecimal minuendo, BigDecimal subtraendo) {
        return minuendo.subtract(subtraendo);
    }
}
