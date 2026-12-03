package br.com.rafawhitee.estudomatematica.basica;

import java.math.BigDecimal;

public final class _01Soma {
    private _01Soma() {
    }

    public static BigDecimal adicionar(BigDecimal parcela1, BigDecimal parcela2) {
        return parcela1.add(parcela2);
    }
}
